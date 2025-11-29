package com.amap.api.p213a.p214a;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.spec.InvalidKeySpecException;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;

/* renamed from: com.amap.api.a.a.gt */
/* loaded from: classes.dex */
public class RSAAESEncryptProcessor extends EncryptProcessor {
    public RSAAESEncryptProcessor() {
    }

    public RSAAESEncryptProcessor(EncryptProcessor gqVar) {
        super(gqVar);
    }

    @Override // com.amap.api.p213a.p214a.EncryptProcessor
    /* renamed from: a */
    protected byte[] mo14853a(byte[] bArr) throws CertificateException, NoSuchAlgorithmException, IOException, BadPaddingException, IllegalBlockSizeException, NoSuchPaddingException, InvalidKeyException, InvalidKeySpecException {
        return Encrypt.m14975a(bArr);
    }
}
