package nhom10.laquoc.utils;

import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.simp.config.MessageBrokerRegistry;
import org.springframework.web.socket.config.annotation.*;

@Configuration
@EnableWebSocketMessageBroker // Bật tính năng chat
public class WebSocketConfig implements WebSocketMessageBrokerConfigurer {

    @Override
    public void registerStompEndpoints(StompEndpointRegistry registry) {
        // Đây là cái "cổng" để Client kết nối vào (Javascript sẽ gọi cái này)
        registry.addEndpoint("/ws").withSockJS();
    }

    @Override
    public void configureMessageBroker(MessageBrokerRegistry registry) {
        // Các tin nhắn bắt đầu bằng /app sẽ được xử lý ở Controller
        registry.setApplicationDestinationPrefixes("/app");

        // Các tin nhắn bắt đầu bằng /topic sẽ được gửi về Client (người nhận)
        registry.enableSimpleBroker("/topic");
    }
}
