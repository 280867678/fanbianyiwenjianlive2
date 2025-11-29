package com.xiaomi.push.service;

import android.content.SharedPreferences;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import com.xiaomi.push.C6307al;
import com.xiaomi.push.C6361c;
import com.xiaomi.push.C6420dt;
import com.xiaomi.push.C6422du;
import com.xiaomi.push.C6521go;
import com.xiaomi.push.C6565i;
import com.xiaomi.push.C6749t;
import java.io.BufferedOutputStream;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.xiaomi.push.service.bi */
/* loaded from: classes2.dex */
public class C6693bi {

    /* renamed from: a */
    private static C6693bi f25987a = new C6693bi();

    /* renamed from: a */
    private static String f25988a;

    /* renamed from: a */
    private C6307al.AbstractC6309b f25989a;

    /* renamed from: a */
    private C6420dt.C6421a f25990a;

    /* renamed from: a */
    private List<AbstractC6694a> f25991a = new ArrayList();

    /* renamed from: com.xiaomi.push.service.bi$a */
    /* loaded from: classes2.dex */
    public static abstract class AbstractC6694a {
        /* renamed from: a */
        public void mo582a(C6420dt.C6421a aVar) {
        }

        /* renamed from: a */
        public void mo581a(C6422du.C6424b bVar) {
        }
    }

    private C6693bi() {
    }

    /* renamed from: a */
    public static C6693bi m596a() {
        return f25987a;
    }

    /* renamed from: a */
    public static synchronized String m595a() {
        String str;
        synchronized (C6693bi.class) {
            if (f25988a == null) {
                SharedPreferences sharedPreferences = C6749t.m423a().getSharedPreferences("XMPushServiceConfig", 0);
                f25988a = sharedPreferences.getString("DeviceUUID", null);
                if (f25988a == null) {
                    f25988a = C6565i.m1360a(C6749t.m423a(), false);
                    if (f25988a != null) {
                        sharedPreferences.edit().putString("DeviceUUID", f25988a).commit();
                    }
                }
            }
            str = f25988a;
        }
        return str;
    }

    /* renamed from: b */
    private void m586b() {
        if (this.f25990a == null) {
            m584d();
        }
    }

    /* renamed from: c */
    private void m585c() {
        if (this.f25989a == null) {
            this.f25989a = new C6695bj(this);
            C6521go.m1723a(this.f25989a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m584d() {
        /*
            r4 = this;
            r0 = 0
            android.content.Context r1 = com.xiaomi.push.C6749t.m423a()     // Catch: all -> 0x0029, Exception -> 0x002b
            java.lang.String r2 = "XMCloudCfg"
            java.io.FileInputStream r1 = r1.openFileInput(r2)     // Catch: all -> 0x0029, Exception -> 0x002b
            java.io.BufferedInputStream r2 = new java.io.BufferedInputStream     // Catch: all -> 0x0029, Exception -> 0x002b
            r2.<init>(r1)     // Catch: all -> 0x0029, Exception -> 0x002b
            com.xiaomi.push.b r0 = com.xiaomi.push.C6330b.m2601a(r2)     // Catch: all -> 0x0021, Exception -> 0x0025
            com.xiaomi.push.dt$a r0 = com.xiaomi.push.C6420dt.C6421a.m2240b(r0)     // Catch: all -> 0x0021, Exception -> 0x0025
            r4.f25990a = r0     // Catch: all -> 0x0021, Exception -> 0x0025
            r2.close()     // Catch: all -> 0x0021, Exception -> 0x0025
            com.xiaomi.push.C6754y.m407a(r2)
            goto L_0x0047
        L_0x0021:
            r0 = move-exception
            r1 = r0
            r0 = r2
            goto L_0x0053
        L_0x0025:
            r0 = move-exception
            r1 = r0
            r0 = r2
            goto L_0x002c
        L_0x0029:
            r1 = move-exception
            goto L_0x0053
        L_0x002b:
            r1 = move-exception
        L_0x002c:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: all -> 0x0029
            r2.<init>()     // Catch: all -> 0x0029
            java.lang.String r3 = "load config failure: "
            r2.append(r3)     // Catch: all -> 0x0029
            java.lang.String r1 = r1.getMessage()     // Catch: all -> 0x0029
            r2.append(r1)     // Catch: all -> 0x0029
            java.lang.String r1 = r2.toString()     // Catch: all -> 0x0029
            com.xiaomi.p446a.p447a.p448a.AbstractC6188c.m3173a(r1)     // Catch: all -> 0x0029
            com.xiaomi.push.C6754y.m407a(r0)
        L_0x0047:
            com.xiaomi.push.dt$a r0 = r4.f25990a
            if (r0 != 0) goto L_0x0052
            com.xiaomi.push.dt$a r0 = new com.xiaomi.push.dt$a
            r0.<init>()
            r4.f25990a = r0
        L_0x0052:
            return
        L_0x0053:
            com.xiaomi.push.C6754y.m407a(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.service.C6693bi.m584d():void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m583e() {
        try {
            if (this.f25990a != null) {
                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(C6749t.m423a().openFileOutput("XMCloudCfg", 0));
                C6361c a = C6361c.m2454a(bufferedOutputStream);
                this.f25990a.mo2084a(a);
                a.m2476a();
                bufferedOutputStream.close();
            }
        } catch (Exception e) {
            AbstractC6188c.m3173a("save config failure: " + e.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public int m598a() {
        m586b();
        C6420dt.C6421a aVar = this.f25990a;
        if (aVar != null) {
            return aVar.m2238c();
        }
        return 0;
    }

    /* renamed from: a */
    public C6420dt.C6421a m597a() {
        m586b();
        return this.f25990a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public synchronized void m594a() {
        this.f25991a.clear();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m593a(C6422du.C6424b bVar) {
        AbstractC6694a[] aVarArr;
        if (bVar.m2195d() && bVar.m2196d() > m598a()) {
            m585c();
        }
        synchronized (this) {
            aVarArr = (AbstractC6694a[]) this.f25991a.toArray(new AbstractC6694a[this.f25991a.size()]);
        }
        for (AbstractC6694a aVar : aVarArr) {
            aVar.mo581a(bVar);
        }
    }

    /* renamed from: a */
    public synchronized void m592a(AbstractC6694a aVar) {
        this.f25991a.add(aVar);
    }
}
