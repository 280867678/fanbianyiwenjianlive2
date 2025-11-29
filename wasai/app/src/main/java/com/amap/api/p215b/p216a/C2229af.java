package com.amap.api.p215b.p216a;

import android.content.Context;
import android.os.Build;
import com.p416ut.device.AidConstants;
import com.tencent.qcloud.core.util.IOUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* compiled from: ErrorLogManager.java */
/* renamed from: com.amap.api.b.a.af */
/* loaded from: classes.dex */
public class C2229af {

    /* renamed from: a */
    private static WeakReference<C2294bq> f10980a = null;

    /* renamed from: b */
    private static boolean f10981b = true;

    /* renamed from: c */
    private static WeakReference<AbstractC2318cj> f10982c;

    /* renamed from: d */
    private static WeakReference<AbstractC2318cj> f10983d;

    /* renamed from: e */
    private static String[] f10984e = new String[10];

    /* renamed from: f */
    private static int f10985f = 0;

    /* renamed from: g */
    private static boolean f10986g = false;

    /* renamed from: h */
    private static int f10987h = 0;

    /* renamed from: i */
    private static C2366r f10988i;

    /* renamed from: a */
    private static boolean m13654a(C2366r rVar) {
        return rVar != null && rVar.m13108e();
    }

    /* renamed from: a */
    private static void m13658a(Context context, C2366r rVar, int i, String str, String str2) {
        String str3;
        String a = C2304bw.m13355a();
        String a2 = C2304bw.m13351a(C2344j.m13235a(context), C2304bw.m13353a(context, rVar), a, i, str, str2);
        if (a2 != null && !"".equals(a2)) {
            String c = C2364p.m13128c(str2);
            if (i == 1) {
                str3 = C2223ac.f10958b;
            } else if (i == 2) {
                str3 = C2223ac.f10960d;
            } else if (i == 0) {
                str3 = C2223ac.f10959c;
            } else {
                return;
            }
            m13656a(context, c, str3, a2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m13660a(Context context) {
        String a;
        C2366r rVar;
        List<C2366r> c = C2223ac.m13679c(context);
        if (c != null && c.size() != 0 && (a = m13650a(c)) != null && !"".equals(a) && (rVar = f10988i) != null) {
            m13658a(context, rVar, 2, "ANR", a);
        }
    }

    /* renamed from: a */
    public static void m13655a(Context context, Throwable th, int i, String str, String str2) {
        String a = C2369s.m13084a(th);
        C2366r a2 = m13657a(context, a);
        if (m13654a(a2)) {
            String replaceAll = a.replaceAll(IOUtils.LINE_SEPARATOR_UNIX, "<br/>");
            String a3 = m13651a(th);
            if (a3 != null && !"".equals(a3)) {
                StringBuilder sb = new StringBuilder();
                if (str != null) {
                    sb.append("class:");
                    sb.append(str);
                }
                if (str2 != null) {
                    sb.append(" method:");
                    sb.append(str2);
                    sb.append("$");
                    sb.append("<br/>");
                }
                sb.append(replaceAll);
                m13658a(context, a2, i, a3, sb.toString());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m13653a(C2366r rVar, Context context, String str, String str2) {
        if (m13654a(rVar) && str != null && !"".equals(str)) {
            m13658a(context, rVar, 0, str, str2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static void m13647b(C2366r rVar, Context context, String str, String str2) {
        if (m13654a(rVar) && str != null && !"".equals(str)) {
            m13658a(context, rVar, 1, str, str2);
        }
    }

    /* renamed from: a */
    private static void m13656a(Context context, String str, String str2, String str3) {
        C2294bq a = C2304bw.m13350a(f10980a);
        C2304bw.m13354a(context, a, str2, (int) AidConstants.EVENT_REQUEST_STARTED, 20480, "1");
        if (a.f11179e == null) {
            a.f11179e = new C2370t(new C2371u(new C2373w(new C2375y())));
        }
        try {
            C2295br.m13371a(str, C2369s.m13085a(str3), a);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static void m13648b(Context context) {
        C2316ch chVar = new C2316ch(f10981b);
        f10981b = false;
        m13659a(context, chVar, C2223ac.f10959c);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static void m13646c(Context context) {
        WeakReference<AbstractC2318cj> weakReference = f10982c;
        if (weakReference == null || weakReference.get() == null) {
            f10982c = new WeakReference<>(new C2317ci(context, 3600000, "hKey", new C2319ck(context, false)));
        }
        m13659a(context, f10982c.get(), C2223ac.f10960d);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public static void m13645d(Context context) {
        WeakReference<AbstractC2318cj> weakReference = f10983d;
        if (weakReference == null || weakReference.get() == null) {
            f10983d = new WeakReference<>(new C2317ci(context, 3600000, "gKey", new C2319ck(context, false)));
        }
        m13659a(context, f10983d.get(), C2223ac.f10958b);
    }

    /* renamed from: a */
    private static void m13659a(final Context context, final AbstractC2318cj cjVar, final String str) {
        C2226ae.m13665c().submit(new Runnable() { // from class: com.amap.api.b.a.af.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    synchronized (C2229af.class) {
                        C2294bq a = C2304bw.m13350a(C2229af.f10980a);
                        C2304bw.m13354a(context, a, str, (int) AidConstants.EVENT_REQUEST_STARTED, 20480, "1");
                        a.f11180f = cjVar;
                        if (a.f11181g == null) {
                            a.f11181g = new C2309ca(new C2307bz(context, new C2313ce(), new C2371u(new C2373w(new C2375y())), "EImtleSI6IiVzIiwicGxhdGZvcm0iOiJhbmRyb2lkIiwiZGl1IjoiJXMiLCJwa2ciOiIlcyIsIm1vZGVsIjoiJXMiLCJhcHBuYW1lIjoiJXMiLCJhcHB2ZXJzaW9uIjoiJXMiLCJzeXN2ZXJzaW9uIjoiJXMiLA=", C2344j.m13229f(context), C2357m.m13165v(context), C2344j.m13232c(context), Build.MODEL, C2344j.m13233b(context), C2344j.m13231d(context), Build.VERSION.RELEASE));
                        }
                        a.f11182h = 3600000;
                        C2295br.m13373a(a);
                    }
                } catch (Throwable th) {
                    C2226ae.m13664c(th, "lg", "pul");
                }
            }
        });
    }

    /* renamed from: a */
    static C2366r m13657a(Context context, String str) {
        List<C2366r> c = C2223ac.m13679c(context);
        if (c == null) {
            c = new ArrayList();
        }
        if (str == null || "".equals(str)) {
            return null;
        }
        for (C2366r rVar : c) {
            if (C2223ac.m13683a(rVar.m13107f(), str)) {
                return rVar;
            }
        }
        if (str.contains("com.amap.api.col")) {
            try {
                return C2369s.m13094a();
            } catch (C2343i e) {
                e.printStackTrace();
            }
        }
        if (str.contains("com.amap.co") || str.contains("com.amap.opensdk.co") || str.contains("com.amap.location")) {
            try {
                C2366r b = C2369s.m13080b();
                b.m13114a(true);
                return b;
            } catch (C2343i e2) {
                e2.printStackTrace();
            }
        }
        return null;
    }

    /* renamed from: a */
    private static String m13651a(Throwable th) {
        return th.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x010d A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x009e -> B:82:0x0104). Please submit an issue!!! */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static java.lang.String m13650a(java.util.List<com.amap.api.p215b.p216a.C2366r> r8) {
        /*
            Method dump skipped, instructions count: 270
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.p215b.p216a.C2229af.m13650a(java.util.List):java.lang.String");
    }

    /* renamed from: a */
    private static void m13652a(String str) {
        try {
            if (f10985f > 9) {
                f10985f = 0;
            }
            f10984e[f10985f] = str;
            f10985f++;
        } catch (Throwable th) {
            C2226ae.m13664c(th, "alg", "aDa");
        }
    }

    /* renamed from: b */
    private static String m13649b() {
        StringBuilder sb = new StringBuilder();
        try {
            for (int i = f10985f; i < 10 && i <= 9; i++) {
                sb.append(f10984e[i]);
            }
            for (int i2 = 0; i2 < f10985f; i2++) {
                sb.append(f10984e[i2]);
            }
        } catch (Throwable th) {
            C2226ae.m13664c(th, "alg", "gLI");
        }
        return sb.toString();
    }
}
