package quarkus.microservice.exceptions.mappers;

import jakarta.validation.ConstraintViolationException;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;
import quarkus.microservice.dtos.BaseResponse;

import java.util.List;

@Provider
public class ValidationExceptionMapper implements ExceptionMapper<ConstraintViolationException> {


    @Override
    public Response toResponse(ConstraintViolationException e) {

        if (e instanceof ConstraintViolationException cve) {
            List<String> errors = cve.getConstraintViolations().stream()
                    .map(v -> {
                        String field = v.getPropertyPath().toString();
                        field = field.contains(".")
                                ? field.substring(field.lastIndexOf(".") + 1)
                                : field;
                        return field + ": " + v.getMessage();
                    })
                    .sorted()
                    .toList();

            BaseResponse<List<String>> response = BaseResponse.<List<String>>builder()
                    .data(errors)
                    .message("validation error")
                    .success(false)
                    .build();

            return Response.status(422)
                    .entity(response)
                    .build();
        }

        BaseResponse<String> response = BaseResponse.<String>builder()
                .data("validation error")
                .message(e.getMessage())
                .success(false)
                .build();

        return Response.status(400)
                .entity(response)
                .build();

    }
}