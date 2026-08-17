package com.codebrown.LearnSpringBoot.learnHibernateAndJPA.employee.advice;

import org.jspecify.annotations.Nullable;
import org.springframework.core.MethodParameter;
import org.springframework.http.MediaType;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.http.server.ServerHttpRequest;
import org.springframework.http.server.ServerHttpResponse;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseBodyAdvice;

@RestControllerAdvice// for global API response transformation // this will handle access of all the controllers for this handler
public class GlobalResponseHandler implements ResponseBodyAdvice<Object> {
    // implements ResponseBodyAdvice<Object> - used to convert any object into generic ResponseBody defined

    // to support conversion of any type of response object, so marking it as 'true'
    @Override
    public boolean supports(MethodParameter returnType, Class<? extends HttpMessageConverter<?>> converterType) {
        return true;
    }

    @Override
    public @Nullable Object beforeBodyWrite(@Nullable Object body, MethodParameter returnType, MediaType selectedContentType,
                                            Class<? extends HttpMessageConverter<?>> selectedConverterType,
                                            ServerHttpRequest request, ServerHttpResponse response) {

        // to return if response object already instance of APIResponse
        if (body instanceof APIResponse<?>) return body;

        return new APIResponse<>(body);// to return any response object in form of APIResponse
    }
}
