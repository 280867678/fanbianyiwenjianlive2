package com.tencent.cos.xml.model.object;

import android.net.Uri;
import com.tencent.cos.xml.CosXmlSimpleService;
import com.tencent.cos.xml.common.ClientErrorCode;
import com.tencent.cos.xml.exception.CosXmlClientException;
import com.tencent.cos.xml.listener.CosXmlProgressListener;
import com.tencent.qcloud.core.http.RequestBodySerializer;
import com.tencent.qcloud.core.util.ContextHolder;
import java.io.File;
import java.io.InputStream;
import java.util.Map;
import p067e.p452u.p455b.p456a.p457a.p458a.TransferRequest;

/* loaded from: classes2.dex */
public final class UploadPartRequest extends BaseMultipartUploadRequest implements TransferRequest {
    public byte[] data;
    public long fileContentLength;
    public long fileOffset;
    public InputStream inputStream;
    public int partNumber;
    public CosXmlProgressListener progressListener;
    public String srcPath;
    public String uploadId;
    public Uri uri;

    public UploadPartRequest(String str, String str2) {
        super(str, str2);
        this.fileOffset = -1L;
        this.fileContentLength = -1L;
        setNeedMD5(true);
    }

    @Override // com.tencent.cos.xml.model.object.ObjectRequest, com.tencent.cos.xml.model.CosXmlRequest
    public void checkParameters() throws CosXmlClientException {
        super.checkParameters();
        if (this.requestURL == null) {
            if (this.partNumber <= 0) {
                throw new CosXmlClientException(ClientErrorCode.INVALID_ARGUMENT.getCode(), "partNumber must be >= 1");
            } else if (this.uploadId == null) {
                throw new CosXmlClientException(ClientErrorCode.INVALID_ARGUMENT.getCode(), "uploadID must not be null");
            }
        }
        if (this.srcPath == null && this.data == null && this.inputStream == null && this.uri == null) {
            throw new CosXmlClientException(ClientErrorCode.INVALID_ARGUMENT.getCode(), "Data Source must not be null");
        }
        String str = this.srcPath;
        if (str != null && !new File(str).exists()) {
            throw new CosXmlClientException(ClientErrorCode.INVALID_ARGUMENT.getCode(), "upload file does not exist");
        }
    }

    public byte[] getData() {
        return this.data;
    }

    public long getFileLength() {
        byte[] bArr = this.data;
        if (bArr != null) {
            this.fileContentLength = bArr.length;
        } else {
            String str = this.srcPath;
            if (str != null && this.fileContentLength == -1) {
                this.fileContentLength = new File(str).length();
            }
        }
        return this.fileContentLength;
    }

    @Override // com.tencent.cos.xml.model.CosXmlRequest
    public String getMethod() {
        return "PUT";
    }

    public int getPartNumber() {
        return this.partNumber;
    }

    public CosXmlProgressListener getProgressListener() {
        return this.progressListener;
    }

    @Override // com.tencent.cos.xml.model.CosXmlRequest
    public Map<String, String> getQueryString() {
        this.queryParameters.put("partNumber", String.valueOf(this.partNumber));
        this.queryParameters.put("uploadId", this.uploadId);
        return super.getQueryString();
    }

    @Override // com.tencent.cos.xml.model.CosXmlRequest
    public RequestBodySerializer getRequestBody() throws CosXmlClientException {
        if (this.srcPath == null) {
            byte[] bArr = this.data;
            if (bArr != null) {
                return RequestBodySerializer.bytes(null, bArr);
            }
            if (this.inputStream != null) {
                return RequestBodySerializer.stream(null, new File(CosXmlSimpleService.appCachePath, String.valueOf(System.currentTimeMillis())), this.inputStream);
            }
            if (this.uri == null || ContextHolder.getAppContext() == null) {
                return null;
            }
            return RequestBodySerializer.uri(null, this.uri, ContextHolder.getAppContext(), this.fileOffset, this.fileContentLength);
        } else if (this.fileOffset != -1) {
            return RequestBodySerializer.file(getContentType(), new File(this.srcPath), this.fileOffset, this.fileContentLength);
        } else {
            return RequestBodySerializer.file(getContentType(), new File(this.srcPath));
        }
    }

    public String getSrcPath() {
        return this.srcPath;
    }

    public String getUploadId() {
        return this.uploadId;
    }

    public void setData(byte[] bArr) {
        this.data = bArr;
    }

    public void setPartNumber(int i) {
        this.partNumber = i;
    }

    public void setProgressListener(CosXmlProgressListener cosXmlProgressListener) {
        this.progressListener = cosXmlProgressListener;
    }

    public void setSrcPath(String str) {
        this.srcPath = str;
    }

    public void setTrafficLimit(long j) {
        addHeader("x-cos-traffic-limit", String.valueOf(j));
    }

    public void setUploadId(String str) {
        this.uploadId = str;
    }

    public void setSrcPath(String str, long j, long j2) {
        this.srcPath = str;
        this.fileOffset = j;
        this.fileContentLength = j2;
    }

    public UploadPartRequest(String str, String str2, int i, String str3, String str4) {
        this(str, str2);
        this.partNumber = i;
        this.srcPath = str3;
        this.uploadId = str4;
        this.fileOffset = -1L;
        this.fileContentLength = -1L;
    }

    public UploadPartRequest(String str, String str2, int i, Uri uri, String str3) {
        this(str, str2);
        this.partNumber = i;
        this.uri = uri;
        this.uploadId = str3;
        this.fileOffset = -1L;
        this.fileContentLength = -1L;
    }

    public UploadPartRequest(String str, String str2, int i, String str3, long j, long j2, String str4) {
        this(str, str2);
        this.partNumber = i;
        setSrcPath(str3, j, j2);
        this.uploadId = str4;
    }

    public UploadPartRequest(String str, String str2, int i, Uri uri, long j, long j2, String str3) {
        this(str, str2);
        this.partNumber = i;
        this.uri = uri;
        this.fileOffset = j;
        this.fileContentLength = j2;
        this.uploadId = str3;
    }

    public UploadPartRequest(String str, String str2, int i, byte[] bArr, String str3) {
        this(str, str2);
        this.partNumber = i;
        this.data = bArr;
        this.uploadId = str3;
        this.fileOffset = -1L;
        this.fileContentLength = -1L;
    }

    public UploadPartRequest(String str, String str2, int i, InputStream inputStream, String str3) throws CosXmlClientException {
        this(str, str2);
        this.partNumber = i;
        this.inputStream = inputStream;
        this.uploadId = str3;
        this.fileOffset = -1L;
        this.fileContentLength = -1L;
    }
}
