package com.tencent.cos.xml.model.object;

import com.slzhibo.library.utils.ConstantUtils;
import com.tencent.cos.xml.CosXmlSimpleService;
import com.tencent.cos.xml.common.COSRequestHeaderKey;
import com.tencent.cos.xml.common.COSStorageClass;
import com.tencent.cos.xml.common.ClientErrorCode;
import com.tencent.cos.xml.exception.CosXmlClientException;
import com.tencent.cos.xml.listener.CosXmlProgressListener;
import com.tencent.cos.xml.utils.DateUtils;
import com.tencent.cos.xml.utils.DigestUtils;
import com.tencent.qcloud.core.auth.COSXmlSignSourceProvider;
import com.tencent.qcloud.core.auth.QCloudCredentials;
import com.tencent.qcloud.core.auth.QCloudSignSourceProvider;
import com.tencent.qcloud.core.http.HttpConstants;
import com.tencent.qcloud.core.http.HttpRequest;
import com.tencent.qcloud.core.http.MultipartStreamRequestBody;
import com.tencent.qcloud.core.http.RequestBodySerializer;
import com.tencent.qcloud.core.util.QCloudHttpUtils;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class PostObjectRequest extends ObjectRequest implements e.u.b.a.a.a.a {
    public long contentLength;
    public b formStruct;
    public long offset;
    public CosXmlProgressListener progressListener;

    /* loaded from: classes2.dex */
    public static class Policy {
        public JSONArray conditions = new JSONArray();
        public String expiration;

        public void addConditions(String str, String str2, boolean z) throws CosXmlClientException {
            if (z) {
                JSONArray jSONArray = new JSONArray();
                jSONArray.put("starts-with");
                jSONArray.put(str);
                jSONArray.put(str2);
                this.conditions.put(jSONArray);
                return;
            }
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(str, str2);
                this.conditions.put(jSONObject);
            } catch (JSONException e2) {
                throw new CosXmlClientException(ClientErrorCode.INVALID_ARGUMENT.getCode(), e2);
            }
        }

        public void addContentConditions(int i2, int i3) {
            JSONArray jSONArray = new JSONArray();
            jSONArray.put("content-length-range");
            jSONArray.put(i2);
            jSONArray.put(i3);
            this.conditions.put(jSONArray);
        }

        public String content() {
            JSONObject jSONObject = new JSONObject();
            try {
                if (this.expiration != null) {
                    jSONObject.put("expiration", this.expiration);
                }
                jSONObject.put("conditions", this.conditions);
                return jSONObject.toString();
            } catch (JSONException unused) {
                return null;
            }
        }

        public void setExpiration(long j) {
            this.expiration = DateUtils.getFormatTime("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", j);
        }

        public void setExpiration(String str) {
            this.expiration = str;
        }
    }

    /* loaded from: classes2.dex */
    public class b {

        /* renamed from: a  reason: collision with root package name */
        public String f6270a;

        /* renamed from: c  reason: collision with root package name */
        public String f6272c;

        /* renamed from: d  reason: collision with root package name */
        public String f6273d;

        /* renamed from: e  reason: collision with root package name */
        public String f6274e;

        /* renamed from: g  reason: collision with root package name */
        public String f6276g;

        /* renamed from: h  reason: collision with root package name */
        public Policy f6277h;

        /* renamed from: i  reason: collision with root package name */
        public String f6278i;
        public byte[] j;
        public InputStream k;

        /* renamed from: b  reason: collision with root package name */
        public Map<String, String> f6271b = new LinkedHashMap();

        /* renamed from: f  reason: collision with root package name */
        public Map<String, String> f6275f = new LinkedHashMap();

        public b() {
        }

        public void a() throws CosXmlClientException {
            if (PostObjectRequest.this.formStruct.f6272c == null) {
                throw new CosXmlClientException(ClientErrorCode.INVALID_ARGUMENT.getCode(), "cosPath = null ");
            } else if (this.f6278i == null && this.j == null && this.k == null) {
                throw new CosXmlClientException(ClientErrorCode.INVALID_ARGUMENT.getCode(), "data souce = null");
            } else {
                String str = this.f6278i;
                if (str != null) {
                    File file = new File(str);
                    if (!file.exists() || !file.isFile()) {
                        throw new CosXmlClientException(ClientErrorCode.INVALID_ARGUMENT.getCode(), "srcPath is invalid");
                    }
                }
            }
        }

        public Map<String, String> b() {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            String str = this.f6270a;
            if (str != null) {
                linkedHashMap.put("acl", str);
            }
            for (Map.Entry<String, String> entry : this.f6271b.entrySet()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
            linkedHashMap.put("key", this.f6272c);
            String str2 = this.f6273d;
            if (str2 != null) {
                linkedHashMap.put("success_action_redirect", str2);
            }
            String str3 = this.f6274e;
            if (str3 != null) {
                linkedHashMap.put("success_action_status", str3);
            } else {
                linkedHashMap.put("success_action_status", ConstantUtils.QM_TASK_STATUS_204);
            }
            for (Map.Entry<String, String> entry2 : this.f6275f.entrySet()) {
                linkedHashMap.put(entry2.getKey(), entry2.getValue());
            }
            String str4 = this.f6276g;
            if (str4 != null) {
                linkedHashMap.put(COSRequestHeaderKey.X_COS_STORAGE_CLASS_, str4);
            }
            Policy policy = this.f6277h;
            if (policy != null) {
                try {
                    linkedHashMap.put("policy", DigestUtils.getBase64(policy.content()));
                } catch (CosXmlClientException unused) {
                }
            }
            return linkedHashMap;
        }
    }

    /* loaded from: classes2.dex */
    public static class c extends COSXmlSignSourceProvider {
        public c() {
        }

        @Override // com.tencent.qcloud.core.auth.COSXmlSignSourceProvider, com.tencent.qcloud.core.auth.QCloudSignSourceProvider
        public <T> void onSignRequestSuccess(HttpRequest<T> httpRequest, QCloudCredentials qCloudCredentials, String str) {
            super.onSignRequestSuccess(httpRequest, qCloudCredentials, str);
            ((MultipartStreamRequestBody) httpRequest.getRequestBody()).setSign(str);
            httpRequest.removeHeader(HttpConstants.Header.AUTHORIZATION);
        }
    }

    public PostObjectRequest(String str, String str2) {
        super(str, "/");
        this.formStruct = new b();
        this.offset = 0L;
        this.contentLength = -1L;
        this.formStruct.f6272c = str2;
    }

    @Override // com.tencent.cos.xml.model.object.ObjectRequest, com.tencent.cos.xml.model.CosXmlRequest
    public void checkParameters() throws CosXmlClientException {
        super.checkParameters();
        this.formStruct.a();
    }

    @Override // com.tencent.cos.xml.model.CosXmlRequest
    public String getMethod() {
        return "POST";
    }

    public CosXmlProgressListener getProgressListener() {
        return this.progressListener;
    }

    @Override // com.tencent.cos.xml.model.CosXmlRequest
    public RequestBodySerializer getRequestBody() throws CosXmlClientException {
        MultipartStreamRequestBody multipartStreamRequestBody = new MultipartStreamRequestBody();
        multipartStreamRequestBody.setBodyParameters(this.formStruct.b());
        b bVar = this.formStruct;
        String str = bVar.f6278i;
        if (str != null) {
            File file = new File(str);
            multipartStreamRequestBody.setContent((String) null, "file", file.getName(), file, this.offset, this.contentLength);
            return RequestBodySerializer.multiPart(multipartStreamRequestBody);
        }
        byte[] bArr = bVar.j;
        if (bArr != null) {
            multipartStreamRequestBody.setContent((String) null, "file", "data.txt", bArr, this.offset, this.contentLength);
            return RequestBodySerializer.multiPart(multipartStreamRequestBody);
        } else if (bVar.k == null) {
            return null;
        } else {
            try {
                File file2 = new File(CosXmlSimpleService.appCachePath, String.valueOf(System.currentTimeMillis()));
                multipartStreamRequestBody.setContent(null, "file", file2.getName(), file2, this.formStruct.k, this.offset, this.contentLength);
                return RequestBodySerializer.multiPart(multipartStreamRequestBody);
            } catch (IOException e2) {
                throw new CosXmlClientException(ClientErrorCode.INVALID_ARGUMENT.getCode(), e2);
            }
        }
    }

    @Override // com.tencent.cos.xml.model.CosXmlRequest
    public QCloudSignSourceProvider getSignSourceProvider() {
        if (this.signSourceProvider == null) {
            this.signSourceProvider = new c();
            ((COSXmlSignSourceProvider) this.signSourceProvider).setHeaderPairsForSign(QCloudHttpUtils.transformToMultiMap(this.formStruct.b()));
        }
        return this.signSourceProvider;
    }

    public void setAcl(String str) {
        this.formStruct.f6270a = str;
    }

    public void setCacheControl(String str) {
        this.formStruct.f6271b.put("Cache-Control", str);
    }

    public void setContentDisposition(String str) {
        this.formStruct.f6271b.put("Content-Disposition", str);
    }

    public void setContentEncoding(String str) {
        this.formStruct.f6271b.put("Content-Encoding", str);
    }

    public void setContentType(String str) {
        this.formStruct.f6271b.put("Content-Type", str);
    }

    public void setCosStorageClass(String str) {
        this.formStruct.f6276g = str;
    }

    public void setCustomerHeader(String str, String str2) {
        if (str != null && str2 != null) {
            this.formStruct.f6275f.put(str, str2);
        }
    }

    public void setExpires(String str) {
        this.formStruct.f6271b.put("Expires", str);
    }

    public void setHeader(String str, String str2) {
        if (str != null && str2 != null) {
            this.formStruct.f6271b.put(str, str2);
        }
    }

    public void setPolicy(Policy policy) {
        this.formStruct.f6277h = policy;
    }

    public void setProgressListener(CosXmlProgressListener cosXmlProgressListener) {
        this.progressListener = cosXmlProgressListener;
    }

    public void setRange(long j, long j2) {
        this.offset = j;
        this.contentLength = j2;
    }

    @Override // com.tencent.cos.xml.model.CosXmlRequest
    public void setSignParamsAndHeaders(Set<String> set, Set<String> set2) {
        c cVar = new c();
        cVar.parameters(set);
        cVar.headers(set2);
        cVar.setHeaderPairsForSign(QCloudHttpUtils.transformToMultiMap(this.formStruct.b()));
        setSignSourceProvider(cVar);
    }

    public void setStroageClass(COSStorageClass cOSStorageClass) {
        this.formStruct.f6271b.put(COSRequestHeaderKey.X_COS_STORAGE_CLASS_, cOSStorageClass.getStorageClass());
    }

    public void setSuccessActionRedirect(String str) {
        this.formStruct.f6273d = str;
    }

    public void setSuccessActionStatus(int i2) {
        this.formStruct.f6274e = String.valueOf(i2);
    }

    public void setTrafficLimit(long j) {
        addHeader("x-cos-traffic-limit", String.valueOf(j));
    }

    public Map<String, String> testFormParameters() throws CosXmlClientException {
        return this.formStruct.b();
    }

    public PostObjectRequest(String str, String str2, String str3) {
        this(str, str2);
        this.formStruct.f6278i = str3;
    }

    public PostObjectRequest(String str, String str2, byte[] bArr) {
        this(str, str2);
        this.formStruct.j = bArr;
    }

    public PostObjectRequest(String str, String str2, InputStream inputStream) {
        this(str, str2);
        this.formStruct.k = inputStream;
    }
}
