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

/* loaded from: classes.dex */
public final class dz {
    public static void a() {
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            throw new IllegalStateException("Must be called from a background thread!");
        }
    }

    public static String b(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return Base64.encodeToString(str.getBytes("UTF-8"), 2);
        } catch (UnsupportedEncodingException e2) {
            cy.a(5, "GeneralUtil", "Unsupported UTF-8: " + e2.getMessage());
            return "";
        }
    }

    public static byte[] c(String str) {
        byte[] bArr = new byte[str.length() / 2];
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2 += 2) {
            StringBuilder sb = new StringBuilder(2);
            sb.append(charArray[i2]);
            sb.append(charArray[i2 + 1]);
            bArr[i2 / 2] = (byte) Integer.parseInt(sb.toString(), 16);
        }
        return bArr;
    }

    public static String d(String str) {
        try {
            return URLDecoder.decode(str, "UTF-8");
        } catch (UnsupportedEncodingException unused) {
            cy.a(5, "GeneralUtil", "Cannot decode '" + str + "'");
            return "";
        }
    }

    public static long e(String str) {
        if (str == null) {
            return 0L;
        }
        long j = 1125899906842597L;
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            j = (j * 31) + str.charAt(i2);
        }
        return j;
    }

    public static String f(String str) {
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

    public static String a(String str) {
        return str == null ? "" : str.length() <= 255 ? str : str.substring(0, 255);
    }

    public static void a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable unused) {
            }
        }
    }

    public static String a(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
        for (byte b2 : bArr) {
            sb.append(cArr[(byte) ((b2 & 240) >> 4)]);
            sb.append(cArr[(byte) (b2 & 15)]);
        }
        return sb.toString();
    }

    public static boolean a(int i2) {
        return Build.VERSION.SDK_INT >= i2;
    }

    public static long a(InputStream inputStream, OutputStream outputStream) throws IOException {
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

    public static boolean a(@NonNull String str, @NonNull String str2) {
        if (str2.equals("12.11.0")) {
            return true;
        }
        cy.e("GeneralUtil", "Flurry version mismatch detected: " + str + ": " + str2 + ", flurryAnalytics: 12.11.0");
        cy.e("GeneralUtil", "Please use same version name for all flurry modules");
        return false;
    }

    public static void a(int i2, String str, String str2, boolean z) {
        if (i2 >= 100) {
            String a2 = n.a().k.a();
            long b2 = fe.b("last_streaming_session_id", Long.MIN_VALUE);
            HashMap hashMap = new HashMap();
            hashMap.put("fl.response.code", String.valueOf(i2));
            hashMap.put("fl.message", f(str));
            hashMap.put("fl.current.session", Boolean.toString(z));
            hashMap.put("fl.current.session.id", a2);
            if (i2 != 200) {
                be.a();
                be.a("Flurry.SDKReport.ServerRequest", hashMap);
            }
            hashMap.put("fl.report.identifier", str2);
            if (b2 != Long.MIN_VALUE) {
                hashMap.put("fl.last.session.id", String.valueOf(b2));
            }
            be.a();
            be.b("Flurry.SDKReport.ServerRequest", hashMap);
        }
    }
}
