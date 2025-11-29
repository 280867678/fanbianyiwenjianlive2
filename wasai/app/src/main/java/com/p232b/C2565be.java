package com.p232b;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.spec.InvalidKeySpecException;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;

/* compiled from: EncryptRsaDataStrategy.java */
/* renamed from: com.b.be */
/* loaded from: classes.dex */
public final class C2565be extends AbstractC2570bj {

    /* renamed from: a */
    private AbstractC2558b f12554a = new C2657e();

    public C2565be() {
    }

    public C2565be(AbstractC2570bj bjVar) {
        super(bjVar);
    }

    @Override // com.p232b.AbstractC2570bj
    /* renamed from: a */
    protected final byte[] mo12406a(byte[] bArr) throws CertificateException, NoSuchAlgorithmException, IOException, BadPaddingException, IllegalBlockSizeException, NoSuchPaddingException, InvalidKeyException, InvalidKeySpecException {
        return this.f12554a.m12425a(bArr);
    }
}
