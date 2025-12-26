package br.com.filipeborges.financial_balance.gui.config;

import br.com.filipeborges.financial_balance.gui.MainFxApplication;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.availability.AvailabilityChangeEvent;
import org.springframework.boot.availability.ReadinessState;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.event.EventListener;

import java.util.Objects;
import java.util.concurrent.ExecutorService;

@Configuration
public class StartApplicationConfig {

    @Qualifier("myExecutorService")
    @Autowired
    ExecutorService executorService;

    @EventListener
    public void onStateChange(AvailabilityChangeEvent<ReadinessState> event) {
        if (Objects.requireNonNull(event.getState()) == ReadinessState.ACCEPTING_TRAFFIC) {
            executorService.submit(
                    () -> {
                        MainFxApplication.launch(MainFxApplication.class);
                    }
            );
        }
    }
}
