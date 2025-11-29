package com.p232b;

import com.amap.api.maps.AMapException;
import java.net.URLConnection;

/* compiled from: BaseNetManager.java */
/* renamed from: com.b.ao */
/* loaded from: classes.dex */
public final class C2539ao {

    /* renamed from: a */
    public static int f12489a = 0;

    /* renamed from: b */
    public static String f12490b = "";

    /* renamed from: c */
    private static C2539ao f12491c;

    /* compiled from: BaseNetManager.java */
    /* renamed from: com.b.ao$a */
    /* loaded from: classes.dex */
    public interface AbstractC2540a {
        /* renamed from: a */
        URLConnection m12466a();
    }

    /* renamed from: a */
    public static C2539ao m12470a() {
        if (f12491c == null) {
            f12491c = new C2539ao();
        }
        return f12491c;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x007b A[Catch: Throwable -> 0x008f, dc -> 0x0091, TryCatch #2 {dc -> 0x0091, Throwable -> 0x008f, blocks: (B:3:0x0002, B:5:0x0008, B:7:0x0014, B:10:0x001a, B:11:0x001c, B:13:0x002b, B:16:0x002f, B:19:0x0036, B:20:0x0053, B:21:0x0057, B:23:0x006a, B:25:0x006d, B:27:0x007b, B:29:0x0082, B:31:0x0087, B:32:0x008e, B:37:0x0093, B:38:0x009a), top: B:42:0x0000 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.p232b.C2548at m12468a(com.p232b.AbstractC2547as r7, boolean r8) throws com.p232b.C2626dc {
        /*
            if (r7 == 0) goto L_0x0093
            java.lang.String r0 = r7.mo11579c()     // Catch: Throwable -> 0x008f, dc -> 0x0091
            if (r0 == 0) goto L_0x0087
            java.lang.String r0 = ""
            java.lang.String r1 = r7.mo11579c()     // Catch: Throwable -> 0x008f, dc -> 0x0091
            boolean r0 = r0.equals(r1)     // Catch: Throwable -> 0x008f, dc -> 0x0091
            if (r0 != 0) goto L_0x0087
            java.net.Proxy r0 = r7.f12513e     // Catch: Throwable -> 0x008f, dc -> 0x0091
            if (r0 != 0) goto L_0x001a
            r0 = 0
            goto L_0x001c
        L_0x001a:
            java.net.Proxy r0 = r7.f12513e     // Catch: Throwable -> 0x008f, dc -> 0x0091
        L_0x001c:
            com.b.ar r1 = new com.b.ar     // Catch: Throwable -> 0x008f, dc -> 0x0091
            int r2 = r7.f12511c     // Catch: Throwable -> 0x008f, dc -> 0x0091
            int r3 = r7.f12512d     // Catch: Throwable -> 0x008f, dc -> 0x0091
            r1.<init>(r2, r3, r0, r8)     // Catch: Throwable -> 0x008f, dc -> 0x0091
            byte[] r8 = r7.mo11683d()     // Catch: Throwable -> 0x008f, dc -> 0x0091
            if (r8 == 0) goto L_0x0053
            int r8 = r8.length     // Catch: Throwable -> 0x008f, dc -> 0x0091
            if (r8 != 0) goto L_0x002f
            goto L_0x0053
        L_0x002f:
            java.util.Map r8 = r7.mo11580b()     // Catch: Throwable -> 0x008f, dc -> 0x0091
            if (r8 != 0) goto L_0x0036
            goto L_0x0053
        L_0x0036:
            java.lang.String r8 = com.p232b.C2544ar.m12454a(r8)     // Catch: Throwable -> 0x008f, dc -> 0x0091
            java.lang.StringBuffer r0 = new java.lang.StringBuffer     // Catch: Throwable -> 0x008f, dc -> 0x0091
            r0.<init>()     // Catch: Throwable -> 0x008f, dc -> 0x0091
            java.lang.String r2 = r7.mo11579c()     // Catch: Throwable -> 0x008f, dc -> 0x0091
            r0.append(r2)     // Catch: Throwable -> 0x008f, dc -> 0x0091
            java.lang.String r2 = "?"
            r0.append(r2)     // Catch: Throwable -> 0x008f, dc -> 0x0091
            r0.append(r8)     // Catch: Throwable -> 0x008f, dc -> 0x0091
            java.lang.String r8 = r0.toString()     // Catch: Throwable -> 0x008f, dc -> 0x0091
            goto L_0x0057
        L_0x0053:
            java.lang.String r8 = r7.mo11579c()     // Catch: Throwable -> 0x008f, dc -> 0x0091
        L_0x0057:
            r2 = r8
            boolean r3 = r7.m12442l()     // Catch: Throwable -> 0x008f, dc -> 0x0091
            java.lang.String r4 = r7.mo12166k()     // Catch: Throwable -> 0x008f, dc -> 0x0091
            java.util.Map r5 = r7.mo11581a()     // Catch: Throwable -> 0x008f, dc -> 0x0091
            byte[] r8 = r7.mo11683d()     // Catch: Throwable -> 0x008f, dc -> 0x0091
            if (r8 == 0) goto L_0x006d
            int r0 = r8.length     // Catch: Throwable -> 0x008f, dc -> 0x0091
            if (r0 != 0) goto L_0x0081
        L_0x006d:
            java.util.Map r7 = r7.mo11580b()     // Catch: Throwable -> 0x008f, dc -> 0x0091
            java.lang.String r7 = com.p232b.C2544ar.m12454a(r7)     // Catch: Throwable -> 0x008f, dc -> 0x0091
            boolean r0 = android.text.TextUtils.isEmpty(r7)     // Catch: Throwable -> 0x008f, dc -> 0x0091
            if (r0 != 0) goto L_0x0081
            byte[] r7 = com.p232b.C2653do.m11724a(r7)     // Catch: Throwable -> 0x008f, dc -> 0x0091
            r6 = r7
            goto L_0x0082
        L_0x0081:
            r6 = r8
        L_0x0082:
            com.b.at r7 = r1.m12456a(r2, r3, r4, r5, r6)     // Catch: Throwable -> 0x008f, dc -> 0x0091
            return r7
        L_0x0087:
            com.b.dc r7 = new com.b.dc     // Catch: Throwable -> 0x008f, dc -> 0x0091
            java.lang.String r8 = "request url is empty"
            r7.<init>(r8)     // Catch: Throwable -> 0x008f, dc -> 0x0091
            throw r7     // Catch: Throwable -> 0x008f, dc -> 0x0091
        L_0x008f:
            r7 = move-exception
            goto L_0x009b
        L_0x0091:
            r7 = move-exception
            goto L_0x00a6
        L_0x0093:
            com.b.dc r7 = new com.b.dc     // Catch: Throwable -> 0x008f, dc -> 0x0091
            java.lang.String r8 = "requeust is null"
            r7.<init>(r8)     // Catch: Throwable -> 0x008f, dc -> 0x0091
            throw r7     // Catch: Throwable -> 0x008f, dc -> 0x0091
        L_0x009b:
            r7.printStackTrace()
            com.b.dc r7 = new com.b.dc
            java.lang.String r8 = "未知的错误"
            r7.<init>(r8)
            throw r7
        L_0x00a6:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p232b.C2539ao.m12468a(com.b.as, boolean):com.b.at");
    }

    /* renamed from: a */
    public static byte[] m12469a(AbstractC2547as asVar) throws C2626dc {
        try {
            C2548at a = m12468a(asVar, true);
            if (a != null) {
                return a.f12514a;
            }
            return null;
        } catch (C2626dc e) {
            throw e;
        }
    }

    /* renamed from: b */
    public static byte[] m12467b(AbstractC2547as asVar) throws C2626dc {
        try {
            C2548at a = m12468a(asVar, false);
            if (a != null) {
                return a.f12514a;
            }
            return null;
        } catch (C2626dc e) {
            throw e;
        } catch (Throwable th) {
            C2660h.m11693a(th, "bm", "msp");
            throw new C2626dc(AMapException.ERROR_UNKNOWN);
        }
    }
}
