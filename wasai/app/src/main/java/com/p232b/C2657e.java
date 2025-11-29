package com.p232b;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.spec.InvalidKeySpecException;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;

/* compiled from: RSAAESEncryptProcessor.java */
/* renamed from: com.b.e */
/* loaded from: classes.dex */
public final class C2657e extends AbstractC2558b {
    public C2657e() {
    }

    public C2657e(AbstractC2558b bVar) {
        super(bVar);
    }

    @Override // com.p232b.AbstractC2558b
    /* renamed from: b */
    protected final byte[] mo11700b(byte[] bArr) throws CertificateException, NoSuchAlgorithmException, IOException, BadPaddingException, IllegalBlockSizeException, NoSuchPaddingException, InvalidKeyException, InvalidKeySpecException {
        return C2643di.m11793a(bArr);
    }
}
