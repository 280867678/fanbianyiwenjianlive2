package com.p232b;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.spec.InvalidKeySpecException;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;

/* compiled from: EncryptProcessor.java */
/* renamed from: com.b.b */
/* loaded from: classes.dex */
public abstract class AbstractC2558b {

    /* renamed from: a */
    AbstractC2558b f12545a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AbstractC2558b() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public AbstractC2558b(AbstractC2558b bVar) {
        this.f12545a = bVar;
    }

    /* renamed from: a */
    public final byte[] m12425a(byte[] bArr) throws CertificateException, NoSuchAlgorithmException, IOException, BadPaddingException, IllegalBlockSizeException, NoSuchPaddingException, InvalidKeyException, InvalidKeySpecException {
        AbstractC2558b bVar = this.f12545a;
        if (bVar != null) {
            bArr = bVar.m12425a(bArr);
        }
        return mo11700b(bArr);
    }

    /* renamed from: b */
    protected abstract byte[] mo11700b(byte[] bArr) throws CertificateException, NoSuchAlgorithmException, IOException, BadPaddingException, IllegalBlockSizeException, NoSuchPaddingException, InvalidKeyException, InvalidKeySpecException;
}
