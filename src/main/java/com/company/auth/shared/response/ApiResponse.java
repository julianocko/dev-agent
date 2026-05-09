package com.company.auth.shared.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Getter;

import java.time.OffsetDateTime;
import java.util.UUID;

@Getter
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ApiResponse<T> {

    private final T data;
    private final Meta meta;

    private ApiResponse(T data, Meta meta) {
        this.data = data;
        this.meta = meta;
    }

    public static <T> ApiResponse<T> of(T data, String requestId) {
        return new ApiResponse<>(data, Meta.of(requestId));
    }

    public static <T> ApiResponse<T> of(T data, String requestId, PageMeta page) {
        return new ApiResponse<>(data, Meta.of(requestId, page));
    }

    public static ApiResponse<Void> noContent(String requestId) {
        return new ApiResponse<>(null, Meta.of(requestId));
    }

    @Getter
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static class Meta {
        private final String requestId;
        private final String timestamp;
        private final PageMeta page;

        private Meta(String requestId, PageMeta page) {
            this.requestId = requestId != null ? requestId : UUID.randomUUID().toString();
            this.timestamp = OffsetDateTime.now().toString();
            this.page = page;
        }

        public static Meta of(String requestId) {
            return new Meta(requestId, null);
        }

        public static Meta of(String requestId, PageMeta page) {
            return new Meta(requestId, page);
        }
    }

    @Getter
    public static class PageMeta {
        private final int page;
        private final int size;
        private final long totalElements;
        private final int totalPages;

        public PageMeta(int page, int size, long totalElements, int totalPages) {
            this.page = page;
            this.size = size;
            this.totalElements = totalElements;
            this.totalPages = totalPages;
        }
    }
}
