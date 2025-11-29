package com.amazonaws.services.p092s3.internal.crypto;

import javax.crypto.SecretKey;

@Deprecated
/* renamed from: com.amazonaws.services.s3.internal.crypto.EncryptedUploadContext */
/* loaded from: classes2.dex */
public class EncryptedUploadContext extends MultipartUploadContext {

    /* renamed from: a */
    private final SecretKey f8510a;

    /* renamed from: b */
    private byte[] f8511b;

    /* renamed from: c */
    private byte[] f8512c;

    public EncryptedUploadContext(String str, String str2, SecretKey secretKey) {
        super(str, str2);
        this.f8510a = secretKey;
    }

    /* renamed from: a */
    public SecretKey m63145a() {
        return this.f8510a;
    }

    /* renamed from: a */
    public void m63144a(byte[] bArr) {
        this.f8512c = bArr;
    }

    /* renamed from: b */
    public byte[] m63143b() {
        return this.f8512c;
    }

    /* renamed from: b */
    public void m63142b(byte[] bArr) {
        this.f8511b = bArr;
    }

    /* renamed from: c */
    public byte[] m63141c() {
        return this.f8511b;
    }
}
