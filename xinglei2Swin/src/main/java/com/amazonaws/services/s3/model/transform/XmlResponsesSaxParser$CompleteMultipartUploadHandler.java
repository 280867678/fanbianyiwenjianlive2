package com.amazonaws.services.s3.model.transform;

import com.amazonaws.services.s3.internal.ObjectExpirationResult;
import com.amazonaws.services.s3.internal.S3RequesterChargedResult;
import com.amazonaws.services.s3.internal.S3VersionResult;
import com.amazonaws.services.s3.internal.ServerSideEncryptionResult;
import com.amazonaws.services.s3.internal.ServiceUtils;
import com.amazonaws.services.s3.model.AmazonS3Exception;
import com.amazonaws.services.s3.model.CompleteMultipartUploadResult;
import java.util.Date;
import org.xml.sax.Attributes;

public class XmlResponsesSaxParser$CompleteMultipartUploadHandler extends AbstractSSEHandler implements ObjectExpirationResult, S3VersionResult, S3RequesterChargedResult {
    private AmazonS3Exception ase;
    private String errorCode;
    private String hostId;
    private String requestId;
    private CompleteMultipartUploadResult result;

    protected ServerSideEncryptionResult sseResult() {
        return this.result;
    }

    public Date getExpirationTime() {
        CompleteMultipartUploadResult completeMultipartUploadResult = this.result;
        return completeMultipartUploadResult == null ? null : completeMultipartUploadResult.getExpirationTime();
    }

    public void setExpirationTime(Date date) {
        CompleteMultipartUploadResult completeMultipartUploadResult = this.result;
        if (completeMultipartUploadResult != null) {
            completeMultipartUploadResult.setExpirationTime(date);
        }
    }

    public String getExpirationTimeRuleId() {
        CompleteMultipartUploadResult completeMultipartUploadResult = this.result;
        return completeMultipartUploadResult == null ? null : completeMultipartUploadResult.getExpirationTimeRuleId();
    }

    public void setExpirationTimeRuleId(String str) {
        CompleteMultipartUploadResult completeMultipartUploadResult = this.result;
        if (completeMultipartUploadResult != null) {
            completeMultipartUploadResult.setExpirationTimeRuleId(str);
        }
    }

    public void setVersionId(String str) {
        CompleteMultipartUploadResult completeMultipartUploadResult = this.result;
        if (completeMultipartUploadResult != null) {
            completeMultipartUploadResult.setVersionId(str);
        }
    }

    public String getVersionId() {
        CompleteMultipartUploadResult completeMultipartUploadResult = this.result;
        return completeMultipartUploadResult == null ? null : completeMultipartUploadResult.getVersionId();
    }

    public boolean isRequesterCharged() {
        CompleteMultipartUploadResult completeMultipartUploadResult = this.result;
        return completeMultipartUploadResult == null ? false : completeMultipartUploadResult.isRequesterCharged();
    }

    public void setRequesterCharged(boolean z) {
        CompleteMultipartUploadResult completeMultipartUploadResult = this.result;
        if (completeMultipartUploadResult != null) {
            completeMultipartUploadResult.setRequesterCharged(z);
        }
    }

    public CompleteMultipartUploadResult getCompleteMultipartUploadResult() {
        return this.result;
    }

    public AmazonS3Exception getAmazonS3Exception() {
        return this.ase;
    }

    protected void doStartElement(String str, String str2, String str3, Attributes attributes) {
        if (atTopLevel() != null && str2.equals("CompleteMultipartUploadResult") != null) {
            this.result = new CompleteMultipartUploadResult();
        }
    }

    protected void doEndElement(String str, String str2, String str3) {
        str3 = "Error";
        if (atTopLevel() != null) {
            if (str2.equals(str3) != null) {
                str = this.ase;
                if (str != null) {
                    str.setErrorCode(this.errorCode);
                    this.ase.setRequestId(this.requestId);
                    this.ase.setExtendedRequestId(this.hostId);
                }
            }
        } else if (in(new String[]{"CompleteMultipartUploadResult"}) != null) {
            if (str2.equals("Location") != null) {
                this.result.setLocation(getText());
            } else if (str2.equals("Bucket") != null) {
                this.result.setBucketName(getText());
            } else if (str2.equals("Key") != null) {
                this.result.setKey(getText());
            } else if (str2.equals("ETag") != null) {
                this.result.setETag(ServiceUtils.removeQuotes(getText()));
            }
        } else if (in(new String[]{str3}) == null) {
        } else {
            if (str2.equals("Code") != null) {
                this.errorCode = getText();
            } else if (str2.equals("Message") != null) {
                this.ase = new AmazonS3Exception(getText());
            } else if (str2.equals("RequestId") != null) {
                this.requestId = getText();
            } else if (str2.equals("HostId") != null) {
                this.hostId = getText();
            }
        }
    }
}
