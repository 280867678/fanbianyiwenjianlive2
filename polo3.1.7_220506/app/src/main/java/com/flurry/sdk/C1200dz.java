package com.flurry.sdk;

import android.os.Build;
import android.os.Looper;
import android.support.annotation.NonNull;
import android.text.TextUtils;
import android.util.Base64;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.HashMap;

/* renamed from: com.flurry.sdk.dz */
/* loaded from: classes.dex */
public final class C1200dz {
    /* renamed from: a */
    public static void m19513a() {
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            throw new IllegalStateException("Must be called from a background thread!");
        }
    }

    /* renamed from: b */
    public static String m19505b(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return Base64.encodeToString(str.getBytes("UTF-8"), 2);
        } catch (UnsupportedEncodingException e) {
            C1150cy.m19609a(5, "GeneralUtil", "Unsupported UTF-8: " + e.getMessage());
            return "";
        }
    }

    /* renamed from: c */
    public static byte[] m19504c(String str) {
        byte[] bArr = new byte[str.length() / 2];
        char[] charArray = str.toCharArray();
        for (int i = 0; i < charArray.length; i += 2) {
            StringBuilder sb = new StringBuilder(2);
            sb.append(charArray[i]);
            sb.append(charArray[i + 1]);
            bArr[i / 2] = (byte) Integer.parseInt(sb.toString(), 16);
        }
        return bArr;
    }

    /* renamed from: d */
    public static String m19503d(String str) {
        try {
            return URLDecoder.decode(str, "UTF-8");
        } catch (UnsupportedEncodingException unused) {
            C1150cy.m19609a(5, "GeneralUtil", "Cannot decode '" + str + "'");
            return "";
        }
    }

    /* renamed from: e */
    public static long m19502e(String str) {
        if (str == null) {
            return 0L;
        }
        long j = 1125899906842597L;
        int length = str.length();
        for (int i = 0; i < length; i++) {
            j = (j * 31) + str.charAt(i);
        }
        return j;
    }

    /* renamed from: f */
    public static String m19501f(String str) {
        String[] split;
        if (TextUtils.isEmpty(str) || !str.contains("status code")) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        for (String str2 : str.split("<!--|-->")) {
            if (!str2.contains("timestamp")) {
                String trim = str2.trim();
                if (trim.length() > 0) {
                    sb.append("<");
                    sb.append(trim);
                    sb.append(">");
                }
            }
        }
        return sb.toString();
    }

    /* renamed from: a */
    public static String m19508a(String str) {
        return str == null ? "" : str.length() <= 255 ? str : str.substring(0, 255);
    }

    /* renamed from: a */
    public static void m19510a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: a */
    public static String m19506a(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
        for (byte b : bArr) {
            sb.append(cArr[(byte) ((b & 240) >> 4)]);
            sb.append(cArr[(byte) (b & 15)]);
        }
        return sb.toString();
    }

    /* renamed from: a */
    public static boolean m19512a(int i) {
        return Build.VERSION.SDK_INT >= i;
    }

    /* renamed from: a */
    public static long m19509a(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[1024];
        long j = 0;
        while (true) {
            int read = inputStream.read(bArr);
            if (read < 0) {
                return j;
            }
            outputStream.write(bArr, 0, read);
            j += read;
        }
    }

    /* renamed from: a */
    public static boolean m19507a(@NonNull String str, @NonNull String str2) {
        if (str2.equals("12.11.0")) {
            return true;
        }
        C1150cy.m19594e("GeneralUtil", "Flurry version mismatch detected: " + str + ": " + str2 + ", flurryAnalytics: 12.11.0");
        C1150cy.m19594e("GeneralUtil", "Please use same version name for all flurry modules");
        return false;
    }

    /* renamed from: a */
    public static void m19511a(int i, String str, String str2, boolean z) {
        if (i >= 100) {
            String a = C1415n.m19299a().f3194k.m19813a();
            long b = C1241fe.m19450b("last_streaming_session_id", Long.MIN_VALUE);
            HashMap hashMap = new HashMap();
            hashMap.put("fl.response.code", String.valueOf(i));
            hashMap.put("fl.message", m19501f(str));
            hashMap.put("fl.current.session", Boolean.toString(z));
            hashMap.put("fl.current.session.id", a);
            if (i != 200) {
                C1050be.m19806a();
                C1050be.m19804a("Flurry.SDKReport.ServerRequest", hashMap);
            }
            hashMap.put("fl.report.identifier", str2);
            if (b != Long.MIN_VALUE) {
                hashMap.put("fl.last.session.id", String.valueOf(b));
            }
            C1050be.m19806a();
            C1050be.m19802b("Flurry.SDKReport.ServerRequest", hashMap);
        }
    }
}
