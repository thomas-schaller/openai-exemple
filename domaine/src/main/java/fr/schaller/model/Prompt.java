package fr.schaller.model;

public record Prompt(String content,double temperature) {
    public Prompt {
        if (content == null || content.isBlank())
        {
            throw new IllegalArgumentException("Prompt content cannot be empty.");
        }
        if (temperature < 0 || temperature >1) {
            throw new IllegalArgumentException("Temperature must be between 0 and 1");
        }
    }
}
