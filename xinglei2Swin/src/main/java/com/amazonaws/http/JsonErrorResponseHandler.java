package com.amazonaws.http;

import com.amazonaws.AmazonClientException;
import com.amazonaws.AmazonServiceException;
import com.amazonaws.AmazonServiceException.ErrorType;
import com.amazonaws.transform.JsonErrorUnmarshaller;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.JsonUtils;
import com.seven.movie.commonsdk.core.EventBusHub.RED;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

public class JsonErrorResponseHandler implements HttpResponseHandler<AmazonServiceException> {
    private static final int HTTP_STATUS_INTERNAL_SERVER_ERROR = 500;
    private static final String X_AMZN_ERROR_TYPE = "x-amzn-ErrorType";
    private final List<? extends JsonErrorUnmarshaller> unmarshallerList;

    public static final class JsonErrorResponse {
        private final String errorCode;
        private final Map<String, String> map;
        private final String message = get(RED.MESSAGE);
        private final int statusCode;

        private JsonErrorResponse(int i, String str, Map<String, String> map) {
            this.statusCode = i;
            this.errorCode = str;
            this.map = map;
        }

        public int getStatusCode() {
            return this.statusCode;
        }

        public String getErrorCode() {
            return this.errorCode;
        }

        public String getMessage() {
            return this.message;
        }

        public String get(String str) {
            if (str != null) {
                if (str.length() != 0) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(StringUtils.lowerCase(str.substring(0, 1)));
                    stringBuilder.append(str.substring(1));
                    String stringBuilder2 = stringBuilder.toString();
                    StringBuilder stringBuilder3 = new StringBuilder();
                    stringBuilder3.append(StringUtils.upperCase(str.substring(0, 1)));
                    stringBuilder3.append(str.substring(1));
                    str = stringBuilder3.toString();
                    str = this.map.containsKey(str) ? (String) this.map.get(str) : this.map.containsKey(stringBuilder2) != null ? (String) this.map.get(stringBuilder2) : "";
                    return str;
                }
            }
            return null;
        }

        public static JsonErrorResponse fromResponse(HttpResponse httpResponse) throws IOException {
            int statusCode = httpResponse.getStatusCode();
            Map jsonToMap = JsonUtils.jsonToMap(new BufferedReader(new InputStreamReader(httpResponse.getContent(), StringUtils.UTF8)));
            httpResponse = (String) httpResponse.getHeaders().get(JsonErrorResponseHandler.X_AMZN_ERROR_TYPE);
            if (httpResponse != null) {
                int indexOf = httpResponse.indexOf(58);
                if (indexOf != -1) {
                    httpResponse = httpResponse.substring(0, indexOf);
                }
            } else {
                String str = "__type";
                if (jsonToMap.containsKey(str)) {
                    String str2 = (String) jsonToMap.get(str);
                    httpResponse = str2.substring(str2.lastIndexOf("#") + 1);
                }
            }
            return new JsonErrorResponse(statusCode, httpResponse, jsonToMap);
        }
    }

    public boolean needsConnectionLeftOpen() {
        return false;
    }

    public JsonErrorResponseHandler(List<? extends JsonErrorUnmarshaller> list) {
        this.unmarshallerList = list;
    }

    public AmazonServiceException handle(HttpResponse httpResponse) throws Exception {
        try {
            JsonErrorResponse fromResponse = JsonErrorResponse.fromResponse(httpResponse);
            AmazonServiceException runErrorUnmarshallers = runErrorUnmarshallers(fromResponse);
            if (runErrorUnmarshallers == null) {
                return null;
            }
            runErrorUnmarshallers.setStatusCode(httpResponse.getStatusCode());
            if (httpResponse.getStatusCode() < 500) {
                runErrorUnmarshallers.setErrorType(ErrorType.Client);
            } else {
                runErrorUnmarshallers.setErrorType(ErrorType.Service);
            }
            runErrorUnmarshallers.setErrorCode(fromResponse.getErrorCode());
            for (Entry entry : httpResponse.getHeaders().entrySet()) {
                if ("X-Amzn-RequestId".equalsIgnoreCase((String) entry.getKey())) {
                    runErrorUnmarshallers.setRequestId((String) entry.getValue());
                }
            }
            return runErrorUnmarshallers;
        } catch (HttpResponse httpResponse2) {
            throw new AmazonClientException("Unable to parse error response", httpResponse2);
        }
    }

    private AmazonServiceException runErrorUnmarshallers(JsonErrorResponse jsonErrorResponse) throws Exception {
        for (JsonErrorUnmarshaller jsonErrorUnmarshaller : this.unmarshallerList) {
            if (jsonErrorUnmarshaller.match(jsonErrorResponse)) {
                return jsonErrorUnmarshaller.unmarshall(jsonErrorResponse);
            }
        }
        return null;
    }
}
