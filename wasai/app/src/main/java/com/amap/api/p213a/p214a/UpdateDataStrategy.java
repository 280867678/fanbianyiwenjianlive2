package com.amap.api.p213a.p214a;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.spec.InvalidKeySpecException;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;

/* renamed from: com.amap.api.a.a.ju */
/* loaded from: classes.dex */
public abstract class UpdateDataStrategy {

    /* renamed from: c */
    UpdateDataStrategy f10377c;

    /* renamed from: d */
    byte[] f10378d = null;

    /* renamed from: a */
    protected abstract byte[] mo14329a(byte[] bArr) throws CertificateException, NoSuchAlgorithmException, IOException, BadPaddingException, IllegalBlockSizeException, NoSuchPaddingException, InvalidKeyException, InvalidKeySpecException;

    /* renamed from: b */
    public void mo14331b(byte[] bArr) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public UpdateDataStrategy() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public UpdateDataStrategy(UpdateDataStrategy juVar) {
        this.f10377c = juVar;
    }

    /* renamed from: a */
    public byte[] m14332a() throws CertificateException, NoSuchAlgorithmException, IOException, BadPaddingException, IllegalBlockSizeException, NoSuchPaddingException, InvalidKeyException, InvalidKeySpecException {
        byte[] a = mo14329a(this.f10378d);
        UpdateDataStrategy juVar = this.f10377c;
        if (juVar == null) {
            return a;
        }
        juVar.m14330c(a);
        return this.f10377c.m14332a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void m14330c(byte[] bArr) {
        this.f10378d = bArr;
    }
}
