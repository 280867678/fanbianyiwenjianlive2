package com.bytedance.sdk.openadsdk.core.widget.webview.a;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.e.o;
import com.bytedance.sdk.openadsdk.utils.j;
import com.bytedance.sdk.openadsdk.utils.s;
import com.pgl.sys.ces.out.ISdkLite;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import org.json.JSONObject;

/* compiled from: Version.java */
/* loaded from: classes.dex */
public class f {

    /* renamed from: a  reason: collision with root package name */
    private static o f2873a;

    public static void a() {
        FileInputStream fileInputStream;
        Throwable th;
        String intern = m1892("詔唤㗄ﾌ詫售㗘").intern();
        FileInputStream fileInputStream2 = null;
        try {
            try {
                File file = new File(b.e(), m1892("詶唤㗛ﾏ詝唱㗝ﾘ詝唨㗘ﾙ詭啯㗜ﾌ詭唯").intern());
                Long valueOf = Long.valueOf(file.length());
                if (valueOf.longValue() <= 0 || !file.exists() || !file.isFile()) {
                    s.b(intern, m1892("詴唤㗄ﾌ詫售㗘\uffdf該唪㗑\uffdf詨唲㗙ﾑ訢唧㗟ﾓ詧啡㗒ﾐ詧唲㖖ﾑ詭唵㖖ﾚ詺唨㗅ﾋ").intern());
                } else {
                    byte[] bArr = new byte[valueOf.intValue()];
                    fileInputStream = new FileInputStream(file);
                    try {
                        fileInputStream.read(bArr);
                        o a2 = o.a(new JSONObject(new String(bArr, m1892("詷唵㗐ￒ診").intern())));
                        if (a2 != null) {
                            f2873a = a2;
                            s.b(intern, m1892("詭唭㗒\uffdf詴唤㗄ﾌ詫售㗘\uffdf詰唤㗗ﾛ訢唲㗃ﾜ詡唤㗅ﾌ訸啡").intern() + f2873a.b());
                        }
                        fileInputStream2 = fileInputStream;
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            s.c(intern, m1892("詴唤㗄ﾌ詫售㗘\uffdf詫唯㗟ﾋ訢唤㗄ﾍ詭唳").intern(), th);
                            if (fileInputStream != null) {
                                fileInputStream.close();
                            }
                            return;
                        } catch (Throwable th3) {
                            if (fileInputStream != null) {
                                try {
                                    fileInputStream.close();
                                } catch (IOException unused) {
                                }
                            }
                            throw th3;
                        }
                    }
                }
            } catch (IOException unused2) {
                return;
            }
        } catch (Throwable th4) {
            th = th4;
            fileInputStream = null;
        }
        if (fileInputStream2 != null) {
            fileInputStream2.close();
        }
    }

    public static synchronized o b() {
        o oVar;
        synchronized (f.class) {
            oVar = f2873a;
        }
        return oVar;
    }

    public static void c() {
        Throwable th;
        o oVar = f2873a;
        String intern = m1892("詔唤㗄ﾌ詫售㗘").intern();
        if (oVar == null) {
            s.b(intern, m1892("詴唤㗄ﾌ詫售㗘\uffdf話唠㗀ﾚ訢唤㗄ﾍ詭唳㖇").intern());
            return;
        }
        String f2 = oVar.f();
        if (TextUtils.isEmpty(f2)) {
            s.b(intern, m1892("詴唤㗄ﾌ詫售㗘\uffdf話唠㗀ﾚ訢唤㗄ﾍ詭唳㖄").intern());
            return;
        }
        File file = new File(b.e(), m1892("詶唤㗛ﾏ詝唱㗝ﾘ詝唨㗘ﾙ詭啯㗜ﾌ詭唯").intern());
        File file2 = new File(file + m1892("訬唵㗛ﾏ").intern());
        if (file2.exists()) {
            file2.delete();
        }
        FileOutputStream fileOutputStream = null;
        try {
            fileOutputStream = new FileOutputStream(file2);
            try {
                fileOutputStream.write(f2.getBytes(m1892("詷唵㗐ￒ診").intern()));
                if (file.exists()) {
                    file.delete();
                }
                file2.renameTo(file);
            } catch (Throwable th2) {
                th = th2;
                try {
                    s.c(intern, m1892("詴唤㗄ﾌ詫售㗘\uffdf話唠㗀ﾚ訢唤㗄ﾍ詭唳㖅").intern(), th);
                    if (fileOutputStream == null) {
                        return;
                    }
                    fileOutputStream.close();
                } catch (Throwable th3) {
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException unused) {
                        }
                    }
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            th = th4;
        }
        try {
            fileOutputStream.close();
        } catch (IOException unused2) {
        }
    }

    public static void d() {
        o b2 = b();
        if (b2 != null) {
            File e2 = b.e();
            try {
                new File(e2, m1892("詶唤㗛ﾏ詝唱㗝ﾘ詝唨㗘ﾙ詭啯㗜ﾌ詭唯").intern()).delete();
            } catch (Throwable unused) {
            }
            if (b2.d() != null) {
                for (o.a aVar : b2.d()) {
                    try {
                        new File(e2, j.a(aVar.a())).delete();
                    } catch (Throwable unused2) {
                    }
                }
            }
            f2873a = null;
        }
    }

    /* renamed from: ًًٌٌََُّْْٖٖٕٜٜٜٖٞ٘ٝٚٔٔٛٗٔٗٔٙٞٔٛ٘ٔٛ٘٘ٛٗٛ  reason: not valid java name and contains not printable characters */
    private static int m1891(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-386545304);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٍٍٍُُُِّّّّْْٟٕٟٕٖٜٕٟٕٚٙٔٓٓٓٚٚٔٓٞٚٙٚٗٔ  reason: not valid java name and contains not printable characters */
    private static String m1892(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 35330));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 21825));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 13750));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public static boolean b(String str) {
        String intern = m1892("詞啯").intern();
        if (b() != null && !TextUtils.isEmpty(b().b())) {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            String b2 = b().b();
            String[] split = str.split(intern);
            String[] split2 = b2.split(intern);
            int min = Math.min(split.length, split2.length);
            for (int i2 = 0; i2 < min; i2++) {
                int length = split[i2].length() - split2[i2].length();
                if (length != 0) {
                    return length > 0;
                }
                int compareTo = split[i2].compareTo(split2[i2]);
                if (compareTo > 0) {
                    return true;
                }
                if (compareTo < 0) {
                    return false;
                }
                if (i2 == min - 1) {
                    return split.length > split2.length;
                }
            }
            return false;
        }
        return true;
    }

    public static synchronized void a(o oVar) {
        synchronized (f.class) {
            if (oVar != null) {
                if (oVar.e()) {
                    f2873a = oVar;
                }
            }
        }
    }

    public static o.a a(String str) {
        if (!TextUtils.isEmpty(str) && b() != null && b().d() != null && b().e()) {
            for (o.a aVar : b().d()) {
                if (aVar.a() != null && aVar.a().equals(str)) {
                    return aVar;
                }
            }
        }
        return null;
    }
}
