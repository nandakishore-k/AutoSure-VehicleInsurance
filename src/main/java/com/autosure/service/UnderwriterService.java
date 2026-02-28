package com.autosure.service;

import com.autosure.entity.Underwriter;
import com.autosure.repository.UnderwriterRepository;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UnderwriterService {

    @Autowired
    private UnderwriterRepository repository;

    public Underwriter register(Underwriter underwriter) {

         // If password not provided → generate one
        if (underwriter.getPassword() == null || underwriter.getPassword().isEmpty()) {
            String generatedPassword = generatePassword();
            underwriter.setPassword(generatedPassword);System.out.println(generatedPassword);
        }

        return repository.save(underwriter);
    }

    private String generatePassword() {

        String upper = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String lower = "abcdefghijklmnopqrstuvwxyz";
        String digits = "0123456789";
        String special = "@#$%&*";

        String combined = upper + lower + digits + special;

        StringBuilder password = new StringBuilder();

        java.util.Random random = new java.util.Random();

        // Ensure at least one of each category
        password.append(upper.charAt(random.nextInt(upper.length())));
        password.append(lower.charAt(random.nextInt(lower.length())));
        password.append(digits.charAt(random.nextInt(digits.length())));
        password.append(special.charAt(random.nextInt(special.length())));

        // Fill remaining to reach length 8
        for (int i = 4; i < 8; i++) {
            password.append(combined.charAt(random.nextInt(combined.length())));
        }

        // Shuffle characters
        java.util.List<Character> chars = new java.util.ArrayList<>();
        for (char c : password.toString().toCharArray()) {
            chars.add(c);
        }

        java.util.Collections.shuffle(chars);

        StringBuilder finalPassword = new StringBuilder();
        for (char c : chars) {
            finalPassword.append(c);
        }

        return finalPassword.toString();
    }

    public Underwriter login(Long underwriterId, String password) {

        Underwriter underwriter =
                repository.findById(underwriterId).orElse(null);

        if (underwriter != null &&
                underwriter.getPassword().equals(password)) {

            return underwriter;
        }

        return null;
    }

    public Underwriter search(Long underwriterId) {
        return repository.findById(underwriterId).orElse(null);
    }

    public boolean delete(Long underwriterId) {

        if (repository.existsById(underwriterId)) {
            repository.deleteById(underwriterId);
            return true;
        }

        return false;
    }

    public List<Underwriter> getAll() {
        return repository.findAll();
    }

    public Underwriter update(Long id, Underwriter updatedUnderwriter) {

        Underwriter existing = repository.findById(id).orElse(null);

        if (existing == null) {
            return null;
        }

        // Update only editable fields
        existing.setName(updatedUnderwriter.getName());
        existing.setDob(updatedUnderwriter.getDob());
        existing.setDateOfJoining(updatedUnderwriter.getDateOfJoining());

        // ⚠ Do NOT update password automatically unless required
        // existing.setPassword(updatedUnderwriter.getPassword());

        return repository.save(existing);
    }
}