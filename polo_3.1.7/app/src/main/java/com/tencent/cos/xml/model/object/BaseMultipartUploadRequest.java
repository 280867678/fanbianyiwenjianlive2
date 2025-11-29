package com.tencent.cos.xml.model.object;

import com.tencent.cos.xml.CosXmlServiceConfig;
import com.tencent.qcloud.core.auth.STSCredentialScope;

/* loaded from: classes2.dex */
public abstract class BaseMultipartUploadRequest extends ObjectRequest {
    public BaseMultipartUploadRequest(String str, String str2) {
        super(str, str2);
    }

    @Override // com.tencent.cos.xml.model.CosXmlRequest
    public STSCredentialScope[] getSTSCredentialScope(CosXmlServiceConfig cosXmlServiceConfig) {
        String[] strArr = {"name/cos:InitiateMultipartUpload", "name/cos:ListParts", "name/cos:UploadPart", "name/cos:CompleteMultipartUpload", "name/cos:AbortMultipartUpload"};
        STSCredentialScope[] sTSCredentialScopeArr = new STSCredentialScope[strArr.length];
        int i2 = 0;
        for (String str : strArr) {
            i2++;
            sTSCredentialScopeArr[i2] = new STSCredentialScope(str, cosXmlServiceConfig.getBucket(this.bucket), cosXmlServiceConfig.getRegion(), getPath(cosXmlServiceConfig));
        }
        return sTSCredentialScopeArr;
    }
}
