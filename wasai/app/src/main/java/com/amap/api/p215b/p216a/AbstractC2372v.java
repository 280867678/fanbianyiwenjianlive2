package com.amap.api.p215b.p216a;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.spec.InvalidKeySpecException;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;

/* compiled from: EncryptProcessor.java */
/* renamed from: com.amap.api.b.a.v */
/* loaded from: classes.dex */
public abstract class AbstractC2372v {

    /* renamed from: a */
    AbstractC2372v f11440a;

    /* renamed from: a */
    protected abstract byte[] mo13062a(byte[] bArr) throws CertificateException, NoSuchAlgorithmException, IOException, BadPaddingException, IllegalBlockSizeException, NoSuchPaddingException, InvalidKeyException, InvalidKeySpecException;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AbstractC2372v() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public AbstractC2372v(AbstractC2372v vVar) {
        this.f11440a = vVar;
    }

    /* renamed from: b */
    public byte[] m13064b(byte[] bArr) throws CertificateException, NoSuchAlgorithmException, IOException, BadPaddingException, IllegalBlockSizeException, NoSuchPaddingException, InvalidKeyException, InvalidKeySpecException {
        return mo13062a(m13063c(bArr));
    }

    /* renamed from: c */
    private byte[] m13063c(byte[] bArr) throws CertificateException, NoSuchAlgorithmException, IOException, BadPaddingException, IllegalBlockSizeException, NoSuchPaddingException, InvalidKeyException, InvalidKeySpecException {
        AbstractC2372v vVar = this.f11440a;
        return vVar != null ? vVar.m13064b(bArr) : bArr;
    }
}
