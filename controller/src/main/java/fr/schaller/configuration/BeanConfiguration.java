package fr.schaller.configuration;

import fr.schaller.application.AskQuestionUseCase;
import fr.schaller.infrastructure.OpenAIClientAdapter;
import fr.schaller.port.AIClientPort;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfiguration {

 @Bean
 AskQuestionUseCase askQuestionUseCase(AIClientPort aiclientPort){
  return new AskQuestionUseCase(aiclientPort);
 }

}
