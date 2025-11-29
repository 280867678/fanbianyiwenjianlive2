package com.tencent.cos.xml.model.object;

import android.util.Base64;
import com.slzhibo.library.utils.litepal.crud.LitePalSupport;
import com.tencent.cos.xml.CosXmlServiceConfig;
import com.tencent.cos.xml.common.ClientErrorCode;
import com.tencent.cos.xml.exception.CosXmlClientException;
import com.tencent.cos.xml.model.CosXmlRequest;
import com.tencent.cos.xml.utils.DigestUtils;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.List;

/* loaded from: classes2.dex */
public abstract class ObjectRequest extends CosXmlRequest {
    public String cosPath;

    public ObjectRequest(String str, String str2) {
        this.bucket = str;
        this.cosPath = str2;
    }

    @Override // com.tencent.cos.xml.model.CosXmlRequest
    public void checkParameters() throws CosXmlClientException {
        if (this.requestURL == null) {
            String str = this.bucket;
            if (str == null || str.length() < 1) {
                throw new CosXmlClientException(ClientErrorCode.INVALID_ARGUMENT.getCode(), "bucket must not be null ");
            }
            String str2 = this.cosPath;
            if (str2 == null || str2.length() < 1) {
                throw new CosXmlClientException(ClientErrorCode.INVALID_ARGUMENT.getCode(), "cosPath must not be null ");
            }
        }
    }

    public String getContentType() {
        List<String> list = this.requestHeaders.get("Content-Type");
        if (list == null || list.isEmpty()) {
            list = this.requestHeaders.get("content-type");
        }
        if (list == null || list.isEmpty()) {
            list = this.requestHeaders.get("Content-type");
        }
        if (list == null || list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    public String getCosPath() {
        return this.cosPath;
    }

    @Override // com.tencent.cos.xml.model.CosXmlRequest
    public String getPath(CosXmlServiceConfig cosXmlServiceConfig) {
        return cosXmlServiceConfig.getUrlPath(this.bucket, this.cosPath);
    }

    public void setCOSServerSideEncryption() {
        addHeader("x-cos-server-side-encryption", "AES256");
    }

    public void setCOSServerSideEncryptionWithCustomerKey(String str) throws CosXmlClientException {
        if (str != null) {
            addHeader("x-cos-server-side-encryption-customer-algorithm", "AES256");
            addHeader("x-cos-server-side-encryption-customer-key", DigestUtils.getBase64(str));
            try {
                addHeader("x-cos-server-side-encryption-customer-key-MD5", Base64.encodeToString(MessageDigest.getInstance(LitePalSupport.MD5).digest(str.getBytes(Charset.forName("UTF-8"))), 2));
            } catch (NoSuchAlgorithmException e2) {
                throw new CosXmlClientException(ClientErrorCode.INTERNAL_ERROR.getCode(), e2);
            }
        }
    }

    public void setCOSServerSideEncryptionWithKMS(String str, String str2) throws CosXmlClientException {
        addHeader("x-cos-server-side-encryption", "cos/kms");
        if (str != null) {
            addHeader("x-cos-server-side-encryption-cos-kms-key-id", str);
        }
        if (str2 != null) {
            addHeader("x-cos-server-side-encryption-context", DigestUtils.getBase64(str2));
        }
    }

    public void setCosPath(String str) {
        this.cosPath = str;
    }
}
