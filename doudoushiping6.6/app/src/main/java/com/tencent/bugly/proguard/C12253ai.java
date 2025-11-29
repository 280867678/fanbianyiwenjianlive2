package com.tencent.bugly.proguard;

import java.security.NoSuchAlgorithmException;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

/* renamed from: com.tencent.bugly.proguard.ai */
/* loaded from: classes5.dex */
public final class C12253ai implements AbstractC12254aj {

    /* renamed from: a */
    private String f41713a = null;

    @Override // com.tencent.bugly.proguard.AbstractC12254aj
    /* renamed from: a */
    public final byte[] mo30752a(byte[] bArr) throws Exception {
        if (this.f41713a == null || bArr == null) {
            return null;
        }
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        cipher.init(2, SecretKeyFactory.getInstance("DES").generateSecret(new DESKeySpec(this.f41713a.getBytes("UTF-8"))), new IvParameterSpec(this.f41713a.getBytes("UTF-8")));
        return cipher.doFinal(bArr);
    }

    @Override // com.tencent.bugly.proguard.AbstractC12254aj
    /* renamed from: b */
    public final byte[] mo30751b(byte[] bArr) throws Exception, NoSuchAlgorithmException {
        if (this.f41713a == null || bArr == null) {
            return null;
        }
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        cipher.init(1, SecretKeyFactory.getInstance("DES").generateSecret(new DESKeySpec(this.f41713a.getBytes("UTF-8"))), new IvParameterSpec(this.f41713a.getBytes("UTF-8")));
        return cipher.doFinal(bArr);
    }

    @Override // com.tencent.bugly.proguard.AbstractC12254aj
    /* renamed from: a */
    public final void mo30753a(String str) {
        if (str != null) {
            this.f41713a = str;
        }
    }
}
