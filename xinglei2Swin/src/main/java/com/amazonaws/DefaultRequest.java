package com.amazonaws;

import com.amazonaws.http.HttpMethodName;
import com.amazonaws.util.AWSRequestMetrics;
import com.slzhibo.library.utils.ConstantUtils;
import java.io.InputStream;
import java.net.URI;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class DefaultRequest<T> implements Request<T> {
    private InputStream content;
    private URI endpoint;
    private final Map<String, String> headers;
    private HttpMethodName httpMethod;
    private AWSRequestMetrics metrics;
    private final AmazonWebServiceRequest originalRequest;
    private final Map<String, String> parameters;
    private String resourcePath;
    private String serviceName;
    private boolean streaming;
    private int timeOffset;

    public DefaultRequest(AmazonWebServiceRequest amazonWebServiceRequest, String str) {
        this.streaming = false;
        this.parameters = new LinkedHashMap();
        this.headers = new HashMap();
        this.httpMethod = HttpMethodName.POST;
        this.serviceName = str;
        this.originalRequest = amazonWebServiceRequest;
    }

    public DefaultRequest(String str) {
        this(null, str);
    }

    public AmazonWebServiceRequest getOriginalRequest() {
        return this.originalRequest;
    }

    public void addHeader(String str, String str2) {
        this.headers.put(str, str2);
    }

    public Map<String, String> getHeaders() {
        return this.headers;
    }

    public void setResourcePath(String str) {
        this.resourcePath = str;
    }

    public String getResourcePath() {
        return this.resourcePath;
    }

    public void addParameter(String str, String str2) {
        this.parameters.put(str, str2);
    }

    public Map<String, String> getParameters() {
        return this.parameters;
    }

    public Request<T> withParameter(String str, String str2) {
        addParameter(str, str2);
        return this;
    }

    public HttpMethodName getHttpMethod() {
        return this.httpMethod;
    }

    public void setHttpMethod(HttpMethodName httpMethodName) {
        this.httpMethod = httpMethodName;
    }

    public void setEndpoint(URI uri) {
        this.endpoint = uri;
    }

    public URI getEndpoint() {
        return this.endpoint;
    }

    public String getServiceName() {
        return this.serviceName;
    }

    public InputStream getContent() {
        return this.content;
    }

    public void setContent(InputStream inputStream) {
        this.content = inputStream;
    }

    public void setHeaders(Map<String, String> map) {
        this.headers.clear();
        this.headers.putAll(map);
    }

    public void setParameters(Map<String, String> map) {
        this.parameters.clear();
        this.parameters.putAll(map);
    }

    public int getTimeOffset() {
        return this.timeOffset;
    }

    public void setTimeOffset(int i) {
        this.timeOffset = i;
    }

    public Request<T> withTimeOffset(int i) {
        setTimeOffset(i);
        return this;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(getHttpMethod());
        String str = ConstantUtils.PLACEHOLDER_STR_ONE;
        stringBuilder.append(str);
        stringBuilder.append(getEndpoint());
        stringBuilder.append(str);
        String resourcePath = getResourcePath();
        String str2 = "/";
        if (resourcePath == null) {
            stringBuilder.append(str2);
        } else {
            if (!resourcePath.startsWith(str2)) {
                stringBuilder.append(str2);
            }
            stringBuilder.append(resourcePath);
        }
        stringBuilder.append(str);
        resourcePath = ", ";
        str2 = ": ";
        String str3 = ") ";
        if (!getParameters().isEmpty()) {
            stringBuilder.append("Parameters: (");
            for (String str4 : getParameters().keySet()) {
                String str5 = (String) getParameters().get(str4);
                stringBuilder.append(str4);
                stringBuilder.append(str2);
                stringBuilder.append(str5);
                stringBuilder.append(resourcePath);
            }
            stringBuilder.append(str3);
        }
        if (!getHeaders().isEmpty()) {
            stringBuilder.append("Headers: (");
            for (String str42 : getHeaders().keySet()) {
                str5 = (String) getHeaders().get(str42);
                stringBuilder.append(str42);
                stringBuilder.append(str2);
                stringBuilder.append(str5);
                stringBuilder.append(resourcePath);
            }
            stringBuilder.append(str3);
        }
        return stringBuilder.toString();
    }

    @Deprecated
    public AWSRequestMetrics getAWSRequestMetrics() {
        return this.metrics;
    }

    @Deprecated
    public void setAWSRequestMetrics(AWSRequestMetrics aWSRequestMetrics) {
        if (this.metrics == null) {
            this.metrics = aWSRequestMetrics;
            return;
        }
        throw new IllegalStateException("AWSRequestMetrics has already been set on this request");
    }

    public boolean isStreaming() {
        return this.streaming;
    }

    public void setStreaming(boolean z) {
        this.streaming = z;
    }
}
