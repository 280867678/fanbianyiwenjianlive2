package com.amazonaws.http;

import com.amazonaws.ClientConfiguration;
import com.amazonaws.Request;
import com.amazonaws.util.HttpUtils;
import com.amazonaws.util.StringUtils;
import com.slzhibo.library.utils.ConstantUtils;
import java.io.ByteArrayInputStream;
import java.net.URI;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import org.eclipse.jetty.http.HttpHeaderValues;
import org.eclipse.jetty.http.HttpHeaders;

public class HttpRequestFactory {
    private static final String DEFAULT_ENCODING = "UTF-8";

    public HttpRequest createHttpRequest(Request<?> request, ClientConfiguration clientConfiguration, ExecutionContext executionContext) {
        boolean z = true;
        String appendUri = HttpUtils.appendUri(request.getEndpoint().toString(), request.getResourcePath(), true);
        String encodeParameters = HttpUtils.encodeParameters(request);
        Enum httpMethod = request.getHttpMethod();
        Object obj = request.getContent() != null ? 1 : null;
        if ((httpMethod == HttpMethodName.POST ? 1 : null) != null) {
            if (obj == null) {
                z = false;
            }
        }
        if (encodeParameters != null && r2) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(appendUri);
            stringBuilder.append("?");
            stringBuilder.append(encodeParameters);
            appendUri = stringBuilder.toString();
        }
        Map hashMap = new HashMap();
        configureHeaders(hashMap, request, executionContext, clientConfiguration);
        executionContext = request.getContent();
        if (httpMethod == HttpMethodName.PATCH) {
            httpMethod = HttpMethodName.POST;
            hashMap.put("X-HTTP-Method-Override", HttpMethodName.PATCH.toString());
        }
        if (httpMethod == HttpMethodName.POST && request.getContent() == null && encodeParameters != null) {
            executionContext = encodeParameters.getBytes(StringUtils.UTF8);
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(executionContext);
            hashMap.put("Content-Length", String.valueOf(executionContext.length));
            executionContext = byteArrayInputStream;
        }
        clientConfiguration = clientConfiguration.isEnableGzip();
        encodeParameters = HttpHeaders.ACCEPT_ENCODING;
        if (clientConfiguration == null || hashMap.get(encodeParameters) != null) {
            hashMap.put(encodeParameters, "identity");
        } else {
            hashMap.put(encodeParameters, HttpHeaderValues.GZIP);
        }
        clientConfiguration = new HttpRequest(httpMethod.toString(), URI.create(appendUri), hashMap, executionContext);
        clientConfiguration.setStreaming(request.isStreaming());
        return clientConfiguration;
    }

    private void configureHeaders(Map<String, String> map, Request<?> request, ExecutionContext executionContext, ClientConfiguration clientConfiguration) {
        URI endpoint = request.getEndpoint();
        Object host = endpoint.getHost();
        if (HttpUtils.isUsingNonDefaultPort(endpoint)) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(host);
            stringBuilder.append(":");
            stringBuilder.append(endpoint.getPort());
            host = stringBuilder.toString();
        }
        map.put("Host", host);
        request = request.getHeaders().entrySet().iterator();
        while (request.hasNext()) {
            Entry entry = (Entry) request.next();
            map.put(entry.getKey(), entry.getValue());
        }
        request = "Content-Type";
        if (map.get(request) == null || ((String) map.get(request)).isEmpty()) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("application/x-www-form-urlencoded; charset=");
            stringBuilder2.append(StringUtils.lowerCase("UTF-8"));
            map.put(request, stringBuilder2.toString());
        }
        if (executionContext != null && executionContext.getContextUserAgent() != null) {
            map.put("User-Agent", createUserAgentString(clientConfiguration, executionContext.getContextUserAgent()));
        }
    }

    private String createUserAgentString(ClientConfiguration clientConfiguration, String str) {
        if (clientConfiguration.getUserAgent().contains(str)) {
            return clientConfiguration.getUserAgent();
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(clientConfiguration.getUserAgent());
        stringBuilder.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        stringBuilder.append(str);
        return stringBuilder.toString();
    }
}
