package p063c.p064a.p073b.p074a.p077c.p079d;

import android.content.Context;
import android.content.pm.PackageManager;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Map;
import p063c.p064a.p073b.p074a.p077c.C1410a;
import p063c.p064a.p073b.p074a.p077c.p081f.C1422b;
import p063c.p064a.p073b.p074a.p077c.p081f.C1424d;
import p063c.p064a.p073b.p074a.p077c.p081f.C1425e;
import p063c.p270q.p271a.C3242a;

/* renamed from: c.a.b.a.c.d.a */
/* loaded from: classes.dex */
public class C1413a {

    /* renamed from: a */
    static boolean f6550a = false;

    /* renamed from: b */
    static String f6551b;

    /* renamed from: c */
    private static long f6552c;

    /* renamed from: a */
    public static String m20774a(C1410a c1410a, String str, Context context) {
        String str2;
        String str3 = c1410a.f6537f;
        String str4 = "";
        if (str3 == null) {
            str3 = str4;
        }
        try {
            str2 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException unused) {
            str2 = "Unknown";
        }
        String str5 = c1410a.f6538g;
        if (str5 != null) {
            str4 = str5;
        }
        String format = String.format("ak=%s&av=%s&avsys=%s&c=%s&d=%s&sv=%s", str, str3, str2, str4, C3242a.m14727a(context), "6.5.1.3");
        C1425e.m20726d("send url :" + format);
        return format;
    }

    /* renamed from: b */
    public static byte[] m20773b(C1410a c1410a, String str, Context context, Map<String, String> map) {
        return m20772c(c1410a, str, context, map, 1);
    }

    /* renamed from: c */
    static byte[] m20772c(C1410a c1410a, String str, Context context, Map<String, String> map, int i) {
        byte[] m20731a = C1424d.m20731a(m20771d(c1410a, str, context, map));
        if (m20731a == null || m20731a.length >= 16777216) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byteArrayOutputStream.write(1);
        byteArrayOutputStream.write(C1422b.m20746d(m20731a.length));
        byteArrayOutputStream.write(i);
        byte b = (byte) 9;
        if (f6550a) {
            b = (byte) (b | 32);
        }
        byteArrayOutputStream.write(b);
        byteArrayOutputStream.write(0);
        byteArrayOutputStream.write(0);
        byteArrayOutputStream.write(m20731a);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        try {
            byteArrayOutputStream.close();
        } catch (IOException e) {
            C1425e.m20728b(e.toString());
        }
        return byteArray;
    }

    /* renamed from: d */
    private static byte[] m20771d(C1410a c1410a, String str, Context context, Map<String, String> map) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        String m20774a = m20774a(c1410a, str, context);
        if (m20774a == null || m20774a.length() <= 0) {
            byteArrayOutputStream.write(C1422b.m20747c(0));
        } else {
            byteArrayOutputStream.write(C1422b.m20747c(m20774a.getBytes().length));
            byteArrayOutputStream.write(m20774a.getBytes());
        }
        if (map != null && map.size() > 0) {
            for (String str2 : map.keySet()) {
                byteArrayOutputStream.write(C1422b.m20745e(Integer.valueOf(str2).intValue()));
                String str3 = map.get(str2);
                if (str3 != null) {
                    byteArrayOutputStream.write(C1422b.m20745e(str3.getBytes().length));
                    byteArrayOutputStream.write(str3.getBytes());
                } else {
                    byteArrayOutputStream.write(C1422b.m20745e(0));
                }
            }
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        try {
            byteArrayOutputStream.close();
        } catch (IOException e) {
            C1425e.m20728b(e.toString());
        }
        return byteArray;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public static int m20770e(byte[] bArr) {
        String str;
        int i = -1;
        if (bArr == null || bArr.length < 12) {
            str = "recv errCode UNKNOWN_ERROR";
        } else {
            f6552c = bArr.length;
            boolean z = true;
            if (C1422b.m20748b(bArr, 1, 3) + 8 == bArr.length) {
                if (1 != (bArr[5] & 1)) {
                    z = false;
                }
                i = C1422b.m20748b(bArr, 8, 4);
                int length = bArr.length - 12 >= 0 ? bArr.length - 12 : 0;
                if (length <= 0) {
                    f6551b = null;
                } else if (z) {
                    byte[] bArr2 = new byte[length];
                    System.arraycopy(bArr, 12, bArr2, 0, length);
                    byte[] m20730b = C1424d.m20730b(bArr2);
                    f6551b = new String(m20730b, 0, m20730b.length);
                } else {
                    f6551b = new String(bArr, 12, length);
                }
                C1425e.m20729a("errCode:" + i);
                return i;
            }
            str = "recv len error";
        }
        C1425e.m20728b(str);
        C1425e.m20729a("errCode:" + i);
        return i;
    }
}
