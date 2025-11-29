package com.bytedance.sdk.openadsdk.core.widget.webview.a;

import com.bytedance.sdk.openadsdk.core.e.o;
import com.bytedance.sdk.openadsdk.core.e.p;
import com.bytedance.sdk.openadsdk.core.i.m;
import com.bytedance.sdk.openadsdk.utils.k;
import com.pgl.sys.ces.out.ISdkLite;
import java.io.File;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* compiled from: TTDynamic.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private static final ExecutorService f2840a = Executors.newCachedThreadPool();

    public static void a() {
        b.a();
        d.a();
    }

    public static void b() {
        try {
            f.d();
            File e2 = b.e();
            if (e2 != null && e2.exists()) {
                if (e2.getParentFile() != null) {
                    k.c(e2.getParentFile());
                } else {
                    k.c(e2);
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static void c() {
        d.a().b();
    }

    public static String d() {
        return c.c();
    }

    public static o e() {
        return b.a().c();
    }

    public static boolean f() {
        return b.a().b();
    }

    /* renamed from: ٌٌٌَََُُُِِِّّْْٖٖٕٕٖٜٖٖٜٕٙٝٚٔٓٔٝٚٗٔٛٛٙٝ  reason: not valid java name and contains not printable characters */
    private static String m1869(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 57324));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 41249));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 61213));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٌٌٍٍُِِِّّْْْْْٟٕٕٖٕٟٖٟٙٚٛٝٔٝٛٚٚٝٛ٘ٛٝ  reason: not valid java name and contains not printable characters */
    private static int m1870(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1791862514);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public static void a(com.bytedance.sdk.openadsdk.core.e.k kVar) {
        d.a().a(kVar);
    }

    public static void a(m mVar) {
        d.a().a(mVar, "");
    }

    public static void a(Set<String> set) {
        d.a().a(set);
    }

    public static p a(String str) {
        return d.a().a(str);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0052, code lost:
        if (r2.b().equals(r5) != false) goto L_0x0055;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0057 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.webkit.WebResourceResponse a(java.lang.String r5, com.bytedance.sdk.openadsdk.core.widget.webview.a.e.a r6) {
        /*
            boolean r0 = f()
            r1 = 0
            if (r0 == 0) goto L_0x0054
            com.bytedance.sdk.openadsdk.core.e.o r0 = e()
            java.util.List r0 = r0.d()
            java.util.Iterator r0 = r0.iterator()
        L_0x0013:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x0054
            java.lang.Object r2 = r0.next()
            com.bytedance.sdk.openadsdk.core.e.o$a r2 = (com.bytedance.sdk.openadsdk.core.e.o.a) r2
            java.lang.String r3 = r2.a()
            if (r3 == 0) goto L_0x0013
            java.lang.String r3 = r2.a()
            boolean r3 = r3.equals(r5)
            if (r3 == 0) goto L_0x0013
            java.lang.String r5 = r2.a()
            java.lang.String r5 = com.bytedance.sdk.openadsdk.utils.j.a(r5)
            java.io.File r0 = new java.io.File
            java.io.File r3 = com.bytedance.sdk.openadsdk.core.widget.webview.a.b.e()
            r0.<init>(r3, r5)
            java.lang.String r5 = com.bytedance.sdk.openadsdk.utils.j.a(r0)
            java.lang.String r3 = r2.b()
            if (r3 == 0) goto L_0x0054
            java.lang.String r2 = r2.b()
            boolean r5 = r2.equals(r5)
            if (r5 != 0) goto L_0x0055
        L_0x0054:
            r0 = r1
        L_0x0055:
            if (r0 == 0) goto L_0x0097
            java.io.PipedOutputStream r5 = new java.io.PipedOutputStream     // Catch: all -> 0x007f
            r5.<init>()     // Catch: all -> 0x007f
            java.io.PipedInputStream r2 = new java.io.PipedInputStream     // Catch: all -> 0x007f
            r2.<init>(r5)     // Catch: all -> 0x007f
            java.util.concurrent.ExecutorService r3 = com.bytedance.sdk.openadsdk.core.widget.webview.a.a.f2840a     // Catch: all -> 0x007f
            com.bytedance.sdk.openadsdk.core.widget.webview.a.a$1 r4 = new com.bytedance.sdk.openadsdk.core.widget.webview.a.a$1     // Catch: all -> 0x007f
            r4.<init>()     // Catch: all -> 0x007f
            r3.execute(r4)     // Catch: all -> 0x007f
            android.webkit.WebResourceResponse r5 = new android.webkit.WebResourceResponse     // Catch: all -> 0x007f
            java.lang.String r6 = r6.a()     // Catch: all -> 0x007f
            java.lang.String r0 = "\udf99ꅕ\uef7bￒ\udfd4"
            java.lang.String r0 = m1869(r0)     // Catch: all -> 0x007f
            java.lang.String r0 = r0.intern()     // Catch: all -> 0x007f
            r5.<init>(r6, r0, r2)     // Catch: all -> 0x007f
            goto L_0x0098
        L_0x007f:
            r5 = move-exception
            java.lang.String r6 = "\udfb8ꅵ\uef59ﾆ\udf82ꅀ\uef70ﾖ\udf8f"
            java.lang.String r6 = m1869(r6)
            java.lang.String r6 = r6.intern()
            java.lang.String r0 = "\udf8bꅄ\uef69\uffdf\udf84ꅕ\uef70ﾓ\udfccꅶ\uef78ﾝ\udfbeꅄ\uef6eﾐ\udf99ꅓ\uef7eﾚ\udfbeꅄ\uef6eﾏ\udf83ꅏ\uef6eﾚ\udfccꅄ\uef6fﾍ\udf83ꅓ"
            java.lang.String r0 = m1869(r0)
            java.lang.String r0 = r0.intern()
            com.bytedance.sdk.openadsdk.utils.s.c(r6, r0, r5)
        L_0x0097:
            r5 = r1
        L_0x0098:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.widget.webview.a.a.a(java.lang.String, com.bytedance.sdk.openadsdk.core.widget.webview.a.e$a):android.webkit.WebResourceResponse");
    }

    public static p b(com.bytedance.sdk.openadsdk.core.e.k kVar) {
        if (kVar == null || kVar.r() == null) {
            return null;
        }
        return d.a().a(kVar.r().b());
    }
}
