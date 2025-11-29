package com.tencent.cos.xml.model.object;

import com.tencent.cos.xml.common.COSRequestHeaderKey;
import com.tencent.cos.xml.common.ClientErrorCode;
import com.tencent.cos.xml.exception.CosXmlClientException;
import com.tencent.cos.xml.model.object.CopyObjectRequest;
import java.util.Map;

/* loaded from: classes2.dex */
public class UploadPartCopyRequest extends CopyObjectRequest {
    public int partNumber;
    public String uploadId;

    public UploadPartCopyRequest(String str, String str2, int i2, String str3, CopyObjectRequest.CopySourceStruct copySourceStruct) throws CosXmlClientException {
        this(str, str2, i2, str3, copySourceStruct, -1L, -1L);
    }

    @Override // com.tencent.cos.xml.model.object.CopyObjectRequest, com.tencent.cos.xml.model.object.ObjectRequest, com.tencent.cos.xml.model.CosXmlRequest
    public void checkParameters() throws CosXmlClientException {
        super.checkParameters();
        if (this.requestURL == null) {
            if (this.partNumber <= 0) {
                throw new CosXmlClientException(ClientErrorCode.INVALID_ARGUMENT.getCode(), "partNumber must be >= 1");
            } else if (this.uploadId == null) {
                throw new CosXmlClientException(ClientErrorCode.INVALID_ARGUMENT.getCode(), "uploadID must not be null");
            }
        }
    }

    @Override // com.tencent.cos.xml.model.CosXmlRequest
    public Map<String, String> getQueryString() {
        this.queryParameters.put("partNumber", String.valueOf(this.partNumber));
        this.queryParameters.put("uploadId", this.uploadId);
        return super.getQueryString();
    }

    public void setCopyRange(long j, long j2) {
        if (j >= 0 && j2 >= j) {
            addHeader(COSRequestHeaderKey.X_COS_COPY_SOURCE_RANGE, "bytes=" + j + "-" + j2);
        }
    }

    public UploadPartCopyRequest(String str, String str2, int i2, String str3, CopyObjectRequest.CopySourceStruct copySourceStruct, long j, long j2) {
        super(str, str2, copySourceStruct);
        this.partNumber = -1;
        this.uploadId = null;
        this.partNumber = i2;
        this.uploadId = str3;
        setCopyRange(j, j2);
    }
}
