package com.p232b;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.spec.InvalidKeySpecException;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;

/* compiled from: UpdateDataStrategy.java */
/* renamed from: com.b.bj */
/* loaded from: classes.dex */
public abstract class AbstractC2570bj {

    /* renamed from: c */
    AbstractC2570bj f12564c;

    /* renamed from: d */
    byte[] f12565d = null;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AbstractC2570bj() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public AbstractC2570bj(AbstractC2570bj bjVar) {
        this.f12564c = bjVar;
    }

    /* renamed from: a */
    public final byte[] m12408a() throws CertificateException, NoSuchAlgorithmException, IOException, BadPaddingException, IllegalBlockSizeException, NoSuchPaddingException, InvalidKeyException, InvalidKeySpecException {
        AbstractC2570bj bjVar = this;
        while (true) {
            byte[] a = bjVar.mo12406a(bjVar.f12565d);
            bjVar = bjVar.f12564c;
            if (bjVar == null) {
                return a;
            }
            bjVar.f12565d = a;
        }
    }

    /* renamed from: a */
    protected abstract byte[] mo12406a(byte[] bArr) throws CertificateException, NoSuchAlgorithmException, IOException, BadPaddingException, IllegalBlockSizeException, NoSuchPaddingException, InvalidKeyException, InvalidKeySpecException;

    /* renamed from: b */
    public void mo12407b(byte[] bArr) {
    }
}
