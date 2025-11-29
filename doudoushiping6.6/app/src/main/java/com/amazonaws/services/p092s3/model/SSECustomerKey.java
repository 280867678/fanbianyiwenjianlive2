package com.amazonaws.services.p092s3.model;

import com.amazonaws.util.Base64;
import javax.crypto.SecretKey;

/* renamed from: com.amazonaws.services.s3.model.SSECustomerKey */
/* loaded from: classes2.dex */
public class SSECustomerKey {

    /* renamed from: a */
    private final String f8816a;

    /* renamed from: b */
    private String f8817b;

    /* renamed from: c */
    private String f8818c;

    public SSECustomerKey(String str) {
        if (str == null || str.length() == 0) {
            throw new IllegalArgumentException("Encryption key must be specified");
        }
        this.f8818c = SSEAlgorithm.AES256.getAlgorithm();
        this.f8816a = str;
    }

    public SSECustomerKey(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            throw new IllegalArgumentException("Encryption key must be specified");
        }
        this.f8818c = SSEAlgorithm.AES256.getAlgorithm();
        this.f8816a = Base64.encodeAsString(bArr);
    }

    public SSECustomerKey(SecretKey secretKey) {
        if (secretKey != null) {
            this.f8818c = SSEAlgorithm.AES256.getAlgorithm();
            this.f8816a = Base64.encodeAsString(secretKey.getEncoded());
            return;
        }
        throw new IllegalArgumentException("Encryption key must be specified");
    }

    private SSECustomerKey() {
        this.f8816a = null;
    }

    /* renamed from: a */
    public String m62495a() {
        return this.f8816a;
    }

    /* renamed from: b */
    public String m62493b() {
        return this.f8818c;
    }

    /* renamed from: a */
    public void m62494a(String str) {
        this.f8818c = str;
    }

    /* renamed from: b */
    public SSECustomerKey m62492b(String str) {
        m62494a(str);
        return this;
    }

    /* renamed from: c */
    public String m62491c() {
        return this.f8817b;
    }

    /* renamed from: c */
    public void m62490c(String str) {
        this.f8817b = str;
    }

    /* renamed from: d */
    public SSECustomerKey m62489d(String str) {
        m62490c(str);
        return this;
    }

    /* renamed from: e */
    public static SSECustomerKey m62488e(String str) {
        if (str != null) {
            return new SSECustomerKey().m62492b(str);
        }
        throw new IllegalArgumentException();
    }
}
