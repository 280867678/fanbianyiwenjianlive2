package com.tencent.cos.xml.model.bucket;

import com.tencent.cos.xml.exception.CosXmlClientException;
import com.tencent.cos.xml.model.CosXmlRequest;

/* loaded from: classes.dex */
public abstract class BucketRequest extends CosXmlRequest {
    protected String bucket;

    @Override // com.tencent.cos.xml.model.CosXmlRequest
    public String getPath() {
        return "/";
    }

    public BucketRequest(String str) {
        this.bucket = str;
    }

    @Override // com.tencent.cos.xml.model.CosXmlRequest
    public String getHostPrefix() {
        return this.bucket;
    }

    @Override // com.tencent.cos.xml.model.CosXmlRequest
    public void checkParameters() throws CosXmlClientException {
        if (this.bucket == null) {
            throw new CosXmlClientException("bucket must not be null");
        }
    }
}
