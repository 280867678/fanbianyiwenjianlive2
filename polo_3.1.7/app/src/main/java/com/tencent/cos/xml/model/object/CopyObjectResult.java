package com.tencent.cos.xml.model.object;

import com.tencent.cos.xml.common.ClientErrorCode;
import com.tencent.cos.xml.exception.CosXmlClientException;
import com.tencent.cos.xml.exception.CosXmlServiceException;
import com.tencent.cos.xml.model.CosXmlResult;
import com.tencent.cos.xml.model.tag.CopyObject;
import com.tencent.cos.xml.model.tag.CosError;
import com.tencent.cos.xml.transfer.XmlSlimParser;
import com.tencent.cos.xml.utils.CloseUtil;
import com.tencent.qcloud.core.http.HttpResponse;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes2.dex */
public class CopyObjectResult extends CosXmlResult {
    public CopyObject copyObject;

    @Override // com.tencent.cos.xml.model.CosXmlResult
    public void parseResponseBody(HttpResponse httpResponse) throws CosXmlServiceException, CosXmlClientException {
        Throwable th;
        XmlPullParserException e2;
        IOException e3;
        byte[] bytes;
        super.parseResponseBody(httpResponse);
        ByteArrayInputStream byteArrayInputStream = null;
        try {
            try {
                this.copyObject = new CopyObject();
                bytes = httpResponse.bytes();
                byteArrayInputStream = new ByteArrayInputStream(bytes);
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                XmlSlimParser.parseCopyObjectResult(byteArrayInputStream, this.copyObject);
                if (this.copyObject.eTag == null && bytes != null && bytes.length > 0) {
                    byteArrayInputStream.reset();
                    CosXmlServiceException cosXmlServiceException = new CosXmlServiceException("failed");
                    CosError cosError = new CosError();
                    XmlSlimParser.parseError(byteArrayInputStream, cosError);
                    cosXmlServiceException.setErrorCode(cosError.code);
                    cosXmlServiceException.setErrorMessage(cosError.message);
                    cosXmlServiceException.setRequestId(cosError.requestId);
                    cosXmlServiceException.setServiceName(cosError.resource);
                    cosXmlServiceException.setStatusCode(httpResponse.code());
                    throw cosXmlServiceException;
                }
                CloseUtil.closeQuietly(byteArrayInputStream);
            } catch (IOException e4) {
                e3 = e4;
                throw new CosXmlClientException(ClientErrorCode.POOR_NETWORK.getCode(), e3);
            } catch (XmlPullParserException e5) {
                e2 = e5;
                throw new CosXmlClientException(ClientErrorCode.SERVERERROR.getCode(), e2);
            } catch (Throwable th3) {
                th = th3;
                CloseUtil.closeQuietly(byteArrayInputStream);
                throw th;
            }
        } catch (IOException e6) {
            e3 = e6;
        } catch (XmlPullParserException e7) {
            e2 = e7;
        }
    }

    @Override // com.tencent.cos.xml.model.CosXmlResult
    public String printResult() {
        CopyObject copyObject = this.copyObject;
        return copyObject != null ? copyObject.toString() : super.printResult();
    }
}
