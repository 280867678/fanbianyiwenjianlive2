package com.bytedance.tea.crash.upload;

import android.text.TextUtils;
import com.bytedance.embedapplog.util.TTEncryptUtils;
import com.pgl.sys.ces.out.ISdkLite;
import d.c.c.c.m.f;
import d.c.c.c.m.j;
import d.c.c.c.o;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.Map;
import java.util.zip.Deflater;
import java.util.zip.GZIPOutputStream;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: CrashUploader.java */
/* loaded from: classes.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public static boolean f3552a;

    /* renamed from: b  reason: collision with root package name */
    private static c f3553b;

    /* compiled from: CrashUploader.java */
    /* loaded from: classes.dex */
    public enum a {
        f3554a(0),
        f3555b(1),
        f3556c(2);
        

        /* renamed from: d  reason: collision with root package name */
        final int f3558d;

        a(int i2) {
            this.f3558d = i2;
        }

        /* renamed from: ًٌٌٌٍٍَََِِِٟٜٟٕٕٕٕٕٝٓٓٛٞٛٞٝٚٚٙٔٚٚ٘ٝٓٔٚٓ  reason: not valid java name and contains not printable characters */
        private static String m2543(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 18594));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 6642));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 17524));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًٌٍَََُِِّْْٟٕٟٖٜٖٛٚٚٝٚٓٓ٘ٚ٘٘ٙٛٚٙٙٗ٘٘ٝ  reason: not valid java name and contains not printable characters */
        private static int m2544(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-2116346101);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }
    }

    /* compiled from: CrashUploader.java */
    /* renamed from: com.bytedance.tea.crash.upload.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public enum EnumC0078b {
        f3559a(0),
        f3560b(1),
        f3561c(2),
        f3562d(3),
        f3563e(4),
        f3564f(5);
        

        /* renamed from: g  reason: collision with root package name */
        final int f3566g;

        EnumC0078b(int i2) {
            this.f3566g = i2;
        }

        /* renamed from: ًًٍََََََّّّْْْٕٖٟٖٟٝٙٓٚٝٔ٘ٝٝٝٗٗٔٔٞٔٞٔٙ٘  reason: not valid java name and contains not printable characters */
        private static int m2545(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-2146854132);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٌٍَُِّّّْْٟٟٟٖٕٖٕٕٖٚٛٗٓٙٙ٘ٝٗٔٚ٘ٙٔٞٝٗ٘ٙٗ  reason: not valid java name and contains not printable characters */
        private static String m2546(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 21411));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 28616));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 47961));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }
    }

    public static f a(long j2, String str, byte[] bArr, a aVar, String str2, boolean z) throws IOException {
        String str3;
        byte[] bArr2;
        String str4;
        if (str == null) {
            return new f(201);
        }
        if (bArr == null) {
            bArr = new byte[0];
        }
        int length = bArr.length;
        String str5 = null;
        if (a.f3555b == aVar && length > 128) {
            bArr = b(bArr);
            str5 = m2541("㸱\ued93齛ﾏ").intern();
        } else if (a.f3556c == aVar && length > 128) {
            bArr = a(bArr);
            str5 = m2541("㸲\ued8c齔ﾓ㸷\ued9d齗").intern();
        }
        if (bArr == null) {
            return new f(202);
        }
        if (!z) {
            return a(str, bArr, str2, str5, m2541("㸆\ueda6齡ﾫ").intern(), true, false);
        }
        byte[] a2 = TTEncryptUtils.a(bArr, bArr.length);
        if (a2 != null) {
            if (TextUtils.isEmpty(new URL(str).getQuery())) {
                String intern = m2541("㹩").intern();
                if (!str.endsWith(intern)) {
                    str = str + intern;
                }
            } else {
                String intern2 = m2541("㹰").intern();
                if (!str.endsWith(intern2)) {
                    str = str + intern2;
                }
            }
            str4 = str + m2541("㸢\ued9d齭ﾛ㸷\ued9d齓ￂ㸷").intern();
            str3 = m2541("㸷\ued99齂ﾓ㸿\ued8a齓ﾋ㸿\ued86齜\uffd0㸹\ued8a齆ﾚ㸢\uedc4齁ﾋ㸤\ued8c齓ﾒ㹭\ued9d齆ￒ㸲\ued88齆ﾞ㹫\ued88").intern();
            bArr2 = a2;
        } else {
            str4 = str;
            str3 = str2;
            bArr2 = bArr;
        }
        return a(str4, bArr2, str3, str5, m2541("㸆\ueda6齡ﾫ").intern(), true, true);
    }

    public static boolean a() {
        return true;
    }

    public static boolean b() {
        return true;
    }

    /* JADX WARN: Finally extract failed */
    private static byte[] b(byte[] bArr) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(d.g.a.a.a.DEFAULT_SOCKET_BUFFER_SIZE);
        GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
        try {
            gZIPOutputStream.write(bArr);
            gZIPOutputStream.close();
            return byteArrayOutputStream.toByteArray();
        } catch (Throwable th) {
            try {
                j.b(th);
                gZIPOutputStream.close();
                return null;
            } catch (Throwable th2) {
                gZIPOutputStream.close();
                throw th2;
            }
        }
    }

    private static f c(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return new f(203);
        }
        String str = new String(bArr, Charset.forName(m2541("㸣\ued9d齔ￒ㹮").intern()));
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.length() > 0) {
                return new f(0, jSONObject);
            }
            return new f(204, str);
        } catch (JSONException unused) {
            return new f(204, str);
        }
    }

    /* renamed from: ًًٌٍٍٍَََُُُُِّٟٜٜٜٟٟٕٙٔٙٙٝٙ٘ٞٞ٘ٓٔٛٙٛٙٛٔ  reason: not valid java name and contains not printable characters */
    private static String m2541(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 15958));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 60905));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 40754));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٌٌٍٍٍَُِّّٟٖٜٕٜٜٕٖٕٛٙ٘ٛٛٗٚٚٛٛٓٛٚٚٗ٘٘ٛٚ  reason: not valid java name and contains not printable characters */
    private static int m2542(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 484356126;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public static f b(String str, String str2) {
        return a(str, str2, a());
    }

    private static byte[] a(byte[] bArr) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(d.g.a.a.a.DEFAULT_SOCKET_BUFFER_SIZE);
        Deflater deflater = new Deflater();
        deflater.setInput(bArr);
        deflater.finish();
        byte[] bArr2 = new byte[d.g.a.a.a.DEFAULT_SOCKET_BUFFER_SIZE];
        while (!deflater.finished()) {
            byteArrayOutputStream.write(bArr2, 0, deflater.deflate(bArr2));
        }
        deflater.end();
        return byteArrayOutputStream.toByteArray();
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x013e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static com.bytedance.tea.crash.upload.f a(java.lang.String r4, byte[] r5, java.lang.String r6, java.lang.String r7, java.lang.String r8, boolean r9, boolean r10) {
        /*
            Method dump skipped, instructions count: 337
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.tea.crash.upload.b.a(java.lang.String, byte[], java.lang.String, java.lang.String, java.lang.String, boolean, boolean):com.bytedance.tea.crash.upload.f");
    }

    public static f a(String str, String str2) {
        return a(str, str2, b());
    }

    public static f a(String str, String str2, String str3) {
        try {
            e eVar = new e(str, m2541("㸃\uedbd齴ￒ㹮").intern(), true);
            eVar.a(m2541("㸼\ued9a齝ﾑ").intern(), str2);
            eVar.a(m2541("㸰\ued80齞ﾚ").intern(), new File(str3));
            String a2 = eVar.a();
            try {
                JSONObject jSONObject = new JSONObject(a2);
                if (m2541("㸥\ued9c齑ﾜ").intern().equals(jSONObject.optString(m2541("㸥\ued9c齑ﾜ㸉\ued82齛ﾑ㸲").intern()))) {
                    return new f(0, jSONObject);
                }
                return new f(204, a2);
            } catch (JSONException e2) {
                return new f(205, e2);
            }
        } catch (IOException e3) {
            e3.printStackTrace();
            return new f(207);
        }
    }

    public static String a(Map map) {
        return o.e().a();
    }

    public static f a(String str, String str2, boolean z) {
        try {
            if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str)) {
                return a(2097152L, str, str2.getBytes(), a.f3555b, m2541("㸷\ued99齂ﾓ㸿\ued8a齓ﾋ㸿\ued86齜\uffd0㸼\ued9a齝ﾑ㹭\uedc9齑ﾗ㸷\ued9b齁ﾚ㸢\uedd4齇ﾋ㸰\uedc4鼊").intern(), z);
            }
            return new f(201);
        } catch (Throwable th) {
            j.b(th);
            return new f(207, th);
        }
    }

    private static byte[] a(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[d.g.a.a.a.DEFAULT_SOCKET_BUFFER_SIZE];
        while (true) {
            int read = inputStream.read(bArr);
            if (-1 != read) {
                byteArrayOutputStream.write(bArr, 0, read);
            } else {
                inputStream.close();
                try {
                    return byteArrayOutputStream.toByteArray();
                } finally {
                    f.a(byteArrayOutputStream);
                }
            }
        }
    }
}
