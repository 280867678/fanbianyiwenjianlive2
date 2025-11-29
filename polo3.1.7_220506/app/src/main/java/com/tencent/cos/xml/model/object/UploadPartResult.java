package com.tencent.cos.xml.model.object;

import com.lzy.okgo.model.HttpHeaders;
import com.tencent.cos.xml.exception.CosXmlClientException;
import com.tencent.cos.xml.exception.CosXmlServiceException;
import com.tencent.cos.xml.model.CosXmlResult;
import com.tencent.qcloud.core.http.HttpResponse;

/* loaded from: classes2.dex */
public final class UploadPartResult extends CosXmlResult {
    public String eTag;

    @Override // com.tencent.cos.xml.model.CosXmlResult
    public void parseResponseBody(HttpResponse httpResponse) throws CosXmlServiceException, CosXmlClientException {
        super.parseResponseBody(httpResponse);
        this.eTag = httpResponse.header(HttpHeaders.HEAD_KEY_E_TAG);
    }

    @Override // com.tencent.cos.xml.model.CosXmlResult
    public String printResult() {
        return this.eTag;
    }
}
