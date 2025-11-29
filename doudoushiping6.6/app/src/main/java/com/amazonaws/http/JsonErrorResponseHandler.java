package com.amazonaws.http;

import com.amazonaws.AmazonClientException;
import com.amazonaws.AmazonServiceException;
import com.amazonaws.transform.JsonErrorUnmarshaller;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.JsonUtils;
import io.fabric.sdk.android.services.settings.C17720u;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public class JsonErrorResponseHandler implements HttpResponseHandler<AmazonServiceException> {

    /* renamed from: a */
    private static final String f6307a = "x-amzn-ErrorType";

    /* renamed from: b */
    private static final int f6308b = 500;

    /* renamed from: c */
    private final List<? extends JsonErrorUnmarshaller> f6309c;

    @Override // com.amazonaws.http.HttpResponseHandler
    /* renamed from: a */
    public boolean mo63266a() {
        return false;
    }

    public JsonErrorResponseHandler(List<? extends JsonErrorUnmarshaller> list) {
        this.f6309c = list;
    }

    /* renamed from: a */
    public AmazonServiceException mo62299b(HttpResponse httpResponse) throws Exception {
        try {
            JsonErrorResponse a = JsonErrorResponse.m65944a(httpResponse);
            AmazonServiceException a2 = m65946a(a);
            if (a2 == null) {
                return null;
            }
            a2.setStatusCode(httpResponse.m65959e());
            if (httpResponse.m65959e() < 500) {
                a2.setErrorType(AmazonServiceException.ErrorType.Client);
            } else {
                a2.setErrorType(AmazonServiceException.ErrorType.Service);
            }
            a2.setErrorCode(a.m65942b());
            for (Map.Entry<String, String> entry : httpResponse.m65963a().entrySet()) {
                if ("X-Amzn-RequestId".equalsIgnoreCase(entry.getKey())) {
                    a2.setRequestId(entry.getValue());
                }
            }
            return a2;
        } catch (IOException e) {
            throw new AmazonClientException("Unable to parse error response", e);
        }
    }

    /* renamed from: a */
    private AmazonServiceException m65946a(JsonErrorResponse jsonErrorResponse) throws Exception {
        for (JsonErrorUnmarshaller jsonErrorUnmarshaller : this.f6309c) {
            if (jsonErrorUnmarshaller.mo62090a(jsonErrorResponse)) {
                return jsonErrorUnmarshaller.mo62018a(jsonErrorResponse);
            }
        }
        return null;
    }

    /* loaded from: classes2.dex */
    public static final class JsonErrorResponse {

        /* renamed from: a */
        private final int f6310a;

        /* renamed from: b */
        private final String f6311b = m65943a(C17720u.f56325aw);

        /* renamed from: c */
        private final String f6312c;

        /* renamed from: d */
        private final Map<String, String> f6313d;

        private JsonErrorResponse(int i, String str, Map<String, String> map) {
            this.f6310a = i;
            this.f6312c = str;
            this.f6313d = map;
        }

        /* renamed from: a */
        public int m65945a() {
            return this.f6310a;
        }

        /* renamed from: b */
        public String m65942b() {
            return this.f6312c;
        }

        /* renamed from: c */
        public String m65941c() {
            return this.f6311b;
        }

        /* renamed from: a */
        public String m65943a(String str) {
            if (str == null || str.length() == 0) {
                return null;
            }
            String str2 = StringUtils.m61888d(str.substring(0, 1)) + str.substring(1);
            String str3 = StringUtils.m61887e(str.substring(0, 1)) + str.substring(1);
            if (this.f6313d.containsKey(str3)) {
                return this.f6313d.get(str3);
            }
            return this.f6313d.containsKey(str2) ? this.f6313d.get(str2) : "";
        }

        /* renamed from: a */
        public static JsonErrorResponse m65944a(HttpResponse httpResponse) throws IOException {
            int e = httpResponse.m65959e();
            Map<String, String> b = JsonUtils.m61769b(new BufferedReader(new InputStreamReader(httpResponse.m65962b(), StringUtils.f9201a)));
            String str = httpResponse.m65963a().get(JsonErrorResponseHandler.f6307a);
            if (str != null) {
                int indexOf = str.indexOf(58);
                if (indexOf != -1) {
                    str = str.substring(0, indexOf);
                }
            } else if (b.containsKey("__type")) {
                String str2 = b.get("__type");
                str = str2.substring(str2.lastIndexOf("#") + 1);
            }
            return new JsonErrorResponse(e, str, b);
        }
    }
}
