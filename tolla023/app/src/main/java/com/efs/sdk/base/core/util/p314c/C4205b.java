package com.efs.sdk.base.core.util.p314c;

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
public final class C4205b {
    /* renamed from: a */
    public static String m13429a(String str) {
        if (str == null || str.length() <= 0) {
            return "";
        }
        try {
            return String.format(Locale.CHINA, "%032x", new BigInteger(1, MessageDigest.getInstance("MD5").digest(str.getBytes())));
        } catch (NoSuchAlgorithmException e) {
            Log.m13485e("efs.base", "md5 error", e);
            return "";
        }
    }

    /* renamed from: a */
    public static String m13428a(byte[] bArr) {
        return new String(Base64.encode(bArr, 11));
    }

    /* renamed from: b */
    public static String m13427b(String str) {
        try {
            return URLEncoder.encode(str, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            Log.m13485e("efs.base", "urlEncode error", e);
            return "";
        }
    }

    /* renamed from: b */
    public static String m13426b(byte[] bArr) {
        try {
            return new String(Base64.decode(bArr, 11));
        } catch (Throwable th) {
            Log.m13485e("efs.base", "decode error", th);
            return "";
        }
    }
}
