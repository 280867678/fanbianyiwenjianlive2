package com.amap.api.p213a.p214a;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.spec.InvalidKeySpecException;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;

/* renamed from: com.amap.api.a.a.gq */
/* loaded from: classes.dex */
public abstract class EncryptProcessor {

    /* renamed from: a */
    EncryptProcessor f9978a;

    /* renamed from: a */
    protected abstract byte[] mo14853a(byte[] bArr) throws CertificateException, NoSuchAlgorithmException, IOException, BadPaddingException, IllegalBlockSizeException, NoSuchPaddingException, InvalidKeyException, InvalidKeySpecException;

    /* JADX INFO: Access modifiers changed from: package-private */
    public EncryptProcessor() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public EncryptProcessor(EncryptProcessor gqVar) {
        this.f9978a = gqVar;
    }

    /* renamed from: b */
    public byte[] m14855b(byte[] bArr) throws CertificateException, NoSuchAlgorithmException, IOException, BadPaddingException, IllegalBlockSizeException, NoSuchPaddingException, InvalidKeyException, InvalidKeySpecException {
        return mo14853a(m14854c(bArr));
    }

    /* renamed from: c */
    private byte[] m14854c(byte[] bArr) throws CertificateException, NoSuchAlgorithmException, IOException, BadPaddingException, IllegalBlockSizeException, NoSuchPaddingException, InvalidKeyException, InvalidKeySpecException {
        EncryptProcessor gqVar = this.f9978a;
        return gqVar != null ? gqVar.m14855b(bArr) : bArr;
    }
}
