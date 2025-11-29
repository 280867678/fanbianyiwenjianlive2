package com.tencent.cos.xml.model.bucket;

import com.tencent.cos.xml.common.ClientErrorCode;
import com.tencent.cos.xml.exception.CosXmlClientException;
import com.tencent.cos.xml.exception.CosXmlServiceException;
import com.tencent.cos.xml.model.CosXmlResult;
import com.tencent.cos.xml.model.tag.IntelligentTieringConfiguration;
import com.tencent.qcloud.core.http.HttpResponse;
import com.tencent.qcloud.qcloudxml.core.QCloudXml;

/* loaded from: classes2.dex */
public class GetBucketIntelligentTieringResult extends CosXmlResult {
    public IntelligentTieringConfiguration configuration;

    public IntelligentTieringConfiguration getConfiguration() {
        return this.configuration;
    }

    @Override // com.tencent.cos.xml.model.CosXmlResult
    public void parseResponseBody(HttpResponse httpResponse) throws CosXmlClientException, CosXmlServiceException {
        super.parseResponseBody(httpResponse);
        try {
            this.configuration = (IntelligentTieringConfiguration) QCloudXml.fromXml(httpResponse.byteStream(), IntelligentTieringConfiguration.class);
        } catch (Exception e2) {
            throw new CosXmlClientException(ClientErrorCode.INTERNAL_ERROR.getCode(), "", e2.getCause());
        }
    }
}
