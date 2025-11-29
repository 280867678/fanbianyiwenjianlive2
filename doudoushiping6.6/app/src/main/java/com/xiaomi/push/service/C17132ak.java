package com.xiaomi.push.service;

import android.content.SharedPreferences;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import com.xiaomi.push.C16842c;
import com.xiaomi.push.C16873cz;
import com.xiaomi.push.C16876da;
import com.xiaomi.push.C16971fu;
import com.xiaomi.push.C17000go;
import com.xiaomi.push.C17076je;
import com.xiaomi.push.C17095q;
import java.io.BufferedOutputStream;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.xiaomi.push.service.ak */
/* loaded from: classes5.dex */
public class C17132ak {

    /* renamed from: a */
    private static String f54586a;

    /* renamed from: e */
    private static C17132ak f54587e = new C17132ak();

    /* renamed from: b */
    private List<AbstractC17133a> f54588b = new ArrayList();

    /* renamed from: c */
    private C16873cz.C16874a f54589c;

    /* renamed from: d */
    private C17095q.AbstractC17097b f54590d;

    /* renamed from: com.xiaomi.push.service.ak$a */
    /* loaded from: classes5.dex */
    public static abstract class AbstractC17133a {
        /* renamed from: a */
        public void mo19436a(C16873cz.C16874a aVar) {
        }

        /* renamed from: a */
        public void mo19435a(C16876da.C16878b bVar) {
        }
    }

    private C17132ak() {
    }

    /* renamed from: a */
    public static C17132ak m19452a() {
        return f54587e;
    }

    /* renamed from: e */
    public static synchronized String m19441e() {
        String str;
        synchronized (C17132ak.class) {
            if (f54586a == null) {
                SharedPreferences sharedPreferences = C17076je.m19649a().getSharedPreferences("XMPushServiceConfig", 0);
                f54586a = sharedPreferences.getString("DeviceUUID", null);
                if (f54586a == null) {
                    f54586a = C17000go.m20374a(C17076je.m19649a(), false);
                    if (f54586a != null) {
                        sharedPreferences.edit().putString("DeviceUUID", f54586a).commit();
                    }
                }
            }
            str = f54586a;
        }
        return str;
    }

    /* renamed from: f */
    private void m19440f() {
        if (this.f54589c == null) {
            m19438h();
        }
    }

    /* renamed from: g */
    private void m19439g() {
        if (this.f54590d == null) {
            this.f54590d = new C17134al(this);
            C16971fu.m20483a(this.f54590d);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m19438h() {
        /*
            r4 = this;
            r0 = 0
            android.content.Context r1 = com.xiaomi.push.C17076je.m19649a()     // Catch: java.lang.Throwable -> L29 java.lang.Exception -> L2b
            java.lang.String r2 = "XMCloudCfg"
            java.io.FileInputStream r1 = r1.openFileInput(r2)     // Catch: java.lang.Throwable -> L29 java.lang.Exception -> L2b
            java.io.BufferedInputStream r2 = new java.io.BufferedInputStream     // Catch: java.lang.Throwable -> L29 java.lang.Exception -> L2b
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L29 java.lang.Exception -> L2b
            com.xiaomi.push.af r0 = com.xiaomi.push.C16783af.m21439a(r2)     // Catch: java.lang.Throwable -> L21 java.lang.Exception -> L25
            com.xiaomi.push.cz$a r0 = com.xiaomi.push.C16873cz.C16874a.m21066b(r0)     // Catch: java.lang.Throwable -> L21 java.lang.Exception -> L25
            r4.f54589c = r0     // Catch: java.lang.Throwable -> L21 java.lang.Exception -> L25
            r2.close()     // Catch: java.lang.Throwable -> L21 java.lang.Exception -> L25
            com.xiaomi.push.C17083jk.m19626a(r2)
            goto L47
        L21:
            r0 = move-exception
            r1 = r0
            r0 = r2
            goto L53
        L25:
            r0 = move-exception
            r1 = r0
            r0 = r2
            goto L2c
        L29:
            r1 = move-exception
            goto L53
        L2b:
            r1 = move-exception
        L2c:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L29
            r2.<init>()     // Catch: java.lang.Throwable -> L29
            java.lang.String r3 = "load config failure: "
            r2.append(r3)     // Catch: java.lang.Throwable -> L29
            java.lang.String r1 = r1.getMessage()     // Catch: java.lang.Throwable -> L29
            r2.append(r1)     // Catch: java.lang.Throwable -> L29
            java.lang.String r1 = r2.toString()     // Catch: java.lang.Throwable -> L29
            com.xiaomi.p442a.p443a.p444a.AbstractC16662c.m22023a(r1)     // Catch: java.lang.Throwable -> L29
            com.xiaomi.push.C17083jk.m19626a(r0)
        L47:
            com.xiaomi.push.cz$a r0 = r4.f54589c
            if (r0 != 0) goto L52
            com.xiaomi.push.cz$a r0 = new com.xiaomi.push.cz$a
            r0.<init>()
            r4.f54589c = r0
        L52:
            return
        L53:
            com.xiaomi.push.C17083jk.m19626a(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.service.C17132ak.m19438h():void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public void m19437i() {
        try {
            if (this.f54589c != null) {
                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(C17076je.m19649a().openFileOutput("XMCloudCfg", 0));
                C16842c a = C16842c.m21197a(bufferedOutputStream);
                this.f54589c.mo20848a(a);
                a.m21209a();
                bufferedOutputStream.close();
            }
        } catch (Exception e) {
            AbstractC16662c.m22023a("save config failure: " + e.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m19451a(C16876da.C16878b bVar) {
        AbstractC17133a[] aVarArr;
        if (bVar.m21002f() && bVar.m21003e() > m19444c()) {
            m19439g();
        }
        synchronized (this) {
            aVarArr = (AbstractC17133a[]) this.f54588b.toArray(new AbstractC17133a[this.f54588b.size()]);
        }
        for (AbstractC17133a aVar : aVarArr) {
            aVar.mo19435a(bVar);
        }
    }

    /* renamed from: a */
    public synchronized void m19450a(AbstractC17133a aVar) {
        this.f54588b.add(aVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public synchronized void m19446b() {
        this.f54588b.clear();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public int m19444c() {
        m19440f();
        C16873cz.C16874a aVar = this.f54589c;
        if (aVar != null) {
            return aVar.m21074a();
        }
        return 0;
    }

    /* renamed from: d */
    public C16873cz.C16874a m19442d() {
        m19440f();
        return this.f54589c;
    }
}
