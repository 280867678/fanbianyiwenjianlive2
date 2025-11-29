package com.bytedance.sdk.openadsdk.g.a;

import android.text.TextUtils;
import android.util.LruCache;
import android.widget.ImageView;
import com.bytedance.sdk.openadsdk.b.d;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.utils.j;
import com.bytedance.sdk.openadsdk.utils.s;
import com.pgl.sys.ces.out.ISdkLite;
import d.c.b.a.c;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.WeakHashMap;

/* compiled from: GifCache.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private static String f3076a;

    /* renamed from: e  reason: collision with root package name */
    private static volatile a f3077e;

    /* renamed from: b  reason: collision with root package name */
    private WeakHashMap<String, String> f3078b = new WeakHashMap<>();

    /* renamed from: d  reason: collision with root package name */
    private final LruCache<String, C0071a> f3080d = new LruCache<String, C0071a>(5242880) { // from class: com.bytedance.sdk.openadsdk.g.a.a.1
        /* renamed from: ًًٌٌٌٍٍَََُُُِِْٜٕٟٔٛٞٛٞٙٝٔٗٝٚٙٙٓٝٗٓٛٛٚٞ  reason: not valid java name and contains not printable characters */
        private static int m2079(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1662105580);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٌٌٍٍُُُِِِّّّْْْٟٕٜٕٕٜٕٖٕٞٝٓ٘ٙٛٝٞٞٙٔٞٚٗ  reason: not valid java name and contains not printable characters */
        private static String m2080(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 46538));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 54869));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 33512));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public int sizeOf(String str, C0071a aVar) {
            byte[] bArr = aVar.f3082a;
            int i2 = 0;
            if (bArr != null) {
                i2 = 0 + bArr.length;
            }
            return i2 == 0 ? super.sizeOf(str, aVar) : i2;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public void entryRemoved(boolean z, String str, C0071a aVar, C0071a aVar2) {
            super.entryRemoved(z, str, aVar, aVar2);
            if (z && aVar != null) {
                aVar.f3082a = null;
            }
        }
    };

    /* renamed from: c  reason: collision with root package name */
    private final com.bytedance.sdk.openadsdk.b.a f3079c = new d();

    /* compiled from: GifCache.java */
    /* renamed from: com.bytedance.sdk.openadsdk.g.a.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0071a {

        /* renamed from: a  reason: collision with root package name */
        byte[] f3082a;

        public C0071a(byte[] bArr) {
            this.f3082a = bArr;
        }

        /* renamed from: ًًًًٌٍٍٍٍٍََُِْٕٕٜٖٖٖٜٜٟٟٜٟٞٓٛٓٔٓٛٔٝٔٓٔ٘  reason: not valid java name and contains not printable characters */
        private static int m2081(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1929986334);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًًٌٌٍََََُِّْْْٖٟٟٟٕٚٓٔٓٗٛٞٔٝ٘ٚٞ٘ٗٗٝٗٗ  reason: not valid java name and contains not printable characters */
        private static String m2082(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 56669));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 7746));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 38909));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }
    }

    private a() {
    }

    public static a a() {
        if (f3077e == null) {
            synchronized (a.class) {
                if (f3077e == null) {
                    f3077e = new a();
                }
            }
        }
        return f3077e;
    }

    /* renamed from: ًًٌٍٍٍٍَُُْْْْٕٕٜٜٟٟٕٟٖٟٛٛٔٛٝٔٓٞٗٗٚٞٚٝٓٛ  reason: not valid java name and contains not printable characters */
    private static int m2077(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 456760047;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٌَُِِِّّّْْْٟٕٜٜٖٟٖٜٖٜٕٟٖٕٖٗٔٗٝٝٚٓٔٛٙٗ  reason: not valid java name and contains not printable characters */
    private static String m2078(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 11923));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 36928));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 49727));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public synchronized C0071a b(String str) {
        Throwable th;
        FileInputStream fileInputStream;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        C0071a aVar = this.f3080d.get(str);
        if (aVar != null) {
            return aVar;
        }
        File file = new File(b(), str);
        if (file.exists()) {
            try {
                fileInputStream = new FileInputStream(file);
                try {
                    ByteBuffer allocate = ByteBuffer.allocate(Long.valueOf(file.length()).intValue());
                    fileInputStream.getChannel().read(allocate);
                    C0071a aVar2 = new C0071a(allocate.array());
                    try {
                        fileInputStream.close();
                    } catch (IOException unused) {
                    }
                    return aVar2;
                } catch (Throwable th2) {
                    th = th2;
                    s.c(m2078("⻔逩쉙ﾼ⻲連쉗ﾚ").intern(), m2078("\u2ef4逩쉙ﾼ⻲連쉗ﾚ⺳逧쉚ﾋ⺳逥쉍ﾍ\u2efc進숟").intern(), th);
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (IOException unused2) {
                        }
                    }
                    return null;
                }
            } catch (Throwable th3) {
                th = th3;
                fileInputStream = null;
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x00af, code lost:
        if (r4 == null) goto L_0x00b2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized void a(java.lang.String r8, byte[] r9) {
        /*
            r7 = this;
            monitor-enter(r7)
            boolean r0 = android.text.TextUtils.isEmpty(r8)     // Catch: all -> 0x00bd
            if (r0 != 0) goto L_0x00bb
            if (r9 != 0) goto L_0x000b
            goto L_0x00bb
        L_0x000b:
            boolean r0 = r7.a(r9)     // Catch: all -> 0x00bd
            if (r0 != 0) goto L_0x0034
            android.util.LruCache<java.lang.String, com.bytedance.sdk.openadsdk.g.a.a$a> r0 = r7.f3080d     // Catch: all -> 0x001c
            com.bytedance.sdk.openadsdk.g.a.a$a r1 = new com.bytedance.sdk.openadsdk.g.a.a$a     // Catch: all -> 0x001c
            r1.<init>(r9)     // Catch: all -> 0x001c
            r0.put(r8, r1)     // Catch: all -> 0x001c
            goto L_0x0034
        L_0x001c:
            r0 = move-exception
            java.lang.String r1 = "⻔逩쉙ﾼ⻲連쉗ﾚ"
            java.lang.String r1 = m2078(r1)     // Catch: all -> 0x00bd
            java.lang.String r1 = r1.intern()     // Catch: all -> 0x00bd
            java.lang.String r2 = "\u2ef4逩쉙ﾼ⻲連쉗ﾚ⺳逭쉳ﾍ⻦逃쉞ﾜ\u2efb逥숑ﾏ⻦逴숟ﾚ⻡進쉐ﾍ⺳"
            java.lang.String r2 = m2078(r2)     // Catch: all -> 0x00bd
            java.lang.String r2 = r2.intern()     // Catch: all -> 0x00bd
            com.bytedance.sdk.openadsdk.utils.s.c(r1, r2, r0)     // Catch: all -> 0x00bd
        L_0x0034:
            java.io.File r0 = new java.io.File     // Catch: all -> 0x00bd
            java.lang.String r1 = b()     // Catch: all -> 0x00bd
            r0.<init>(r1, r8)     // Catch: all -> 0x00bd
            boolean r8 = r0.exists()     // Catch: all -> 0x00bd
            r1 = 0
            if (r8 == 0) goto L_0x0055
            boolean r8 = r0.isFile()     // Catch: all -> 0x00bd
            if (r8 == 0) goto L_0x0055
            long r3 = r0.length()     // Catch: all -> 0x00bd
            int r8 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r8 <= 0) goto L_0x0055
            monitor-exit(r7)
            return
        L_0x0055:
            java.io.File r8 = new java.io.File     // Catch: all -> 0x00bd
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: all -> 0x00bd
            r3.<init>()     // Catch: all -> 0x00bd
            r3.append(r0)     // Catch: all -> 0x00bd
            java.lang.String r4 = "⺽逴쉒ﾏ"
            java.lang.String r4 = m2078(r4)     // Catch: all -> 0x00bd
            java.lang.String r4 = r4.intern()     // Catch: all -> 0x00bd
            r3.append(r4)     // Catch: all -> 0x00bd
            java.lang.String r3 = r3.toString()     // Catch: all -> 0x00bd
            r8.<init>(r3)     // Catch: all -> 0x00bd
            r8.delete()     // Catch: all -> 0x00bd
            r3 = 0
            r8.createNewFile()     // Catch: all -> 0x00a8
            java.io.FileOutputStream r4 = new java.io.FileOutputStream     // Catch: all -> 0x00a8
            r4.<init>(r8)     // Catch: all -> 0x00a8
            r4.write(r9)     // Catch: all -> 0x00a9
            r4.flush()     // Catch: all -> 0x00a9
            boolean r9 = r8.exists()     // Catch: all -> 0x00a9
            if (r9 == 0) goto L_0x009f
            long r5 = r8.length()     // Catch: all -> 0x00a9
            int r9 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r9 <= 0) goto L_0x009f
            boolean r9 = r0.exists()     // Catch: all -> 0x00a9
            if (r9 == 0) goto L_0x009c
            r0.delete()     // Catch: all -> 0x00a9
        L_0x009c:
            r8.renameTo(r0)     // Catch: all -> 0x00a9
        L_0x009f:
            com.bytedance.sdk.openadsdk.b.a r9 = r7.f3079c     // Catch: all -> 0x00a9
            r9.a(r0)     // Catch: all -> 0x00a9
        L_0x00a4:
            r4.close()     // Catch: IOException -> 0x00b2, all -> 0x00bd
            goto L_0x00b2
        L_0x00a8:
            r4 = r3
        L_0x00a9:
            r8.delete()     // Catch: all -> 0x00b4
            r0.delete()     // Catch: all -> 0x00b4
            if (r4 == 0) goto L_0x00b2
            goto L_0x00a4
        L_0x00b2:
            monitor-exit(r7)
            return
        L_0x00b4:
            r8 = move-exception
            if (r4 == 0) goto L_0x00ba
            r4.close()     // Catch: IOException -> 0x00ba, all -> 0x00bd
        L_0x00ba:
            throw r8     // Catch: all -> 0x00bd
        L_0x00bb:
            monitor-exit(r7)
            return
        L_0x00bd:
            r8 = move-exception
            monitor-exit(r7)
            goto L_0x00c1
        L_0x00c0:
            throw r8
        L_0x00c1:
            goto L_0x00c0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.g.a.a.a(java.lang.String, byte[]):void");
    }

    private static String b() {
        if (TextUtils.isEmpty(f3076a)) {
            File file = new File(c.a(n.a()), m2078("\u2ef7逩쉌ﾔ⻔逩쉙").intern());
            file.mkdirs();
            f3076a = file.getAbsolutePath();
        }
        return f3076a;
    }

    private boolean a(byte[] bArr) {
        return bArr != null && bArr.length >= 3 && bArr[0] == 71 && bArr[1] == 73 && bArr[2] == 70;
    }

    public synchronized File a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        File file = new File(b(), str);
        if (file.exists()) {
            if (file.length() > 0) {
                return file;
            }
        }
        return null;
    }

    public synchronized String a(String str, int i2, int i3, ImageView.ScaleType scaleType) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.startsWith(m2078("\u2efb逴쉋ﾏ⻠").intern())) {
            str = str.replaceFirst(m2078("\u2efb逴쉋ﾏ⻠").intern(), m2078("\u2efb逴쉋ﾏ").intern());
        }
        String str2 = this.f3078b.get(str);
        if (!TextUtils.isEmpty(str2)) {
            return str2;
        }
        String a2 = j.a(str);
        this.f3078b.put(str, a2);
        return a2;
    }
}
