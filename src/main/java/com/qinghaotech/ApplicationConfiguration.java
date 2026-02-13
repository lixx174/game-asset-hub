package com.qinghaotech;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

/**
 * @author Jinx
 */
@Getter
@Configuration
@ConfigurationProperties(prefix = "application")
public class ApplicationConfiguration {

    private final GameForPeace gameForPeace = new GameForPeace();

    /**
     * 和平精英
     */
    @Getter
    @Setter
    public static class GameForPeace {
        /**
         * 授权端点
         */
        private String authorizeEndpoint;
    }
}
