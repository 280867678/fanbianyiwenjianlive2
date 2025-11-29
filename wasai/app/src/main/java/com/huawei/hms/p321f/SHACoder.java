package com.huawei.hms.p321f;

import android.text.TextUtils;
import com.huawei.hms.p331i.HEX;
import com.huawei.hms.support.p344d.HMSLog;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* renamed from: com.huawei.hms.f.q */
/* loaded from: classes.dex */
public final class SHACoder {
    /* renamed from: a */
    public static String m8965a(String str, String str2) {
        try {
            byte[] bytes = str.getBytes("UTF-8");
            if (TextUtils.isEmpty(str2)) {
                str2 = "SHA-256";
            }
            MessageDigest instance = MessageDigest.getInstance(str2);
            instance.update(bytes);
            return HEX.m8290b(instance.digest(), false);
        } catch (UnsupportedEncodingException unused) {
            HMSLog.m7975d("SHACoder", "trans failed .");
            return null;
        } catch (NoSuchAlgorithmException unused2) {
            HMSLog.m7975d("SHACoder", "encrypt failed .");
            return null;
        }
    }
}
