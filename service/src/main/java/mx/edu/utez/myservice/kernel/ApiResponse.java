package mx.edu.utez.myservice.kernel;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Getter;
import lombok.Setter;
import org.springframework.http.HttpStatus;

/**
 * Respuesta estandar de la API:
 * { "data": ..., "error": false, "message": "...", "status": "200 OK" }
 */
@Getter
@Setter
@JsonPropertyOrder({"data", "error", "message", "status"})
public class ApiResponse {

    private Object data;
    private Boolean error;
    private String message;

    // Se guarda como HttpStatus para el ResponseEntity y se muestra como texto ("200 OK")
    @Getter(lombok.AccessLevel.NONE)
    private HttpStatus status;

    public ApiResponse(Object data, String message, Boolean error, HttpStatus status) {
        this.data = data;
        this.message = message;
        this.error = error;
        this.status = status;
    }

    public ApiResponse(String message, Object data, HttpStatus status) {
        this(data, message, false, status);
    }

    public ApiResponse() {
        this.error = false;
    }

    /** Codigo HTTP para construir el ResponseEntity (no se serializa). */
    public HttpStatus httpStatus() {
        return status;
    }

    /** Valor que se envia en el JSON, por ejemplo "200 OK". */
    @JsonProperty("status")
    public String getStatusText() {
        return status == null ? null : status.toString();
    }
}
