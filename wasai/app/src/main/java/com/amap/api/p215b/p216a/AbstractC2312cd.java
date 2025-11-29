package com.amap.api.p215b.p216a;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.spec.InvalidKeySpecException;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;

/* compiled from: UpdateDataStrategy.java */
/* renamed from: com.amap.api.b.a.cd */
/* loaded from: classes.dex */
public abstract class AbstractC2312cd {

    /* renamed from: c */
    AbstractC2312cd f11213c;

    /* renamed from: d */
    byte[] f11214d = null;

    /* renamed from: a */
    protected abstract byte[] mo13339a(byte[] bArr) throws CertificateException, NoSuchAlgorithmException, IOException, BadPaddingException, IllegalBlockSizeException, NoSuchPaddingException, InvalidKeyException, InvalidKeySpecException;

    /* renamed from: b */
    public void mo13341b(byte[] bArr) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public AbstractC2312cd() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public AbstractC2312cd(AbstractC2312cd cdVar) {
        this.f11213c = cdVar;
    }

    /* renamed from: a */
    public byte[] m13342a() throws CertificateException, NoSuchAlgorithmException, IOException, BadPaddingException, IllegalBlockSizeException, NoSuchPaddingException, InvalidKeyException, InvalidKeySpecException {
        byte[] a = mo13339a(this.f11214d);
        AbstractC2312cd cdVar = this.f11213c;
        if (cdVar == null) {
            return a;
        }
        cdVar.m13340c(a);
        return this.f11213c.m13342a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void m13340c(byte[] bArr) {
        this.f11214d = bArr;
    }
}
