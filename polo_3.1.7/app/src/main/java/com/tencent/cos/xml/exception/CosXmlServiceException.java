package com.tencent.cos.xml.exception;

import com.tencent.qcloud.core.common.QCloudServiceException;

/* loaded from: classes2.dex */
public class CosXmlServiceException extends QCloudServiceException {
    public static final long serialVersionUID = 1;
    public String httpMsg;

    public CosXmlServiceException(String str) {
        super(null);
        this.httpMsg = str;
    }

    public String getHttpMessage() {
        return this.httpMsg;
    }

    @Override // com.tencent.qcloud.core.common.QCloudServiceException, java.lang.Throwable
    public String getMessage() {
        return getErrorMessage() + " (Service: " + getServiceName() + "; Status Code: " + getStatusCode() + "; Status Message: " + this.httpMsg + "; Error Code: " + getErrorCode() + "; Request ID: " + getRequestId() + ")";
    }

    public CosXmlServiceException(String str, Exception exc) {
        super(str, exc);
    }

    public CosXmlServiceException(QCloudServiceException qCloudServiceException) {
        super(null);
        setErrorCode(qCloudServiceException.getErrorCode());
        setErrorMessage(qCloudServiceException.getErrorMessage());
        setRequestId(qCloudServiceException.getRequestId());
        setServiceName(qCloudServiceException.getServiceName());
        setStatusCode(qCloudServiceException.getStatusCode());
    }
}
