package fr.schaller.port;

import fr.schaller.model.AIResponse;
import fr.schaller.model.Prompt;

public interface AIClientPort {

    AIResponse ask(Prompt prompt);
}
