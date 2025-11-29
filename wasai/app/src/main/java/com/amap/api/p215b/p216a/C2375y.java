package com.amap.api.p215b.p216a;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.spec.InvalidKeySpecException;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;

/* compiled from: RSAAESEncryptProcessor.java */
/* renamed from: com.amap.api.b.a.y */
/* loaded from: classes.dex */
public class C2375y extends AbstractC2372v {
    public C2375y() {
    }

    public C2375y(AbstractC2372v vVar) {
        super(vVar);
    }

    @Override // com.amap.api.p215b.p216a.AbstractC2372v
    /* renamed from: a */
    protected byte[] mo13062a(byte[] bArr) throws CertificateException, NoSuchAlgorithmException, IOException, BadPaddingException, IllegalBlockSizeException, NoSuchPaddingException, InvalidKeyException, InvalidKeySpecException {
        return C2359n.m13159a(bArr);
    }
}
