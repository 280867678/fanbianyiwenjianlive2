package com.tencent.bugly.crashreport.crash;

import android.content.Context;
import com.tencent.bugly.crashreport.common.info.C12213a;
import com.tencent.bugly.crashreport.common.strategy.C12216a;
import com.tencent.bugly.proguard.C12294w;
import com.tencent.bugly.proguard.C12296x;
import com.tencent.bugly.proguard.C12300z;
import java.util.Map;

/* renamed from: com.tencent.bugly.crashreport.crash.d */
/* loaded from: classes5.dex */
public final class C12234d {

    /* renamed from: a */
    private static C12234d f41636a;

    /* renamed from: b */
    private C12216a f41637b;

    /* renamed from: c */
    private C12213a f41638c;

    /* renamed from: d */
    private C12229b f41639d;

    /* renamed from: e */
    private Context f41640e;

    /* renamed from: a */
    static /* synthetic */ void m30825a(C12234d dVar) {
        C12296x.m30571c("[ExtraCrashManager] Trying to notify Bugly agents.", new Object[0]);
        try {
            Class<?> cls = Class.forName("com.tencent.bugly.agent.GameAgent");
            dVar.f41638c.getClass();
            C12300z.m30535a(cls, "sdkPackageName", "com.tencent.bugly", (Object) null);
            C12296x.m30571c("[ExtraCrashManager] Bugly game agent has been notified.", new Object[0]);
        } catch (Throwable unused) {
            C12296x.m30576a("[ExtraCrashManager] no game agent", new Object[0]);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x015a A[Catch: Throwable -> 0x025c, TRY_ENTER, TryCatch #0 {Throwable -> 0x025c, blocks: (B:17:0x0045, B:19:0x004d, B:20:0x0054, B:23:0x0060, B:25:0x0068, B:34:0x00b6, B:36:0x00ba, B:39:0x00c8, B:41:0x00cc, B:47:0x00e0, B:50:0x015a, B:52:0x0161, B:55:0x0166, B:57:0x01f5, B:58:0x01fa, B:60:0x0204, B:62:0x020d, B:63:0x0212, B:65:0x024d), top: B:77:0x0045 }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01f5 A[Catch: Throwable -> 0x025c, TryCatch #0 {Throwable -> 0x025c, blocks: (B:17:0x0045, B:19:0x004d, B:20:0x0054, B:23:0x0060, B:25:0x0068, B:34:0x00b6, B:36:0x00ba, B:39:0x00c8, B:41:0x00cc, B:47:0x00e0, B:50:0x015a, B:52:0x0161, B:55:0x0166, B:57:0x01f5, B:58:0x01fa, B:60:0x0204, B:62:0x020d, B:63:0x0212, B:65:0x024d), top: B:77:0x0045 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0204 A[Catch: Throwable -> 0x025c, TryCatch #0 {Throwable -> 0x025c, blocks: (B:17:0x0045, B:19:0x004d, B:20:0x0054, B:23:0x0060, B:25:0x0068, B:34:0x00b6, B:36:0x00ba, B:39:0x00c8, B:41:0x00cc, B:47:0x00e0, B:50:0x015a, B:52:0x0161, B:55:0x0166, B:57:0x01f5, B:58:0x01fa, B:60:0x0204, B:62:0x020d, B:63:0x0212, B:65:0x024d), top: B:77:0x0045 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x020d A[Catch: Throwable -> 0x025c, TryCatch #0 {Throwable -> 0x025c, blocks: (B:17:0x0045, B:19:0x004d, B:20:0x0054, B:23:0x0060, B:25:0x0068, B:34:0x00b6, B:36:0x00ba, B:39:0x00c8, B:41:0x00cc, B:47:0x00e0, B:50:0x015a, B:52:0x0161, B:55:0x0166, B:57:0x01f5, B:58:0x01fa, B:60:0x0204, B:62:0x020d, B:63:0x0212, B:65:0x024d), top: B:77:0x0045 }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x024d A[Catch: Throwable -> 0x025c, TRY_LEAVE, TryCatch #0 {Throwable -> 0x025c, blocks: (B:17:0x0045, B:19:0x004d, B:20:0x0054, B:23:0x0060, B:25:0x0068, B:34:0x00b6, B:36:0x00ba, B:39:0x00c8, B:41:0x00cc, B:47:0x00e0, B:50:0x015a, B:52:0x0161, B:55:0x0166, B:57:0x01f5, B:58:0x01fa, B:60:0x0204, B:62:0x020d, B:63:0x0212, B:65:0x024d), top: B:77:0x0045 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static /* synthetic */ void m30824a(com.tencent.bugly.crashreport.crash.C12234d r16, java.lang.Thread r17, int r18, java.lang.String r19, java.lang.String r20, java.lang.String r21, java.util.Map r22) {
        /*
            Method dump skipped, instructions count: 626
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.bugly.crashreport.crash.C12234d.m30824a(com.tencent.bugly.crashreport.crash.d, java.lang.Thread, int, java.lang.String, java.lang.String, java.lang.String, java.util.Map):void");
    }

    private C12234d(Context context) {
        C12231c a = C12231c.m30856a();
        if (a != null) {
            this.f41637b = C12216a.m30917a();
            this.f41638c = C12213a.m30993a(context);
            this.f41639d = a.f41618p;
            this.f41640e = context;
            C12294w.m30584a().m30583a(new Runnable() { // from class: com.tencent.bugly.crashreport.crash.d.1
                @Override // java.lang.Runnable
                public final void run() {
                    C12234d.m30825a(C12234d.this);
                }
            });
        }
    }

    /* renamed from: a */
    public static C12234d m30826a(Context context) {
        if (f41636a == null) {
            f41636a = new C12234d(context);
        }
        return f41636a;
    }

    /* renamed from: a */
    public static void m30823a(final Thread thread, final int i, final String str, final String str2, final String str3, final Map<String, String> map) {
        C12294w.m30584a().m30583a(new Runnable() { // from class: com.tencent.bugly.crashreport.crash.d.2
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    if (C12234d.f41636a == null) {
                        C12296x.m30569e("[ExtraCrashManager] Extra crash manager has not been initialized.", new Object[0]);
                    } else {
                        C12234d.m30824a(C12234d.f41636a, thread, i, str, str2, str3, map);
                    }
                } catch (Throwable th) {
                    if (!C12296x.m30572b(th)) {
                        th.printStackTrace();
                    }
                    C12296x.m30569e("[ExtraCrashManager] Crash error %s %s %s", str, str2, str3);
                }
            }
        });
    }
}
