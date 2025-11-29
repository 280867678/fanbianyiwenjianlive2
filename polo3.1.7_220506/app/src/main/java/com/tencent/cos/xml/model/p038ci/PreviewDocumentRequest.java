package com.tencent.cos.xml.model.p038ci;

import com.tencent.cos.xml.common.ClientErrorCode;
import com.tencent.cos.xml.exception.CosXmlClientException;
import com.tencent.cos.xml.model.object.GetObjectRequest;

/* renamed from: com.tencent.cos.xml.model.ci.PreviewDocumentRequest */
/* loaded from: classes2.dex */
public class PreviewDocumentRequest extends GetObjectRequest {
    public int page;

    public PreviewDocumentRequest(String str, String str2, String str3, int i) {
        this(str, str2, str3, i + ".jpg", i);
    }

    @Override // com.tencent.cos.xml.model.object.ObjectRequest, com.tencent.cos.xml.model.CosXmlRequest
    public void checkParameters() throws CosXmlClientException {
        super.checkParameters();
        if (this.page < 1) {
            throw new CosXmlClientException(ClientErrorCode.INVALID_ARGUMENT.getCode(), "Please set a valid page number");
        }
    }

    @Override // com.tencent.cos.xml.model.object.GetObjectRequest, com.tencent.cos.xml.model.CosXmlRequest
    public String getMethod() {
        return "GET";
    }

    public PreviewDocumentRequest setSrcType(String str) {
        this.queryParameters.put("srcType", str);
        return this;
    }

    public PreviewDocumentRequest(String str, String str2, String str3, String str4, int i) {
        super(str, str2, str3, str4);
        this.queryParameters.put("ci-process", "doc-preview");
        this.page = i;
        this.queryParameters.put("page", String.valueOf(i));
    }
}
