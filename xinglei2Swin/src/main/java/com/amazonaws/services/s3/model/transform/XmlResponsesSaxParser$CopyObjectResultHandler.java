package com.amazonaws.services.s3.model.transform;

import com.amazonaws.services.s3.internal.ObjectExpirationResult;
import com.amazonaws.services.s3.internal.S3RequesterChargedResult;
import com.amazonaws.services.s3.internal.S3VersionResult;
import com.amazonaws.services.s3.internal.ServerSideEncryptionResult;
import com.amazonaws.services.s3.internal.ServiceUtils;
import com.amazonaws.services.s3.model.CopyObjectResult;
import java.util.Date;
import org.xml.sax.Attributes;

public class XmlResponsesSaxParser$CopyObjectResultHandler extends AbstractSSEHandler implements ObjectExpirationResult, S3RequesterChargedResult, S3VersionResult {
    private String errorCode = null;
    private String errorHostId = null;
    private String errorMessage = null;
    private String errorRequestId = null;
    private boolean receivedErrorResponse = false;
    private final CopyObjectResult result = new CopyObjectResult();

    public /* bridge */ /* synthetic */ String getSSEAlgorithm() {
        return super.getSSEAlgorithm();
    }

    public /* bridge */ /* synthetic */ String getSSECustomerAlgorithm() {
        return super.getSSECustomerAlgorithm();
    }

    public /* bridge */ /* synthetic */ String getSSECustomerKeyMd5() {
        return super.getSSECustomerKeyMd5();
    }

    protected ServerSideEncryptionResult sseResult() {
        return this.result;
    }

    public Date getLastModified() {
        return this.result.getLastModifiedDate();
    }

    public String getVersionId() {
        return this.result.getVersionId();
    }

    public void setVersionId(String str) {
        this.result.setVersionId(str);
    }

    public Date getExpirationTime() {
        return this.result.getExpirationTime();
    }

    public void setExpirationTime(Date date) {
        this.result.setExpirationTime(date);
    }

    public String getExpirationTimeRuleId() {
        return this.result.getExpirationTimeRuleId();
    }

    public void setExpirationTimeRuleId(String str) {
        this.result.setExpirationTimeRuleId(str);
    }

    public String getETag() {
        return this.result.getETag();
    }

    public String getErrorCode() {
        return this.errorCode;
    }

    public String getErrorHostId() {
        return this.errorHostId;
    }

    public String getErrorMessage() {
        return this.errorMessage;
    }

    public String getErrorRequestId() {
        return this.errorRequestId;
    }

    public boolean isErrorResponse() {
        return this.receivedErrorResponse;
    }

    public boolean isRequesterCharged() {
        return this.result.isRequesterCharged();
    }

    public void setRequesterCharged(boolean z) {
        this.result.setRequesterCharged(z);
    }

    protected void doStartElement(String str, String str2, String str3, Attributes attributes) {
        if (atTopLevel() != null) {
            if (str2.equals("CopyObjectResult") == null) {
                if (str2.equals("CopyPartResult") == null) {
                    if (str2.equals("Error") != null) {
                        this.receivedErrorResponse = true;
                        return;
                    }
                    return;
                }
            }
            this.receivedErrorResponse = null;
        }
    }

    protected void doEndElement(String str, String str2, String str3) {
        if (in(new String[]{"CopyObjectResult"}) == null) {
            if (in(new String[]{"CopyPartResult"}) == null) {
                if (in(new String[]{"Error"}) == null) {
                    return;
                }
                if (str2.equals("Code") != null) {
                    this.errorCode = getText();
                    return;
                } else if (str2.equals("Message") != null) {
                    this.errorMessage = getText();
                    return;
                } else if (str2.equals("RequestId") != null) {
                    this.errorRequestId = getText();
                    return;
                } else if (str2.equals("HostId") != null) {
                    this.errorHostId = getText();
                    return;
                } else {
                    return;
                }
            }
        }
        if (str2.equals("LastModified") != null) {
            this.result.setLastModifiedDate(ServiceUtils.parseIso8601Date(getText()));
        } else if (str2.equals("ETag") != null) {
            this.result.setETag(ServiceUtils.removeQuotes(getText()));
        }
    }
}
