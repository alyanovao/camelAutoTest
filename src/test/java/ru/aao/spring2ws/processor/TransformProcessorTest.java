package ru.aao.spring2ws.processor;

import org.apache.camel.Exchange;
import org.apache.camel.Message;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.aao.spring2ws.model.TypeA;
import ru.aao.spring2ws.model.TypeB;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.argThat;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("Тест процессора TransformProcessor")
class TransformProcessorTest {

    @Mock
    private Exchange exchange;

    @Mock
    private Message inMessage;

    @Mock
    private Message outMessage;

    @InjectMocks
    private TransformProcessor processor;

    @BeforeEach
    void setUp() {
        lenient().when(exchange.getIn()).thenReturn(inMessage);
        lenient().when(exchange.getMessage()).thenReturn(outMessage);
    }

    @Test
    @DisplayName("Должен корректно преобразовать TypeA в TypeB и установить в outMessage")
    void shouldSetTransformedBodyToOutMessage() throws Exception {
        TypeA input = new TypeA("Jane");
        when(inMessage.getBody(TypeA.class)).thenReturn(input);

        processor.process(exchange);

        verify(outMessage).setBody(any(TypeB.class));

        // Можно также захватить аргумент и проверить его значение
        verify(outMessage).setBody(argThat((TypeB b) ->
                "Hello, Jane!".equals(b.getGreeting())));
    }

    @Test
    @DisplayName("Должен выбросить IllegalArgumentException, если тело запроса равно null")
    void shouldThrowExceptionWhenBodyIsNull() throws Exception {
        when(inMessage.getBody(TypeA.class)).thenReturn(null);

        // Ожидаем, что процессор бросит исключение
        org.junit.jupiter.api.Assertions.assertThrows(IllegalArgumentException.class,
                () -> processor.process(exchange));

        verify(outMessage, never()).setBody(any());
    }

}