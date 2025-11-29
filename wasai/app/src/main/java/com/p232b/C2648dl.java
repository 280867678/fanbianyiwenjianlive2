package com.p232b;

import android.content.Context;
import android.net.Proxy;
import android.os.Build;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.URI;
import java.util.List;

/* compiled from: ProxyUtil.java */
/* renamed from: com.b.dl */
/* loaded from: classes.dex */
public final class C2648dl {
    /* renamed from: a */
    private static String m11763a() {
        String str;
        try {
            str = Proxy.getDefaultHost();
        } catch (Throwable th) {
            C2664k.m11672b(th, "pu", "gdh");
            str = null;
        }
        return str == null ? "null" : str;
    }

    /* renamed from: a */
    public static java.net.Proxy m11762a(Context context) {
        try {
            return Build.VERSION.SDK_INT >= 11 ? m11761a(context, new URI("http://restapi.amap.com")) : m11759b(context);
        } catch (Throwable th) {
            C2664k.m11672b(th, "pu", "gp");
            return null;
        }
    }

    /* renamed from: a */
    private static java.net.Proxy m11761a(Context context, URI uri) {
        java.net.Proxy proxy;
        if (m11758c(context)) {
            try {
                List<java.net.Proxy> select = ProxySelector.getDefault().select(uri);
                if (select == null || select.isEmpty() || (proxy = select.get(0)) == null) {
                    return null;
                }
                if (proxy.type() == Proxy.Type.DIRECT) {
                    return null;
                }
                return proxy;
            } catch (Throwable th) {
                C2664k.m11672b(th, "pu", "gpsc");
            }
        }
        return null;
    }

    /* renamed from: b */
    private static int m11760b() {
        try {
            return android.net.Proxy.getDefaultPort();
        } catch (Throwable th) {
            C2664k.m11672b(th, "pu", "gdp");
            return -1;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x006c, code lost:
        if (r4 == (-1)) goto L_0x00b4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00a9, code lost:
        if (r4 == (-1)) goto L_0x00b4;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:108:0x016a A[Catch: Throwable -> 0x0166, TRY_LEAVE, TryCatch #6 {Throwable -> 0x0166, blocks: (B:101:0x015c, B:108:0x016a), top: B:124:0x015c }] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x00d9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x015c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00f9 A[Catch: all -> 0x0181, TryCatch #1 {all -> 0x0181, blocks: (B:7:0x0020, B:9:0x0026, B:11:0x0032, B:13:0x003a, B:15:0x0042, B:16:0x004a, B:18:0x0050, B:23:0x005f, B:35:0x007c, B:37:0x0084, B:38:0x008c, B:40:0x0092, B:45:0x00a1, B:62:0x00cd, B:71:0x00ec, B:73:0x00f9, B:75:0x010f, B:77:0x0115, B:82:0x0123, B:86:0x012f, B:88:0x0137, B:90:0x013d, B:95:0x014b), top: B:121:0x001a }] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0157 A[Catch: Throwable -> 0x00bb, TRY_ENTER, TRY_LEAVE, TryCatch #0 {Throwable -> 0x00bb, blocks: (B:54:0x00b6, B:99:0x0157), top: B:119:0x001a }] */
    /* JADX WARN: Type inference failed for: r11v0, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v20 */
    /* JADX WARN: Type inference failed for: r11v28 */
    /* JADX WARN: Type inference failed for: r11v32 */
    /* JADX WARN: Type inference failed for: r11v37 */
    /* JADX WARN: Type inference failed for: r11v40 */
    /* JADX WARN: Type inference failed for: r11v41 */
    /* JADX WARN: Type inference failed for: r11v44 */
    /* JADX WARN: Type inference failed for: r11v45 */
    /* JADX WARN: Type inference failed for: r11v50 */
    /* JADX WARN: Type inference failed for: r11v51 */
    /* JADX WARN: Type inference failed for: r11v52 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r2v0, types: [android.content.ContentResolver] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v14, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Unknown variable types count: 1 */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.net.Proxy m11759b(android.content.Context r11) {
        /*
            Method dump skipped, instructions count: 402
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p232b.C2648dl.m11759b(android.content.Context):java.net.Proxy");
    }

    /* renamed from: c */
    private static boolean m11758c(Context context) {
        return C2641dh.m11803r(context) == 0;
    }
}
