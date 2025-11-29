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
import p067e.p452u.p455b.p456a.p457a.p458a.TransferRequest;

/* loaded from: classes2.dex */
public class PostObjectRequest extends ObjectRequest implements TransferRequest {
    public long contentLength;
    public C3327b formStruct;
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
            } catch (JSONException e) {
                throw new CosXmlClientException(ClientErrorCode.INVALID_ARGUMENT.getCode(), e);
            }
        }

        public void addContentConditions(int i, int i2) {
            JSONArray jSONArray = new JSONArray();
            jSONArray.put("content-length-range");
            jSONArray.put(i);
            jSONArray.put(i2);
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

    /* renamed from: com.tencent.cos.xml.model.object.PostObjectRequest$b */
    /* loaded from: classes2.dex */
    public class C3327b {

        /* renamed from: a */
        public String f10229a;

        /* renamed from: c */
        public String f10231c;

        /* renamed from: d */
        public String f10232d;

        /* renamed from: e */
        public String f10233e;

        /* renamed from: g */
        public String f10235g;

        /* renamed from: h */
        public Policy f10236h;

        /* renamed from: i */
        public String f10237i;

        /* renamed from: j */
        public byte[] f10238j;

        /* renamed from: k */
        public InputStream f10239k;

        /* renamed from: b */
        public Map<String, String> f10230b = new LinkedHashMap();

        /* renamed from: f */
        public Map<String, String> f10234f = new LinkedHashMap();

        public C3327b() {
        }

        /* renamed from: a */
        public void m12503a() throws CosXmlClientException {
            if (PostObjectRequest.this.formStruct.f10231c == null) {
                throw new CosXmlClientException(ClientErrorCode.INVALID_ARGUMENT.getCode(), "cosPath = null ");
            } else if (this.f10237i == null && this.f10238j == null && this.f10239k == null) {
                throw new CosXmlClientException(ClientErrorCode.INVALID_ARGUMENT.getCode(), "data souce = null");
            } else {
                String str = this.f10237i;
                if (str != null) {
                    File file = new File(str);
                    if (!file.exists() || !file.isFile()) {
                        throw new CosXmlClientException(ClientErrorCode.INVALID_ARGUMENT.getCode(), "srcPath is invalid");
                    }
                }
            }
        }

        /* renamed from: b */
        public Map<String, String> m12502b() {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            String str = this.f10229a;
            if (str != null) {
                linkedHashMap.put("acl", str);
            }
            for (Map.Entry<String, String> entry : this.f10230b.entrySet()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
            linkedHashMap.put("key", this.f10231c);
            String str2 = this.f10232d;
            if (str2 != null) {
                linkedHashMap.put("success_action_redirect", str2);
            }
            String str3 = this.f10233e;
            if (str3 != null) {
                linkedHashMap.put("success_action_status", str3);
            } else {
                linkedHashMap.put("success_action_status", ConstantUtils.QM_TASK_STATUS_204);
            }
            for (Map.Entry<String, String> entry2 : this.f10234f.entrySet()) {
                linkedHashMap.put(entry2.getKey(), entry2.getValue());
            }
            String str4 = this.f10235g;
            if (str4 != null) {
                linkedHashMap.put(COSRequestHeaderKey.X_COS_STORAGE_CLASS_, str4);
            }
            Policy policy = this.f10236h;
            if (policy != null) {
                try {
                    linkedHashMap.put("policy", DigestUtils.getBase64(policy.content()));
                } catch (CosXmlClientException unused) {
                }
            }
            return linkedHashMap;
        }
    }

    /* renamed from: com.tencent.cos.xml.model.object.PostObjectRequest$c */
    /* loaded from: classes2.dex */
    public static class C3328c extends COSXmlSignSourceProvider {
        public C3328c() {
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
        this.formStruct = new C3327b();
        this.offset = 0L;
        this.contentLength = -1L;
        this.formStruct.f10231c = str2;
    }

    @Override // com.tencent.cos.xml.model.object.ObjectRequest, com.tencent.cos.xml.model.CosXmlRequest
    public void checkParameters() throws CosXmlClientException {
        super.checkParameters();
        this.formStruct.m12503a();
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
        multipartStreamRequestBody.setBodyParameters(this.formStruct.m12502b());
        C3327b bVar = this.formStruct;
        String str = bVar.f10237i;
        if (str != null) {
            File file = new File(str);
            multipartStreamRequestBody.setContent((String) null, "file", file.getName(), file, this.offset, this.contentLength);
            return RequestBodySerializer.multiPart(multipartStreamRequestBody);
        }
        byte[] bArr = bVar.f10238j;
        if (bArr != null) {
            multipartStreamRequestBody.setContent((String) null, "file", "data.txt", bArr, this.offset, this.contentLength);
            return RequestBodySerializer.multiPart(multipartStreamRequestBody);
        } else if (bVar.f10239k == null) {
            return null;
        } else {
            try {
                File file2 = new File(CosXmlSimpleService.appCachePath, String.valueOf(System.currentTimeMillis()));
                multipartStreamRequestBody.setContent(null, "file", file2.getName(), file2, this.formStruct.f10239k, this.offset, this.contentLength);
                return RequestBodySerializer.multiPart(multipartStreamRequestBody);
            } catch (IOException e) {
                throw new CosXmlClientException(ClientErrorCode.INVALID_ARGUMENT.getCode(), e);
            }
        }
    }

    @Override // com.tencent.cos.xml.model.CosXmlRequest
    public QCloudSignSourceProvider getSignSourceProvider() {
        if (this.signSourceProvider == null) {
            this.signSourceProvider = new C3328c();
            ((COSXmlSignSourceProvider) this.signSourceProvider).setHeaderPairsForSign(QCloudHttpUtils.transformToMultiMap(this.formStruct.m12502b()));
        }
        return this.signSourceProvider;
    }

    public void setAcl(String str) {
        this.formStruct.f10229a = str;
    }

    public void setCacheControl(String str) {
        this.formStruct.f10230b.put("Cache-Control", str);
    }

    public void setContentDisposition(String str) {
        this.formStruct.f10230b.put("Content-Disposition", str);
    }

    public void setContentEncoding(String str) {
        this.formStruct.f10230b.put("Content-Encoding", str);
    }

    public void setContentType(String str) {
        this.formStruct.f10230b.put("Content-Type", str);
    }

    public void setCosStorageClass(String str) {
        this.formStruct.f10235g = str;
    }

    public void setCustomerHeader(String str, String str2) {
        if (str != null && str2 != null) {
            this.formStruct.f10234f.put(str, str2);
        }
    }

    public void setExpires(String str) {
        this.formStruct.f10230b.put("Expires", str);
    }

    public void setHeader(String str, String str2) {
        if (str != null && str2 != null) {
            this.formStruct.f10230b.put(str, str2);
        }
    }

    public void setPolicy(Policy policy) {
        this.formStruct.f10236h = policy;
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
        C3328c cVar = new C3328c();
        cVar.parameters(set);
        cVar.headers(set2);
        cVar.setHeaderPairsForSign(QCloudHttpUtils.transformToMultiMap(this.formStruct.m12502b()));
        setSignSourceProvider(cVar);
    }

    public void setStroageClass(COSStorageClass cOSStorageClass) {
        this.formStruct.f10230b.put(COSRequestHeaderKey.X_COS_STORAGE_CLASS_, cOSStorageClass.getStorageClass());
    }

    public void setSuccessActionRedirect(String str) {
        this.formStruct.f10232d = str;
    }

    public void setSuccessActionStatus(int i) {
        this.formStruct.f10233e = String.valueOf(i);
    }

    public void setTrafficLimit(long j) {
        addHeader("x-cos-traffic-limit", String.valueOf(j));
    }

    public Map<String, String> testFormParameters() throws CosXmlClientException {
        return this.formStruct.m12502b();
    }

    public PostObjectRequest(String str, String str2, String str3) {
        this(str, str2);
        this.formStruct.f10237i = str3;
    }

    public PostObjectRequest(String str, String str2, byte[] bArr) {
        this(str, str2);
        this.formStruct.f10238j = bArr;
    }

    public PostObjectRequest(String str, String str2, InputStream inputStream) {
        this(str, str2);
        this.formStruct.f10239k = inputStream;
    }
}
