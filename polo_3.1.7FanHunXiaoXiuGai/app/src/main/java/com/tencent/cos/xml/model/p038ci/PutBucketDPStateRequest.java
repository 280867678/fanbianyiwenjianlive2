package com.tencent.cos.xml.model.p038ci;

import com.tencent.cos.xml.CosXmlServiceConfig;
import com.tencent.cos.xml.exception.CosXmlClientException;
import com.tencent.cos.xml.model.bucket.BucketRequest;
import com.tencent.qcloud.core.http.RequestBodySerializer;

/* renamed from: com.tencent.cos.xml.model.ci.PutBucketDPStateRequest */
/* loaded from: classes2.dex */
public class PutBucketDPStateRequest extends BucketRequest {
    public boolean enable;

    public PutBucketDPStateRequest(String str) {
        this(str, null);
    }

    @Override // com.tencent.cos.xml.model.CosXmlRequest
    public String getMethod() {
        return "POST";
    }

    @Override // com.tencent.cos.xml.model.bucket.BucketRequest, com.tencent.cos.xml.model.CosXmlRequest
    public String getPath(CosXmlServiceConfig cosXmlServiceConfig) {
        return "/docbucket";
    }

    @Override // com.tencent.cos.xml.model.CosXmlRequest
    public RequestBodySerializer getRequestBody() throws CosXmlClientException {
        return RequestBodySerializer.string("text/plain", "");
    }

    @Override // com.tencent.cos.xml.model.CosXmlRequest
    public String getRequestHost(CosXmlServiceConfig cosXmlServiceConfig) {
        return cosXmlServiceConfig.getRequestHost(this.region, this.bucket, CosXmlServiceConfig.CI_HOST_FORMAT);
    }

    public PutBucketDPStateRequest(String str, String str2) {
        super(str);
        this.enable = false;
        this.region = str2;
        addNoSignHeader("Content-Type");
        addNoSignHeader("Content-Length");
    }
}
