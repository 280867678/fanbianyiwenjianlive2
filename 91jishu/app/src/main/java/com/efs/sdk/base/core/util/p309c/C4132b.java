package com.efs.sdk.base.core.util.p309c;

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
public final class C4132b {
    /* renamed from: a */
    public static String m12518a(String str) {
        if (str == null || str.length() <= 0) {
            return "";
        }
        try {
            return String.format(Locale.CHINA, "%032x", new BigInteger(1, MessageDigest.getInstance("MD5").digest(str.getBytes())));
        } catch (NoSuchAlgorithmException e) {
            Log.m12574e("efs.base", "md5 error", e);
            return "";
        }
    }

    /* renamed from: a */
    public static String m12517a(byte[] bArr) {
        return new String(Base64.encode(bArr, 11));
    }

    /* renamed from: b */
    public static String m12516b(String str) {
        try {
            return URLEncoder.encode(str, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            Log.m12574e("efs.base", "urlEncode error", e);
            return "";
        }
    }

    /* renamed from: b */
    public static String m12515b(byte[] bArr) {
        try {
            return new String(Base64.decode(bArr, 11));
        } catch (Throwable th) {
            Log.m12574e("efs.base", "decode error", th);
            return "";
        }
    }
}
