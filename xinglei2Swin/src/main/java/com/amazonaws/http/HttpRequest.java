package com.amazonaws.http;

import com.amazonaws.util.StringUtils;
import java.io.InputStream;
import java.net.URI;
import java.util.Collections;
import java.util.Map;

public class HttpRequest {
    private final InputStream content;
    private final Map<String, String> headers;
    private boolean isStreaming;
    private final String method;
    private URI uri;

    public HttpRequest(String str, URI uri) {
        this(str, uri, null, null);
    }

    public HttpRequest(String str, URI uri, Map<String, String> map, InputStream inputStream) {
        this.method = StringUtils.upperCase(str);
        this.uri = uri;
        if (map == null) {
            str = Collections.EMPTY_MAP;
        } else {
            str = Collections.unmodifiableMap(map);
        }
        this.headers = str;
        this.content = inputStream;
    }

    public String getMethod() {
        return this.method;
    }

    public URI getUri() {
        return this.uri;
    }

    void setUri(URI uri) {
        this.uri = uri;
    }

    public Map<String, String> getHeaders() {
        return this.headers;
    }

    public InputStream getContent() {
        return this.content;
    }

    public long getContentLength() {
        Map map = this.headers;
        if (map == null) {
            return 0;
        }
        String str = (String) map.get("Content-Length");
        if (str != null) {
            if (!str.isEmpty()) {
                return Long.valueOf(str).longValue();
            }
        }
        return 0;
    }

    public boolean isStreaming() {
        return this.isStreaming;
    }

    public void setStreaming(boolean z) {
        this.isStreaming = z;
    }
}
