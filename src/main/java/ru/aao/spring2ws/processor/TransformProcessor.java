package ru.aao.spring2ws.processor;

import org.apache.camel.Exchange;
import org.apache.camel.Processor;
import org.springframework.stereotype.Component;
import ru.aao.spring2ws.model.TypeA;
import ru.aao.spring2ws.model.TypeB;

import java.util.Objects;

@Component
public class TransformProcessor implements Processor {

    @Override
    public void process(Exchange exchange) {
        TypeA body = exchange.getIn().getBody(TypeA.class);
        if (Objects.isNull(body)) {
            throw new IllegalArgumentException("Request must by TypeA");
        }

        String greeting = "Hello, " + body.getName() + "!";
        TypeB response = new TypeB(greeting);
        exchange.getMessage().setBody(response);
    }
}