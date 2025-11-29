package org.fourthline.cling.model.message;

import com.slzhibo.library.utils.ConstantUtils;
import java.net.URI;
import java.net.URL;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public class UpnpRequest extends UpnpOperation {
    private Method method;
    private URI uri;

    public enum Method {
        GET(r2),
        POST(r3),
        NOTIFY(r4),
        MSEARCH("M-SEARCH"),
        SUBSCRIBE(r6),
        UNSUBSCRIBE(r7),
        UNKNOWN(r8);
        
        private static Map<String, Method> byName;
        private String httpName;

        static {
            byName = new HashMap<String, Method>() {
                {
                    for (Method method : Method.values()) {
                        put(method.getHttpName(), method);
                    }
                }
            };
        }

        private Method(String str) {
            this.httpName = str;
        }

        public String getHttpName() {
            return this.httpName;
        }

        public static Method getByHttpName(String str) {
            if (str == null) {
                return UNKNOWN;
            }
            str = (Method) byName.get(str.toUpperCase(Locale.ROOT));
            if (str == null) {
                str = UNKNOWN;
            }
            return str;
        }
    }

    public UpnpRequest(Method method) {
        this.method = method;
    }

    public UpnpRequest(Method method, URI uri) {
        this.method = method;
        this.uri = uri;
    }

    public UpnpRequest(Method method, URL url) {
        this.method = method;
        if (url != null) {
            try {
                this.uri = url.toURI();
            } catch (Method method2) {
                throw new IllegalArgumentException(method2);
            }
        }
    }

    public Method getMethod() {
        return this.method;
    }

    public String getHttpMethodName() {
        return this.method.getHttpName();
    }

    public URI getURI() {
        return this.uri;
    }

    public void setUri(URI uri) {
        this.uri = uri;
    }

    public String toString() {
        String stringBuilder;
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append(getHttpMethodName());
        if (getURI() != null) {
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append(ConstantUtils.PLACEHOLDER_STR_ONE);
            stringBuilder3.append(getURI());
            stringBuilder = stringBuilder3.toString();
        } else {
            stringBuilder = "";
        }
        stringBuilder2.append(stringBuilder);
        return stringBuilder2.toString();
    }
}
