package com.amazonaws.services.p092s3.internal.crypto;

import java.security.Provider;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;

@Deprecated
/* renamed from: com.amazonaws.services.s3.internal.crypto.CipherFactory */
/* loaded from: classes2.dex */
public class CipherFactory {

    /* renamed from: a */
    private final SecretKey f8465a;

    /* renamed from: b */
    private final int f8466b;

    /* renamed from: c */
    private byte[] f8467c;

    /* renamed from: d */
    private final Provider f8468d;

    public CipherFactory(SecretKey secretKey, int i, byte[] bArr, Provider provider) {
        this.f8465a = secretKey;
        this.f8466b = i;
        this.f8467c = bArr;
        this.f8468d = provider;
    }

    /* renamed from: a */
    public Cipher m63223a() {
        Cipher a = EncryptionUtils.m63109a(this.f8465a, this.f8466b, this.f8468d, this.f8467c);
        if (this.f8467c == null) {
            this.f8467c = a.getIV();
        }
        return a;
    }

    /* renamed from: b */
    public Provider m63222b() {
        return this.f8468d;
    }

    /* renamed from: c */
    public int m63221c() {
        return this.f8466b;
    }

    /* renamed from: d */
    public byte[] m63220d() {
        byte[] bArr = this.f8467c;
        if (bArr == null) {
            return null;
        }
        return (byte[]) bArr.clone();
    }
}
