package fr.schaller.controller;

import fr.schaller.application.AskQuestionUseCase;
import fr.schaller.model.AIResponse;
import fr.schaller.model.Prompt;
import lombok.extern.java.Log;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


@Log
@RestController
@RequestMapping("/api/ai")
public class AIController {

    private final AskQuestionUseCase useCase;

    public AIController(AskQuestionUseCase useCase) {
        this.useCase = useCase;
    }

    @GetMapping("/ask")
    public AIResponse ask(@RequestParam("question") String question) {
        log.warning(question);
        return useCase.execute(new Prompt(question,1));
    }

    @GetMapping("/test")
    public String test() {
        log.warning("test");
        return "test";
    }
}
