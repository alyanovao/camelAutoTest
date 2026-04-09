package ru.aao.spring2ws.route;

import org.apache.camel.builder.RouteBuilder;
import org.springframework.stereotype.Component;
import ru.aao.spring2ws.model.TypeA;
import ru.aao.spring2ws.model.TypeB;
import ru.aao.spring2ws.processor.TransformProcessor;

@Component
public class RestRoute extends RouteBuilder {

    private final TransformProcessor transformProcessor;

    public RestRoute(TransformProcessor transformProcessor) {
        this.transformProcessor = transformProcessor;
    }

    @Override
    public void configure() {
        rest("/transform")
            .post()
            .type(TypeA.class)
            .outType(TypeB.class)
            .to("direct:transform");

        from("direct:transform")
            .routeId("transform")
            .log("Message before: ${body}")
            .process(transformProcessor)
            .log("Transformation complete: ${body}")
        .end();
    }
}
