package com.amap.api.p213a.p214a;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.spec.InvalidKeySpecException;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;

/* renamed from: com.amap.api.a.a.jp */
/* loaded from: classes.dex */
public class EncryptRsaDataStrategy extends UpdateDataStrategy {

    /* renamed from: a */
    private EncryptProcessor f10367a = new RSAAESEncryptProcessor();

    public EncryptRsaDataStrategy() {
    }

    public EncryptRsaDataStrategy(UpdateDataStrategy juVar) {
        super(juVar);
    }

    @Override // com.amap.api.p213a.p214a.UpdateDataStrategy
    /* renamed from: a */
    protected byte[] mo14329a(byte[] bArr) throws CertificateException, NoSuchAlgorithmException, IOException, BadPaddingException, IllegalBlockSizeException, NoSuchPaddingException, InvalidKeyException, InvalidKeySpecException {
        return this.f10367a.m14855b(bArr);
    }
}
