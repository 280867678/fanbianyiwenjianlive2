package com.tencent.qcloud.core.http;

import com.tencent.qcloud.core.auth.QCloudSignSourceProvider;
import com.tencent.qcloud.core.auth.QCloudSigner;
import com.tencent.qcloud.core.common.QCloudClientException;
import com.tencent.qcloud.core.http.HttpConstants;
import com.tencent.qcloud.core.util.QCloudStringUtils;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p054c.CacheControl;
import p054c.HttpUrl;
import p054c.MediaType;
import p054c.Request;
import p054c.RequestBody;

/* loaded from: classes.dex */
public class HttpRequest<T> {
    private final boolean calculateContentMD5;
    private final Map<String, List<String>> headers;
    private final String method;
    private final RequestBody requestBody;
    private final Request.C0872a requestBuilder;
    private final ResponseBodyConverter<T> responseBodyConverter;
    private final Object tag;
    private final URL url;

    /* JADX INFO: Access modifiers changed from: package-private */
    public QCloudSigner getQCloudSigner() throws QCloudClientException {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public QCloudSignSourceProvider getSignProvider() {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public HttpRequest(Builder<T> builder) {
        this.requestBuilder = builder.requestBuilder;
        this.responseBodyConverter = builder.responseBodyConverter;
        this.headers = builder.headers;
        this.method = builder.method;
        this.calculateContentMD5 = builder.calculateContentMD5;
        if (builder.tag == null) {
            this.tag = toString();
        } else {
            this.tag = builder.tag;
        }
        this.url = builder.httpUrlBuilder.m20986c().m21032a();
        if (builder.requestBodySerializer != null) {
            this.requestBody = builder.requestBodySerializer.body();
        } else {
            this.requestBody = null;
        }
        this.requestBuilder.m21180a(builder.method, this.requestBody);
    }

    public Map<String, List<String>> headers() {
        return this.headers;
    }

    public String header(String str) {
        List<String> list = this.headers.get(str);
        if (list != null) {
            return list.get(0);
        }
        return null;
    }

    public Object tag() {
        return this.tag;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setOkHttpRequestTag(String str) {
        this.requestBuilder.m21182a((Object) str);
    }

    public void addHeader(String str, String str2) {
        List<String> list = this.headers.get(str);
        if (list == null || list.size() < 1) {
            this.requestBuilder.m21176b(str, str2);
            addHeaderNameValue(this.headers, str, str2);
        }
    }

    public void removeHeader(String str) {
        this.requestBuilder.m21177b(str);
        this.headers.remove(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean shouldCalculateContentMD5() {
        return this.calculateContentMD5 && QCloudStringUtils.isEmpty(header(HttpConstants.Header.MD5));
    }

    public String method() {
        return this.method;
    }

    public String host() {
        return this.url.getHost();
    }

    public String contentType() {
        MediaType contentType = this.requestBody.contentType();
        if (contentType != null) {
            return contentType.toString();
        }
        return null;
    }

    public long contentLength() throws IOException {
        return this.requestBody.contentLength();
    }

    public URL url() {
        return this.url;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ResponseBodyConverter<T> getResponseBodyConverter() {
        return this.responseBodyConverter;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public RequestBody getRequestBody() {
        return this.requestBody;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Request buildRealRequest() {
        return this.requestBuilder.m21178b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void addHeaderNameValue(Map<String, List<String>> map, String str, String str2) {
        List<String> list = map.get(str);
        if (list == null) {
            list = new ArrayList<>(2);
            map.put(str, list);
        }
        list.add(str2.trim());
    }

    /* loaded from: classes.dex */
    public static class Builder<T> {
        boolean calculateContentMD5;
        String method;
        RequestBodySerializer requestBodySerializer;
        ResponseBodyConverter<T> responseBodyConverter;
        Object tag;
        Map<String, List<String>> headers = new HashMap(10);
        boolean isCacheEnabled = true;
        HttpUrl.C0893a httpUrlBuilder = new HttpUrl.C0893a();
        Request.C0872a requestBuilder = new Request.C0872a();

        public Builder<T> url(URL url) {
            HttpUrl a = HttpUrl.m21021a(url);
            if (a != null) {
                this.httpUrlBuilder = a.m21001o();
                return this;
            }
            throw new IllegalArgumentException("url is not legal : " + url);
        }

        public Builder<T> scheme(String str) {
            this.httpUrlBuilder.m20997a(str);
            return this;
        }

        public Builder<T> tag(Object obj) {
            this.tag = obj;
            return this;
        }

        public Builder<T> host(String str) {
            this.httpUrlBuilder.m20982d(str);
            return this;
        }

        public Builder<T> path(String str) {
            if (str.startsWith("/")) {
                str = str.substring(1);
            }
            if (str.length() > 0) {
                this.httpUrlBuilder.m20980e(str);
            }
            return this;
        }

        public Builder<T> method(String str) {
            this.method = str;
            return this;
        }

        public Builder<T> query(String str, String str2) {
            if (str != null) {
                this.httpUrlBuilder.m20993a(str, str2);
            }
            return this;
        }

        public Builder<T> encodedQuery(String str, String str2) {
            if (str != null) {
                this.httpUrlBuilder.m20987b(str, str2);
            }
            return this;
        }

        public Builder<T> query(Map<String, String> map) {
            if (map != null) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    String key = entry.getKey();
                    if (key != null) {
                        this.httpUrlBuilder.m20993a(key, entry.getValue());
                    }
                }
            }
            return this;
        }

        public Builder<T> encodedQuery(Map<String, String> map) {
            if (map != null) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    String key = entry.getKey();
                    if (key != null) {
                        this.httpUrlBuilder.m20987b(key, entry.getValue());
                    }
                }
            }
            return this;
        }

        public Builder<T> contentMD5() {
            this.calculateContentMD5 = true;
            return this;
        }

        public Builder<T> addHeader(String str, String str2) {
            if (!(str == null || str2 == null)) {
                this.requestBuilder.m21176b(str, str2);
                HttpRequest.addHeaderNameValue(this.headers, str, str2);
            }
            return this;
        }

        public Builder<T> addHeaders(Map<String, List<String>> map) {
            if (map != null) {
                for (Map.Entry<String, List<String>> entry : map.entrySet()) {
                    String key = entry.getKey();
                    for (String str : entry.getValue()) {
                        if (!(key == null || str == null)) {
                            this.requestBuilder.m21176b(key, str);
                            HttpRequest.addHeaderNameValue(map, key, str);
                        }
                    }
                }
            }
            return this;
        }

        public Builder<T> removeHeader(String str) {
            this.requestBuilder.m21177b(str);
            this.headers.remove(str);
            return this;
        }

        public Builder<T> userAgent(String str) {
            this.requestBuilder.m21176b(HttpConstants.Header.USER_AGENT, str);
            return this;
        }

        public Builder<T> setUseCache(boolean z) {
            this.isCacheEnabled = z;
            return this;
        }

        public Builder<T> body(RequestBodySerializer requestBodySerializer) {
            this.requestBodySerializer = requestBodySerializer;
            return this;
        }

        public Builder<T> converter(ResponseBodyConverter<T> responseBodyConverter) {
            this.responseBodyConverter = responseBodyConverter;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public void prepareBuild() {
            this.requestBuilder.m21183a(this.httpUrlBuilder.m20986c());
            if (!this.isCacheEnabled) {
                this.requestBuilder.m21185a(CacheControl.f4865a);
            }
            if (this.responseBodyConverter == null) {
                this.responseBodyConverter = (ResponseBodyConverter<T>) ResponseBodyConverter.string();
            }
        }

        public HttpRequest<T> build() {
            prepareBuild();
            return new HttpRequest<>(this);
        }
    }
}
