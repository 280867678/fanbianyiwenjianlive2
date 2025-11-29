package com.tencent.bugly.proguard;

import com.amazonaws.services.p092s3.internal.crypto.JceEncryptionConstants;
import com.tomatolive.library.utils.ConstantUtils;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: com.tencent.bugly.proguard.ah */
/* loaded from: classes5.dex */
public final class C12252ah implements AbstractC12254aj {

    /* renamed from: a */
    private String f41712a = null;

    @Override // com.tencent.bugly.proguard.AbstractC12254aj
    /* renamed from: a */
    public final byte[] mo30752a(byte[] bArr) throws Exception {
        if (this.f41712a == null || bArr == null) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (byte b : bArr) {
            stringBuffer.append(((int) b) + ConstantUtils.PLACEHOLDER_STR_ONE);
        }
        SecretKeySpec secretKeySpec = new SecretKeySpec(this.f41712a.getBytes(), JceEncryptionConstants.f8529a);
        Cipher cipher = Cipher.getInstance(JceEncryptionConstants.f8530b);
        cipher.init(2, secretKeySpec, new IvParameterSpec(this.f41712a.getBytes()));
        byte[] doFinal = cipher.doFinal(bArr);
        StringBuffer stringBuffer2 = new StringBuffer();
        for (byte b2 : doFinal) {
            stringBuffer2.append(((int) b2) + ConstantUtils.PLACEHOLDER_STR_ONE);
        }
        return doFinal;
    }

    @Override // com.tencent.bugly.proguard.AbstractC12254aj
    /* renamed from: b */
    public final byte[] mo30751b(byte[] bArr) throws Exception, NoSuchAlgorithmException {
        if (this.f41712a == null || bArr == null) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (byte b : bArr) {
            stringBuffer.append(((int) b) + ConstantUtils.PLACEHOLDER_STR_ONE);
        }
        SecretKeySpec secretKeySpec = new SecretKeySpec(this.f41712a.getBytes(), JceEncryptionConstants.f8529a);
        Cipher cipher = Cipher.getInstance(JceEncryptionConstants.f8530b);
        cipher.init(1, secretKeySpec, new IvParameterSpec(this.f41712a.getBytes()));
        byte[] doFinal = cipher.doFinal(bArr);
        StringBuffer stringBuffer2 = new StringBuffer();
        for (byte b2 : doFinal) {
            stringBuffer2.append(((int) b2) + ConstantUtils.PLACEHOLDER_STR_ONE);
        }
        return doFinal;
    }

    @Override // com.tencent.bugly.proguard.AbstractC12254aj
    /* renamed from: a */
    public final void mo30753a(String str) {
        if (str != null) {
            for (int length = str.length(); length < 16; length++) {
                str = str + "0";
            }
            this.f41712a = str.substring(0, 16);
        }
    }
}
