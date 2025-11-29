package com.amap.api.p215b.p216a;

import android.content.Context;
import android.os.Build;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.URI;
import java.util.List;

/* compiled from: ProxyUtil.java */
/* renamed from: com.amap.api.b.a.q */
/* loaded from: classes.dex */
public class C2365q {
    /* renamed from: a */
    public static Proxy m13123a(Context context) {
        Proxy proxy;
        try {
            if (Build.VERSION.SDK_INT >= 11) {
                proxy = m13122a(context, new URI("http://restapi.amap.com"));
            } else {
                proxy = m13118b(context);
            }
            return proxy;
        } catch (Throwable th) {
            C2226ae.m13664c(th, "pu", "gp");
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x015b A[Catch: Throwable -> 0x00bd, TRY_ENTER, TRY_LEAVE, TryCatch #0 {Throwable -> 0x00bd, blocks: (B:55:0x00b8, B:101:0x015b), top: B:116:0x001a }] */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0164 A[Catch: Throwable -> 0x0170, TRY_LEAVE, TryCatch #11 {Throwable -> 0x0170, blocks: (B:102:0x015e, B:104:0x0164), top: B:122:0x015e }] */
    /* JADX WARN: Removed duplicated region for block: B:118:0x00db A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00b8 A[Catch: Throwable -> 0x00bd, TRY_ENTER, TRY_LEAVE, TryCatch #0 {Throwable -> 0x00bd, blocks: (B:55:0x00b8, B:101:0x015b), top: B:116:0x001a }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00fb A[Catch: all -> 0x017c, TryCatch #13 {all -> 0x017c, blocks: (B:7:0x0020, B:9:0x0026, B:11:0x0032, B:13:0x003a, B:15:0x0042, B:16:0x004a, B:18:0x0050, B:23:0x005f, B:35:0x007c, B:37:0x0084, B:38:0x008c, B:40:0x0092, B:45:0x00a1, B:63:0x00cf, B:72:0x00ee, B:74:0x00fb, B:76:0x0111, B:78:0x0117, B:83:0x0124, B:87:0x0131, B:89:0x0139, B:91:0x013f, B:96:0x014c), top: B:124:0x001a }] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0157  */
    /* JADX WARN: Type inference failed for: r11v0, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v24 */
    /* JADX WARN: Type inference failed for: r11v28 */
    /* JADX WARN: Type inference failed for: r11v33 */
    /* JADX WARN: Type inference failed for: r11v36 */
    /* JADX WARN: Type inference failed for: r11v39 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v40 */
    /* JADX WARN: Type inference failed for: r11v47 */
    /* JADX WARN: Type inference failed for: r11v48 */
    /* JADX WARN: Type inference failed for: r11v49 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r2v0, types: [android.content.ContentResolver] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v13, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Unknown variable types count: 1 */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.net.Proxy m13118b(android.content.Context r11) {
        /*
            Method dump skipped, instructions count: 397
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.p215b.p216a.C2365q.m13118b(android.content.Context):java.net.Proxy");
    }

    /* renamed from: a */
    public static String m13121a(String str) {
        return C2369s.m13075c(str);
    }

    /* renamed from: a */
    private static boolean m13120a(String str, int i) {
        return (str == null || str.length() <= 0 || i == -1) ? false : true;
    }

    /* renamed from: a */
    private static String m13124a() {
        String str;
        try {
            str = android.net.Proxy.getDefaultHost();
        } catch (Throwable th) {
            C2226ae.m13664c(th, "pu", "gdh");
            str = null;
        }
        return str == null ? "null" : str;
    }

    /* renamed from: a */
    private static Proxy m13122a(Context context, URI uri) {
        Proxy proxy;
        if (m13117c(context)) {
            try {
                List<Proxy> select = ProxySelector.getDefault().select(uri);
                if (select == null || select.isEmpty() || (proxy = select.get(0)) == null) {
                    return null;
                }
                if (proxy.type() == Proxy.Type.DIRECT) {
                    return null;
                }
                return proxy;
            } catch (Throwable th) {
                C2226ae.m13664c(th, "pu", "gpsc");
            }
        }
        return null;
    }

    /* renamed from: c */
    private static boolean m13117c(Context context) {
        return C2357m.m13169r(context) == 0;
    }

    /* renamed from: b */
    private static int m13119b() {
        try {
            return android.net.Proxy.getDefaultPort();
        } catch (Throwable th) {
            C2226ae.m13664c(th, "pu", "gdp");
            return -1;
        }
    }
}
