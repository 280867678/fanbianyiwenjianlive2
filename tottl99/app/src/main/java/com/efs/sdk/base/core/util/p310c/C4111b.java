package com.efs.sdk.base.core.util.p310c;

import android.util.Base64;
import com.efs.sdk.base.core.util.Log;
import java.io.UnsupportedEncodingException;
import java.math.BigInteger;
import java.net.URLEncoder;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Locale;

/* renamed from: com.efs.sdk.base.core.util.c.b */
/* loaded from: classes.dex */
public final class C4111b {
    /* renamed from: a */
    public static String m17918a(String str) {
        if (str == null || str.length() <= 0) {
            return "";
        }
        try {
            return String.format(Locale.CHINA, "%032x", new BigInteger(1, MessageDigest.getInstance("MD5").digest(str.getBytes())));
        } catch (NoSuchAlgorithmException e) {
            Log.m17861e("efs.base", "md5 error", e);
            return "";
        }
    }

    /* renamed from: a */
    public static String m17919a(byte[] bArr) {
        return new String(Base64.encode(bArr, 11));
    }

    /* renamed from: b */
    public static String m17920b(String str) {
        try {
            return URLEncoder.encode(str, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            Log.m17861e("efs.base", "urlEncode error", e);
            return "";
        }
    }

    /* renamed from: b */
    public static String m17921b(byte[] bArr) {
        try {
            return new String(Base64.decode(bArr, 11));
        } catch (Throwable th) {
            Log.m17861e("efs.base", "decode error", th);
            return "";
        }
    }
}
