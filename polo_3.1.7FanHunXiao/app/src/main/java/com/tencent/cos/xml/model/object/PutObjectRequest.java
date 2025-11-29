package com.tencent.cos.xml.model.object;

import android.net.Uri;
import com.tencent.cos.xml.CosXmlSimpleService;
import com.tencent.cos.xml.common.COSACL;
import com.tencent.cos.xml.common.COSRequestHeaderKey;
import com.tencent.cos.xml.common.COSStorageClass;
import com.tencent.cos.xml.common.ClientErrorCode;
import com.tencent.cos.xml.exception.CosXmlClientException;
import com.tencent.cos.xml.listener.CosXmlProgressListener;
import com.tencent.cos.xml.model.tag.ACLAccount;
import com.tencent.cos.xml.model.tag.pic.PicOperations;
import com.tencent.qcloud.core.http.RequestBodySerializer;
import com.tencent.qcloud.core.util.ContextHolder;
import java.io.File;
import java.io.InputStream;
import java.net.URL;
import p067e.p452u.p455b.p456a.p457a.p458a.TransferRequest;

/* loaded from: classes2.dex */
public class PutObjectRequest extends ObjectRequest implements TransferRequest {
    public byte[] data;
    public long fileLength;
    public InputStream inputStream;
    public CosXmlProgressListener progressListener;
    public String srcPath;
    public String strData;
    public Uri uri;
    public URL url;

    public PutObjectRequest(String str, String str2) {
        super(str, str2);
        setNeedMD5(true);
    }

    @Override // com.tencent.cos.xml.model.object.ObjectRequest, com.tencent.cos.xml.model.CosXmlRequest
    public void checkParameters() throws CosXmlClientException {
        super.checkParameters();
        if (this.srcPath == null && this.data == null && this.inputStream == null && this.strData == null && this.uri == null && this.url == null) {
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
        String str = this.srcPath;
        if (str != null) {
            this.fileLength = new File(str).length();
        } else {
            byte[] bArr = this.data;
            if (bArr != null) {
                this.fileLength = bArr.length;
            } else {
                String str2 = this.strData;
                if (str2 != null) {
                    this.fileLength = str2.getBytes().length;
                }
            }
        }
        return this.fileLength;
    }

    public InputStream getInputStream() {
        return this.inputStream;
    }

    @Override // com.tencent.cos.xml.model.CosXmlRequest
    public String getMethod() {
        return "PUT";
    }

    public CosXmlProgressListener getProgressListener() {
        return this.progressListener;
    }

    @Override // com.tencent.cos.xml.model.CosXmlRequest
    public RequestBodySerializer getRequestBody() throws CosXmlClientException {
        if (this.srcPath != null) {
            return RequestBodySerializer.file(getContentType(), new File(this.srcPath));
        }
        byte[] bArr = this.data;
        if (bArr != null) {
            return RequestBodySerializer.bytes(null, bArr);
        }
        if (this.inputStream != null) {
            return RequestBodySerializer.stream(null, new File(CosXmlSimpleService.appCachePath, String.valueOf(System.currentTimeMillis())), this.inputStream);
        }
        String str = this.strData;
        if (str != null) {
            return RequestBodySerializer.bytes(null, str.getBytes());
        }
        URL url = this.url;
        if (url != null) {
            return RequestBodySerializer.url(null, url);
        }
        if (this.uri == null || ContextHolder.getAppContext() == null) {
            return null;
        }
        return RequestBodySerializer.uri(null, this.uri, ContextHolder.getAppContext());
    }

    public String getSrcPath() {
        return this.srcPath;
    }

    public String getStrData() {
        return this.strData;
    }

    public Uri getUri() {
        return this.uri;
    }

    public URL getUrl() {
        return this.url;
    }

    public void setCacheControl(String str) {
        if (str != null) {
            addHeader("Cache-Control", str);
        }
    }

    public void setContentDisposition(String str) {
        if (str != null) {
            addHeader("Content-Disposition", str);
        }
    }

    public void setContentEncodeing(String str) {
        if (str != null) {
            addHeader("Content-Encoding", str);
        }
    }

    public void setData(byte[] bArr) {
        this.data = bArr;
    }

    public void setExpires(String str) {
        if (str != null) {
            addHeader("Expires", str);
        }
    }

    public void setInputStream(InputStream inputStream) {
        this.inputStream = inputStream;
    }

    public void setPicOperations(PicOperations picOperations) {
        addHeader("Pic-Operations", picOperations.toJsonStr());
    }

    public void setProgressListener(CosXmlProgressListener cosXmlProgressListener) {
        this.progressListener = cosXmlProgressListener;
    }

    public void setSrcPath(String str) {
        this.srcPath = str;
    }

    public void setStrData(String str) {
        this.strData = str;
    }

    public void setStroageClass(COSStorageClass cOSStorageClass) {
        addHeader(COSRequestHeaderKey.X_COS_STORAGE_CLASS_, cOSStorageClass.getStorageClass());
    }

    public void setTrafficLimit(long j) {
        addHeader("x-cos-traffic-limit", String.valueOf(j));
    }

    public void setUri(Uri uri) {
        this.uri = uri;
    }

    public void setUrl(URL url) {
        this.url = url;
    }

    public void setXCOSACL(COSACL cosacl) {
        if (cosacl != null) {
            addHeader(COSRequestHeaderKey.X_COS_ACL, cosacl.getAcl());
        }
    }

    public void setXCOSGrantRead(ACLAccount aCLAccount) {
        if (aCLAccount != null) {
            addHeader(COSRequestHeaderKey.X_COS_GRANT_READ, aCLAccount.getAccount());
        }
    }

    public void setXCOSGrantWrite(ACLAccount aCLAccount) {
        if (aCLAccount != null) {
            addHeader(COSRequestHeaderKey.X_COS_GRANT_WRITE, aCLAccount.getAccount());
        }
    }

    public void setXCOSMeta(String str, String str2) {
        if (str != null && str2 != null) {
            addHeader(str, str2);
        }
    }

    public void setXCOSReadWrite(ACLAccount aCLAccount) {
        if (aCLAccount != null) {
            addHeader(COSRequestHeaderKey.X_COS_GRANT_FULL_CONTROL, aCLAccount.getAccount());
        }
    }

    public void setXCOSACL(String str) {
        if (str != null) {
            addHeader(COSRequestHeaderKey.X_COS_ACL, str);
        }
    }

    public PutObjectRequest(String str, String str2, String str3) {
        this(str, str2);
        this.srcPath = str3;
    }

    public PutObjectRequest(String str, String str2, Uri uri) {
        this(str, str2);
        this.uri = uri;
    }

    public PutObjectRequest(String str, String str2, byte[] bArr) {
        this(str, str2);
        this.data = bArr;
    }

    public PutObjectRequest(String str, String str2, StringBuilder sb) {
        this(str, str2);
        this.strData = sb.toString();
    }

    public PutObjectRequest(String str, String str2, InputStream inputStream) {
        this(str, str2);
        this.inputStream = inputStream;
    }

    public PutObjectRequest(String str, String str2, URL url) {
        this(str, str2);
        this.url = url;
        setNeedMD5(false);
    }
}
