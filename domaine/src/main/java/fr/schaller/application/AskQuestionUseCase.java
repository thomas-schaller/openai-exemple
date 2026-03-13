package fr.schaller.application;

import fr.schaller.model.AIResponse;
import fr.schaller.model.Prompt;
import fr.schaller.port.AIClientPort;

public class AskQuestionUseCase {
    private final AIClientPort aiClient;

    public AskQuestionUseCase(AIClientPort aiClient)
    {
        this.aiClient = aiClient;
    }

    public AIResponse execute( Prompt prompt)
    {
        return aiClient.ask(prompt);
    }
}
