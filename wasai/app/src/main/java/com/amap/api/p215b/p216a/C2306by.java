package com.amap.api.p215b.p216a;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.spec.InvalidKeySpecException;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;

/* compiled from: EncryptRsaDataStrategy.java */
/* renamed from: com.amap.api.b.a.by */
/* loaded from: classes.dex */
public class C2306by extends AbstractC2312cd {

    /* renamed from: a */
    private AbstractC2372v f11202a = new C2375y();

    public C2306by() {
    }

    public C2306by(AbstractC2312cd cdVar) {
        super(cdVar);
    }

    @Override // com.amap.api.p215b.p216a.AbstractC2312cd
    /* renamed from: a */
    protected byte[] mo13339a(byte[] bArr) throws CertificateException, NoSuchAlgorithmException, IOException, BadPaddingException, IllegalBlockSizeException, NoSuchPaddingException, InvalidKeyException, InvalidKeySpecException {
        return this.f11202a.m13064b(bArr);
    }
}
