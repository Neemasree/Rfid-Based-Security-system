package com.example.demo.service;

import com.example.demo.model.AccessLog;
import com.example.demo.model.Card;
import com.example.demo.model.User;
import com.example.demo.repository.AccessLogRepository;
import com.example.demo.repository.CardRepository;
import com.example.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class AccessService {

    @Autowired
    private CardRepository cardRepository;

    @Autowired
    private AccessLogRepository accessLogRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    /**
     * Creates a new user account. Card is not assigned here.
     */
    public User registerNewUser(User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRoles("ROLE_USER");
        return userRepository.save(user);
    }

    /**
     * Checks if a card UID has access and logs the attempt, including the user.
     */
    public boolean checkAccess(String uid) {
        Optional<Card> cardOptional = cardRepository.findByUid(uid);
        boolean accessGranted = false;
        User user = null;

        if (cardOptional.isPresent()) {
            Card card = cardOptional.get();
            user = card.getUser();
            if (card.isActive() && user != null) {
                accessGranted = true;
            }
        }

        AccessLog log = new AccessLog(uid, LocalDateTime.now(), accessGranted, user);
        accessLogRepository.save(log);

        return accessGranted;
    }

    public Optional<User> getUserByCardUid(String uid) {
        return cardRepository.findByUid(uid).map(Card::getUser);
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public List<AccessLog> getAllLogs() {
        return accessLogRepository.findAll();
    }
    
    public List<AccessLog> searchLogs(String query) {
        if (query == null || query.trim().isEmpty()) {
            return getAllLogs();
        }
        return accessLogRepository.findByUidContainingIgnoreCaseOrUserUsernameContainingIgnoreCase(query, query);
    }

    public Optional<User> getUserById(Long id) {
        return userRepository.findById(id);
    }

    public void assignNewCard(String username, String cardUid, boolean active) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found: " + username));

        if (user.getCard() != null) {
            throw new RuntimeException("User already has a card assigned.");
        }
        
        Card card = new Card();
        card.setUid(cardUid);
        card.setUser(user);
        card.setActive(active);
        user.setCard(card);
        
        userRepository.save(user);
    }

    public void updateUser(User userToUpdate) {
        userRepository.save(userToUpdate);
    }

    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }

    public void toggleCardStatus(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        Card card = user.getCard();
        if (card != null) {
            card.setActive(!card.isActive());
            cardRepository.save(card);
        }
    }
}