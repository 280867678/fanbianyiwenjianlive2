package com.danikula.videocache;

import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import com.danikula.videocache.p150c.C4428d;
import java.io.Closeable;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import org.slf4j.AbstractC21529c;
import org.slf4j.C21530d;

/* renamed from: com.danikula.videocache.q */
/* loaded from: classes2.dex */
public class C4479q {

    /* renamed from: a */
    static final int f13084a = 8192;

    /* renamed from: b */
    static final int f13085b = 16;

    /* renamed from: c */
    private static final AbstractC21529c f13086c = C21530d.m1120a("ProxyCacheUtils");

    /* renamed from: a */
    public static String m55595a(String str) {
        MimeTypeMap singleton = MimeTypeMap.getSingleton();
        String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(str);
        if (TextUtils.isEmpty(fileExtensionFromUrl)) {
            return null;
        }
        return singleton.getMimeTypeFromExtension(fileExtensionFromUrl);
    }

    /* renamed from: a */
    public static void m55592a(byte[] bArr, long j, int i) {
        C4475o.m55616a(bArr, "Buffer must be not null!");
        boolean z = true;
        C4475o.m55614a(j >= 0, "Data offset must be positive!");
        if (i < 0 || i > bArr.length) {
            z = false;
        }
        C4475o.m55614a(z, "Length must be in range [0..buffer.length]");
    }

    /* renamed from: a */
    public static String m55593a(byte[] bArr, int i) {
        int min = Math.min(16, Math.max(i, 0));
        String arrays = Arrays.toString(Arrays.copyOfRange(bArr, 0, min));
        if (min >= i) {
            return arrays;
        }
        return arrays.substring(0, arrays.length() - 1) + ", ...]";
    }

    /* renamed from: b */
    public static String m55591b(String str) {
        try {
            return C4428d.m55820h(str);
        } catch (Exception e) {
            throw new RuntimeException("Error encoding url", e);
        }
    }

    /* renamed from: c */
    public static String m55590c(String str) {
        try {
            return C4428d.m55819i(str);
        } catch (Exception e) {
            throw new RuntimeException("Error decoding url", e);
        }
    }

    /* renamed from: a */
    public static void m55596a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e) {
                f13086c.error("Error closing resource", (Throwable) e);
            }
        }
    }

    /* renamed from: d */
    public static String m55589d(String str) {
        try {
            return m55594a(MessageDigest.getInstance("MD5").digest(str.getBytes()));
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException(e);
        }
    }

    /* renamed from: a */
    private static String m55594a(byte[] bArr) {
        StringBuffer stringBuffer = new StringBuffer();
        int length = bArr.length;
        for (int i = 0; i < length; i++) {
            stringBuffer.append(String.format("%02x", Byte.valueOf(bArr[i])));
        }
        return stringBuffer.toString();
    }
}
