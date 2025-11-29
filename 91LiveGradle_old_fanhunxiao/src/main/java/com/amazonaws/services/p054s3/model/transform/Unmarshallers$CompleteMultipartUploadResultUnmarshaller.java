package com.amazonaws.services.p054s3.model.transform;

import com.amazonaws.services.p054s3.model.transform.XmlResponsesSaxParser;
import com.amazonaws.transform.Unmarshaller;
import java.io.InputStream;

/* renamed from: com.amazonaws.services.s3.model.transform.Unmarshallers$CompleteMultipartUploadResultUnmarshaller */
public final class Unmarshallers$CompleteMultipartUploadResultUnmarshaller implements Unmarshaller<XmlResponsesSaxParser.CompleteMultipartUploadHandler, InputStream> {
    public XmlResponsesSaxParser.CompleteMultipartUploadHandler unmarshall(InputStream inputStream) throws Exception {
        return new XmlResponsesSaxParser().parseCompleteMultipartUploadResponse(inputStream);
    }
}
