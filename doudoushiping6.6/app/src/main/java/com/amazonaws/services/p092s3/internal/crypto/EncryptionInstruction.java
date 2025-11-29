package com.amazonaws.services.p092s3.internal.crypto;

import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;

@Deprecated
/* renamed from: com.amazonaws.services.s3.internal.crypto.EncryptionInstruction */
/* loaded from: classes2.dex */
public class EncryptionInstruction {

    /* renamed from: a */
    private final Map<String, String> f8513a;

    /* renamed from: b */
    private final byte[] f8514b;

    /* renamed from: c */
    private final Cipher f8515c;

    /* renamed from: d */
    private final CipherFactory f8516d;

    public EncryptionInstruction(Map<String, String> map, byte[] bArr, SecretKey secretKey, Cipher cipher) {
        this.f8513a = map;
        this.f8514b = bArr;
        this.f8515c = cipher;
        this.f8516d = null;
    }

    public EncryptionInstruction(Map<String, String> map, byte[] bArr, SecretKey secretKey, CipherFactory cipherFactory) {
        this.f8513a = map;
        this.f8514b = bArr;
        this.f8516d = cipherFactory;
        this.f8515c = cipherFactory.m63223a();
    }

    /* renamed from: a */
    public CipherFactory m63140a() {
        return this.f8516d;
    }

    /* renamed from: b */
    public Map<String, String> m63139b() {
        return this.f8513a;
    }

    /* renamed from: c */
    public byte[] m63138c() {
        return this.f8514b;
    }

    /* renamed from: d */
    public Cipher m63137d() {
        return this.f8515c;
    }
}
