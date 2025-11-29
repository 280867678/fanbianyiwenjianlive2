package p063c.p064a.p073b.p074a.p077c.p079d;

import android.content.Context;
import android.content.pm.PackageManager;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Map;
import p063c.p064a.p073b.p074a.p077c.C1392a;
import p063c.p064a.p073b.p074a.p077c.p081f.C1404b;
import p063c.p064a.p073b.p074a.p077c.p081f.C1406d;
import p063c.p064a.p073b.p074a.p077c.p081f.C1407e;
import p063c.p270q.p271a.C3224a;

/* renamed from: c.a.b.a.c.d.a */
/* loaded from: classes.dex */
public class C1395a {

    /* renamed from: a */
    static boolean f6544a = false;

    /* renamed from: b */
    static String f6545b;

    /* renamed from: c */
    private static long f6546c;

    /* renamed from: a */
    public static String m7260a(C1392a c1392a, String str, Context context) {
        String str2;
        String str3 = c1392a.f6531f;
        String str4 = "";
        if (str3 == null) {
            str3 = str4;
        }
        try {
            str2 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException unused) {
            str2 = "Unknown";
        }
        String str5 = c1392a.f6532g;
        if (str5 != null) {
            str4 = str5;
        }
        String format = String.format("ak=%s&av=%s&avsys=%s&c=%s&d=%s&sv=%s", str, str3, str2, str4, C3224a.m15061a(context), "6.5.1.3");
        C1407e.m7308d("send url :" + format);
        return format;
    }

    /* renamed from: b */
    public static byte[] m7261b(C1392a c1392a, String str, Context context, Map<String, String> map) {
        return m7262c(c1392a, str, context, map, 1);
    }

    /* renamed from: c */
    static byte[] m7262c(C1392a c1392a, String str, Context context, Map<String, String> map, int i) {
        byte[] m7303a = C1406d.m7303a(m7263d(c1392a, str, context, map));
        if (m7303a == null || m7303a.length >= 16777216) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byteArrayOutputStream.write(1);
        byteArrayOutputStream.write(C1404b.m7288d(m7303a.length));
        byteArrayOutputStream.write(i);
        byte b = (byte) 9;
        if (f6544a) {
            b = (byte) (b | 32);
        }
        byteArrayOutputStream.write(b);
        byteArrayOutputStream.write(0);
        byteArrayOutputStream.write(0);
        byteArrayOutputStream.write(m7303a);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        try {
            byteArrayOutputStream.close();
        } catch (IOException e) {
            C1407e.m7306b(e.toString());
        }
        return byteArray;
    }

    /* renamed from: d */
    private static byte[] m7263d(C1392a c1392a, String str, Context context, Map<String, String> map) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        String m7260a = m7260a(c1392a, str, context);
        if (m7260a == null || m7260a.length() <= 0) {
            byteArrayOutputStream.write(C1404b.m7287c(0));
        } else {
            byteArrayOutputStream.write(C1404b.m7287c(m7260a.getBytes().length));
            byteArrayOutputStream.write(m7260a.getBytes());
        }
        if (map != null && map.size() > 0) {
            for (String str2 : map.keySet()) {
                byteArrayOutputStream.write(C1404b.m7289e(Integer.valueOf(str2).intValue()));
                String str3 = map.get(str2);
                if (str3 != null) {
                    byteArrayOutputStream.write(C1404b.m7289e(str3.getBytes().length));
                    byteArrayOutputStream.write(str3.getBytes());
                } else {
                    byteArrayOutputStream.write(C1404b.m7289e(0));
                }
            }
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        try {
            byteArrayOutputStream.close();
        } catch (IOException e) {
            C1407e.m7306b(e.toString());
        }
        return byteArray;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public static int m7264e(byte[] bArr) {
        String str;
        int i = -1;
        if (bArr == null || bArr.length < 12) {
            str = "recv errCode UNKNOWN_ERROR";
        } else {
            f6546c = bArr.length;
            boolean z = true;
            if (C1404b.m7286b(bArr, 1, 3) + 8 == bArr.length) {
                if (1 != (bArr[5] & 1)) {
                    z = false;
                }
                i = C1404b.m7286b(bArr, 8, 4);
                int length = bArr.length - 12 >= 0 ? bArr.length - 12 : 0;
                if (length <= 0) {
                    f6545b = null;
                } else if (z) {
                    byte[] bArr2 = new byte[length];
                    System.arraycopy(bArr, 12, bArr2, 0, length);
                    byte[] m7304b = C1406d.m7304b(bArr2);
                    f6545b = new String(m7304b, 0, m7304b.length);
                } else {
                    f6545b = new String(bArr, 12, length);
                }
                C1407e.m7305a("errCode:" + i);
                return i;
            }
            str = "recv len error";
        }
        C1407e.m7306b(str);
        C1407e.m7305a("errCode:" + i);
        return i;
    }
}
