package p063c.p064a.p073b.p074a.p077c.p079d;

import android.content.Context;
import android.content.pm.PackageManager;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Map;
import p063c.p064a.p073b.p074a.p077c.C1418a;
import p063c.p064a.p073b.p074a.p077c.p081f.C1430b;
import p063c.p064a.p073b.p074a.p077c.p081f.C1432d;
import p063c.p064a.p073b.p074a.p077c.p081f.C1433e;
import p063c.p274r.p275a.C3271a;

/* renamed from: c.a.b.a.c.d.a */
/* loaded from: classes.dex */
public class C1421a {

    /* renamed from: a */
    static boolean f6537a = false;

    /* renamed from: b */
    static String f6538b;

    /* renamed from: c */
    private static long f6539c;

    /* renamed from: a */
    public static String m21819a(C1418a c1418a, String str, Context context) {
        String str2;
        String str3 = c1418a.f6524f;
        String str4 = "";
        if (str3 == null) {
            str3 = str4;
        }
        try {
            str2 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException unused) {
            str2 = "Unknown";
        }
        String str5 = c1418a.f6525g;
        if (str5 != null) {
            str4 = str5;
        }
        String format = String.format("ak=%s&av=%s&avsys=%s&c=%s&d=%s&sv=%s", str, str3, str2, str4, C3271a.m15714a(context), "6.5.1.3");
        C1433e.m21771d("send url :" + format);
        return format;
    }

    /* renamed from: b */
    public static byte[] m21818b(C1418a c1418a, String str, Context context, Map<String, String> map) {
        return m21817c(c1418a, str, context, map, 1);
    }

    /* renamed from: c */
    static byte[] m21817c(C1418a c1418a, String str, Context context, Map<String, String> map, int i) {
        byte[] m21776a = C1432d.m21776a(m21816d(c1418a, str, context, map));
        if (m21776a == null || m21776a.length >= 16777216) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byteArrayOutputStream.write(1);
        byteArrayOutputStream.write(C1430b.m21791d(m21776a.length));
        byteArrayOutputStream.write(i);
        byte b = (byte) 9;
        if (f6537a) {
            b = (byte) (b | 32);
        }
        byteArrayOutputStream.write(b);
        byteArrayOutputStream.write(0);
        byteArrayOutputStream.write(0);
        byteArrayOutputStream.write(m21776a);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        try {
            byteArrayOutputStream.close();
        } catch (IOException e) {
            C1433e.m21773b(e.toString());
        }
        return byteArray;
    }

    /* renamed from: d */
    private static byte[] m21816d(C1418a c1418a, String str, Context context, Map<String, String> map) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        String m21819a = m21819a(c1418a, str, context);
        if (m21819a == null || m21819a.length() <= 0) {
            byteArrayOutputStream.write(C1430b.m21792c(0));
        } else {
            byteArrayOutputStream.write(C1430b.m21792c(m21819a.getBytes().length));
            byteArrayOutputStream.write(m21819a.getBytes());
        }
        if (map != null && map.size() > 0) {
            for (String str2 : map.keySet()) {
                byteArrayOutputStream.write(C1430b.m21790e(Integer.valueOf(str2).intValue()));
                String str3 = map.get(str2);
                if (str3 != null) {
                    byteArrayOutputStream.write(C1430b.m21790e(str3.getBytes().length));
                    byteArrayOutputStream.write(str3.getBytes());
                } else {
                    byteArrayOutputStream.write(C1430b.m21790e(0));
                }
            }
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        try {
            byteArrayOutputStream.close();
        } catch (IOException e) {
            C1433e.m21773b(e.toString());
        }
        return byteArray;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public static int m21815e(byte[] bArr) {
        String str;
        int i = -1;
        if (bArr == null || bArr.length < 12) {
            str = "recv errCode UNKNOWN_ERROR";
        } else {
            f6539c = bArr.length;
            boolean z = true;
            if (C1430b.m21793b(bArr, 1, 3) + 8 == bArr.length) {
                if (1 != (bArr[5] & 1)) {
                    z = false;
                }
                i = C1430b.m21793b(bArr, 8, 4);
                int length = bArr.length - 12 >= 0 ? bArr.length - 12 : 0;
                if (length <= 0) {
                    f6538b = null;
                } else if (z) {
                    byte[] bArr2 = new byte[length];
                    System.arraycopy(bArr, 12, bArr2, 0, length);
                    byte[] m21775b = C1432d.m21775b(bArr2);
                    f6538b = new String(m21775b, 0, m21775b.length);
                } else {
                    f6538b = new String(bArr, 12, length);
                }
                C1433e.m21774a("errCode:" + i);
                return i;
            }
            str = "recv len error";
        }
        C1433e.m21773b(str);
        C1433e.m21774a("errCode:" + i);
        return i;
    }
}
