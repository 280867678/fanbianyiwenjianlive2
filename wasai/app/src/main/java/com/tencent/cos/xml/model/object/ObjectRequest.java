package com.tencent.cos.xml.model.object;

import com.tencent.cos.xml.exception.CosXmlClientException;
import com.tencent.cos.xml.model.CosXmlRequest;

/* loaded from: classes.dex */
public abstract class ObjectRequest extends CosXmlRequest {
    protected String bucket;
    protected String cosPath;

    public ObjectRequest(String str, String str2) {
        this.bucket = str;
        this.cosPath = str2;
    }

    @Override // com.tencent.cos.xml.model.CosXmlRequest
    public String getHostPrefix() {
        return this.bucket;
    }

    @Override // com.tencent.cos.xml.model.CosXmlRequest
    public String getPath() {
        String str = this.cosPath;
        if (str == null || str.startsWith("/")) {
            return this.cosPath;
        }
        return "/" + this.cosPath;
    }

    @Override // com.tencent.cos.xml.model.CosXmlRequest
    public void checkParameters() throws CosXmlClientException {
        if (this.bucket == null) {
            throw new CosXmlClientException("bucket must not be null ");
        } else if (this.cosPath == null) {
            throw new CosXmlClientException("cosPath must not be null ");
        }
    }
}
