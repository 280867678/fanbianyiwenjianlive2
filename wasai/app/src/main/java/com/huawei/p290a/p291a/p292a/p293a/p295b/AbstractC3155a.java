package com.huawei.p290a.p291a.p292a.p293a.p295b;

import android.os.Build;
import com.huawei.p290a.p291a.p292a.p293a.p296c.C3161f;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

/* renamed from: com.huawei.a.a.a.a.b.a */
/* loaded from: classes.dex */
public abstract class AbstractC3155a {

    /* renamed from: a */
    private static final String f15201a = "a";

    /* renamed from: a */
    public static byte[] m9558a(char[] cArr, byte[] bArr, int i, int i2) {
        return m9557a(cArr, bArr, i, i2, false);
    }

    /* renamed from: b */
    public static byte[] m9556b(char[] cArr, byte[] bArr, int i, int i2) {
        byte[] bArr2 = new byte[0];
        if (Build.VERSION.SDK_INT >= 26) {
            return m9557a(cArr, bArr, i, i2, true);
        }
        C3161f.m9537b(f15201a, "system version not high than 26");
        return bArr2;
    }

    /* renamed from: a */
    private static byte[] m9557a(char[] cArr, byte[] bArr, int i, int i2, boolean z) {
        SecretKeyFactory secretKeyFactory;
        try {
            PBEKeySpec pBEKeySpec = new PBEKeySpec(cArr, bArr, i, i2);
            if (z) {
                secretKeyFactory = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");
            } else {
                secretKeyFactory = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA1");
            }
            return secretKeyFactory.generateSecret(pBEKeySpec).getEncoded();
        } catch (NoSuchAlgorithmException | InvalidKeySpecException e) {
            String str = f15201a;
            C3161f.m9537b(str, "pbkdf exception : " + e.getMessage());
            return new byte[0];
        }
    }
}
