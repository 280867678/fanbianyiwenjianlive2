package com.amazonaws.services.p054s3.model.transform;

import com.amazonaws.services.p054s3.model.InitiateMultipartUploadResult;
import com.amazonaws.transform.Unmarshaller;
import java.io.InputStream;

/* renamed from: com.amazonaws.services.s3.model.transform.Unmarshallers$InitiateMultipartUploadResultUnmarshaller */
public final class Unmarshallers$InitiateMultipartUploadResultUnmarshaller implements Unmarshaller<InitiateMultipartUploadResult, InputStream> {
    public InitiateMultipartUploadResult unmarshall(InputStream inputStream) throws Exception {
        return new XmlResponsesSaxParser().parseInitiateMultipartUploadResponse(inputStream).getInitiateMultipartUploadResult();
    }
}
