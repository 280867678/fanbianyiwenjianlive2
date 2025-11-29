package com.p232b;

import android.content.Context;
import android.os.Build;
import com.p416ut.device.AidConstants;
import com.tencent.qcloud.core.util.IOUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* compiled from: ErrorLogManager.java */
/* renamed from: com.b.l */
/* loaded from: classes.dex */
public class C2667l {

    /* renamed from: a */
    private static WeakReference<C2549au> f13295a = null;

    /* renamed from: b */
    private static boolean f13296b = true;

    /* renamed from: c */
    private static WeakReference<AbstractC2576bp> f13297c;

    /* renamed from: d */
    private static WeakReference<AbstractC2576bp> f13298d;

    /* renamed from: e */
    private static String[] f13299e = new String[10];

    /* renamed from: f */
    private static int f13300f = 0;

    /* renamed from: g */
    private static boolean f13301g = false;

    /* renamed from: h */
    private static int f13302h = 0;

    /* renamed from: i */
    private static C2651dn f13303i;

    /* renamed from: a */
    private static C2651dn m11665a(Context context, String str) {
        List<C2651dn> c = C2661i.m11685c(context);
        if (c == null) {
            c = new ArrayList();
        }
        if (str != null && !"".equals(str)) {
            for (C2651dn dnVar : c) {
                if (C2661i.m11689a(dnVar.m11745f(), str)) {
                    return dnVar;
                }
            }
            if (str.contains("com.amap.api.col")) {
                try {
                    return C2653do.m11719b();
                } catch (C2626dc e) {
                    e.printStackTrace();
                }
            }
            if (str.contains("com.amap.co") || str.contains("com.amap.opensdk.co") || str.contains("com.amap.location")) {
                try {
                    C2651dn c2 = C2653do.m11715c();
                    c2.m11752a(true);
                    return c2;
                } catch (C2626dc e2) {
                    e2.printStackTrace();
                }
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:82:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0125 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x00b6 -> B:100:0x011c). Please submit an issue!!! */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String m11661a(java.util.List<com.p232b.C2651dn> r10) {
        /*
            Method dump skipped, instructions count: 294
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p232b.C2667l.m11661a(java.util.List):java.lang.String");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m11668a(Context context) {
        String a;
        C2651dn dnVar;
        List<C2651dn> c = C2661i.m11685c(context);
        if (c != null && c.size() != 0 && (a = m11661a(c)) != null && !"".equals(a) && (dnVar = f13303i) != null) {
            m11666a(context, dnVar, 2, "ANR", a);
        }
    }

    /* renamed from: a */
    private static void m11667a(final Context context, final AbstractC2576bp bpVar, final String str) {
        C2664k.m11670d().submit(new Runnable() { // from class: com.b.l.1
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    synchronized (C2667l.class) {
                        C2549au a = C2563bb.m12416a(C2667l.f13295a);
                        C2563bb.m12419a(context, a, str, AidConstants.EVENT_REQUEST_STARTED, 20480, "1");
                        a.f12523f = bpVar;
                        if (a.f12524g == null) {
                            a.f12524g = new C2567bg(new C2566bf(context, new C2571bk(), new C2656dr(new C2590c(new C2657e())), "EImtleSI6IiVzIiwicGxhdGZvcm0iOiJhbmRyb2lkIiwiZGl1IjoiJXMiLCJwa2ciOiIlcyIsIm1vZGVsIjoiJXMiLCJhcHBuYW1lIjoiJXMiLCJhcHB2ZXJzaW9uIjoiJXMiLCJzeXN2ZXJzaW9uIjoiJXMiLA=", C2627dd.m11852f(context), C2641dh.m11799v(context), C2627dd.m11855c(context), Build.MODEL, C2627dd.m11857b(context), C2627dd.m11854d(context), Build.VERSION.RELEASE));
                        }
                        a.f12525h = 3600000;
                        C2550av.m12439a(a);
                    }
                } catch (Throwable th) {
                    C2664k.m11672b(th, "lg", "pul");
                }
            }
        });
    }

    /* renamed from: a */
    private static void m11666a(Context context, C2651dn dnVar, int i, String str, String str2) {
        String str3;
        String a = C2653do.m11732a(System.currentTimeMillis());
        String a2 = C2563bb.m12418a(context, dnVar);
        C2627dd.m11860a(context);
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(a2);
        stringBuffer.append(",\"timestamp\":\"");
        stringBuffer.append(a);
        stringBuffer.append("\",\"et\":\"");
        stringBuffer.append(i);
        stringBuffer.append("\",\"classname\":\"");
        stringBuffer.append(str);
        stringBuffer.append("\",");
        stringBuffer.append("\"detail\":\"");
        stringBuffer.append(str2);
        stringBuffer.append("\"");
        String stringBuffer2 = stringBuffer.toString();
        if (stringBuffer2 != null && !"".equals(stringBuffer2)) {
            String c = C2647dk.m11767c(str2);
            if (i == 1) {
                str3 = C2661i.f13273b;
            } else if (i == 2) {
                str3 = C2661i.f13275d;
            } else if (i == 0) {
                str3 = C2661i.f13274c;
            } else {
                return;
            }
            C2549au a3 = C2563bb.m12416a(f13295a);
            C2563bb.m12419a(context, a3, str3, AidConstants.EVENT_REQUEST_STARTED, 20480, "1");
            if (a3.f12522e == null) {
                a3.f12522e = new C2655dq(new C2656dr(new C2590c(new C2657e())));
            }
            try {
                C2550av.m12437a(c, C2653do.m11724a(stringBuffer2), a3);
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: a */
    public static void m11664a(Context context, Throwable th, int i, String str, String str2) {
        String a = C2653do.m11723a(th);
        C2651dn a2 = m11665a(context, a);
        if (m11663a(a2)) {
            String replaceAll = a.replaceAll(IOUtils.LINE_SEPARATOR_UNIX, "<br/>");
            String th2 = th.toString();
            if (th2 != null && !"".equals(th2)) {
                StringBuilder sb = new StringBuilder();
                if (str != null) {
                    sb.append("class:");
                    sb.append(str);
                }
                if (str2 != null) {
                    sb.append(" method:");
                    sb.append(str2);
                    sb.append("$<br/>");
                }
                sb.append(replaceAll);
                m11666a(context, a2, i, th2, sb.toString());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m11662a(C2651dn dnVar, Context context, String str, String str2) {
        if (m11663a(dnVar) && str != null && !"".equals(str)) {
            m11666a(context, dnVar, 0, str, str2);
        }
    }

    /* renamed from: a */
    private static boolean m11663a(C2651dn dnVar) {
        return dnVar != null && dnVar.m11746e();
    }

    /* renamed from: b */
    private static String m11660b() {
        StringBuilder sb = new StringBuilder();
        try {
            for (int i = f13300f; i < 10 && i <= 9; i++) {
                sb.append(f13299e[i]);
            }
            for (int i2 = 0; i2 < f13300f; i2++) {
                sb.append(f13299e[i2]);
            }
        } catch (Throwable th) {
            C2664k.m11672b(th, "alg", "gLI");
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static void m11659b(Context context) {
        C2574bn bnVar = new C2574bn(f13296b);
        f13296b = false;
        m11667a(context, bnVar, C2661i.f13274c);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static void m11658b(C2651dn dnVar, Context context, String str, String str2) {
        if (m11663a(dnVar) && str != null && !"".equals(str)) {
            m11666a(context, dnVar, 1, str, str2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static void m11657c(Context context) {
        WeakReference<AbstractC2576bp> weakReference = f13297c;
        if (weakReference == null || weakReference.get() == null) {
            f13297c = new WeakReference<>(new C2575bo(context, 3600000, "hKey", new C2577bq(context)));
        }
        m11667a(context, f13297c.get(), C2661i.f13275d);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public static void m11656d(Context context) {
        WeakReference<AbstractC2576bp> weakReference = f13298d;
        if (weakReference == null || weakReference.get() == null) {
            f13298d = new WeakReference<>(new C2575bo(context, 3600000, "gKey", new C2577bq(context)));
        }
        m11667a(context, f13298d.get(), C2661i.f13273b);
    }
}
