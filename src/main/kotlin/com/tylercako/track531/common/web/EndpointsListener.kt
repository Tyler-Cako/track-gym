package com.tylercako.track531.common.web

import org.springframework.context.ApplicationContext
import org.springframework.context.event.ContextRefreshedEvent
import org.springframework.context.event.EventListener
import org.springframework.stereotype.Component
import org.springframework.web.method.HandlerMethod
import org.springframework.web.servlet.mvc.method.RequestMappingInfo
import org.springframework.web.servlet.mvc.method.annotation.RequestMappingHandlerMapping

@Component
class EndpointsListener {

    @EventListener
    fun handleContextRefresh(event: ContextRefreshedEvent) {
        val context: ApplicationContext = event.applicationContext;
        context
            .getBean(RequestMappingHandlerMapping::class.java)
            .handlerMethods
            .forEach {(info: RequestMappingInfo, method: HandlerMethod) -> println("Registered endpoint: ${info}, Method: ${method.shortLogMessage}")}
    }
}