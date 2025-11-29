package com.huawei.updatesdk.service.otaupdate;

import android.content.Context;
import android.os.AsyncTask;
import android.text.TextUtils;
import android.util.Log;
import cn.jiguang.internal.JConstants;
import com.huawei.updatesdk.service.p370a.C3523a;
import com.huawei.updatesdk.service.p377f.C3554c;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/* renamed from: com.huawei.updatesdk.service.otaupdate.j */
/* loaded from: classes.dex */
public class C3594j {

    /* renamed from: a */
    private static C3594j f16686a = new C3594j();

    /* renamed from: b */
    private String f16687b;

    /* renamed from: c */
    private String f16688c;

    /* renamed from: d */
    private String f16689d = null;

    /* renamed from: com.huawei.updatesdk.service.otaupdate.j$a */
    /* loaded from: classes.dex */
    private static class AsyncTaskC3596a extends AsyncTask<Void, Void, String> {
        private AsyncTaskC3596a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX WARN: Removed duplicated region for block: B:35:0x0066 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:40:? A[RETURN, SYNTHETIC] */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.lang.String doInBackground(java.lang.Void... r8) {
            /*
                r7 = this;
                java.lang.String r8 = "content://com.huawei.appmarket.commondata/item/1"
                android.net.Uri r1 = android.net.Uri.parse(r8)
                r8 = 0
                com.huawei.updatesdk.a.b.a.a r0 = com.huawei.updatesdk.p353a.p363b.p364a.C3504a.m7692a()     // Catch: all -> 0x0079, Exception -> 0x007e
                android.content.Context r0 = r0.m7690b()     // Catch: all -> 0x0079, Exception -> 0x007e
                android.content.ContentResolver r0 = r0.getContentResolver()     // Catch: all -> 0x0079, Exception -> 0x007e
                r2 = 0
                r3 = 0
                r4 = 0
                r5 = 0
                android.database.Cursor r0 = r0.query(r1, r2, r3, r4, r5)     // Catch: all -> 0x0079, Exception -> 0x007e
                if (r0 == 0) goto L_0x005d
                boolean r1 = r0.moveToFirst()     // Catch: all -> 0x0072, Exception -> 0x0074
                if (r1 == 0) goto L_0x005d
                java.lang.String r1 = "homecountry"
                int r1 = r0.getColumnIndex(r1)     // Catch: all -> 0x0072, Exception -> 0x0074
                java.lang.String r8 = r0.getString(r1)     // Catch: all -> 0x0072, Exception -> 0x0074
                com.huawei.updatesdk.service.otaupdate.j r1 = com.huawei.updatesdk.service.otaupdate.C3594j.m7339a()     // Catch: all -> 0x0072, Exception -> 0x0074
                r1.m7335b(r8)     // Catch: all -> 0x0072, Exception -> 0x0074
                com.huawei.updatesdk.service.a.a r1 = com.huawei.updatesdk.service.p370a.C3523a.m7603a()     // Catch: all -> 0x0072, Exception -> 0x0074
                long r2 = java.lang.System.currentTimeMillis()     // Catch: all -> 0x0072, Exception -> 0x0074
                r1.m7602a(r2)     // Catch: all -> 0x0072, Exception -> 0x0074
                com.huawei.updatesdk.service.a.a r1 = com.huawei.updatesdk.service.p370a.C3523a.m7603a()     // Catch: all -> 0x0072, Exception -> 0x0074
                r1.m7598b(r8)     // Catch: all -> 0x0072, Exception -> 0x0074
                java.lang.String r1 = "ServiceZoneUtil"
                java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: all -> 0x0072, Exception -> 0x0074
                r2.<init>()     // Catch: all -> 0x0072, Exception -> 0x0074
                java.lang.String r3 = "AccountZoneFromHiApp = "
                r2.append(r3)     // Catch: all -> 0x0072, Exception -> 0x0074
                r2.append(r8)     // Catch: all -> 0x0072, Exception -> 0x0074
                java.lang.String r2 = r2.toString()     // Catch: all -> 0x0072, Exception -> 0x0074
                android.util.Log.i(r1, r2)     // Catch: all -> 0x0072, Exception -> 0x0074
                goto L_0x0064
            L_0x005d:
                java.lang.String r1 = "ServiceZoneUtil"
                java.lang.String r2 = "cursor == null: "
                android.util.Log.e(r1, r2)     // Catch: all -> 0x0072, Exception -> 0x0074
            L_0x0064:
                if (r0 == 0) goto L_0x00a8
                r0.close()     // Catch: Exception -> 0x006a
                goto L_0x00a8
            L_0x006a:
                java.lang.String r0 = "ServiceZoneUtil"
                java.lang.String r1 = "cursor Execption"
                com.huawei.updatesdk.p353a.p354a.p356b.p357a.p358a.C3484a.m7777d(r0, r1)
                goto L_0x00a8
            L_0x0072:
                r8 = move-exception
                goto L_0x00a9
            L_0x0074:
                r1 = move-exception
                r6 = r0
                r0 = r8
                r8 = r6
                goto L_0x0080
            L_0x0079:
                r0 = move-exception
                r6 = r0
                r0 = r8
                r8 = r6
                goto L_0x00a9
            L_0x007e:
                r1 = move-exception
                r0 = r8
            L_0x0080:
                java.lang.String r2 = "ServiceZoneUtil"
                java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: all -> 0x0079
                r3.<init>()     // Catch: all -> 0x0079
                java.lang.String r4 = "close cursor error: "
                r3.append(r4)     // Catch: all -> 0x0079
                java.lang.String r1 = r1.toString()     // Catch: all -> 0x0079
                r3.append(r1)     // Catch: all -> 0x0079
                java.lang.String r1 = r3.toString()     // Catch: all -> 0x0079
                android.util.Log.e(r2, r1)     // Catch: all -> 0x0079
                if (r8 == 0) goto L_0x00a7
                r8.close()     // Catch: Exception -> 0x00a0
                goto L_0x00a7
            L_0x00a0:
                java.lang.String r8 = "ServiceZoneUtil"
                java.lang.String r1 = "cursor Execption"
                com.huawei.updatesdk.p353a.p354a.p356b.p357a.p358a.C3484a.m7777d(r8, r1)
            L_0x00a7:
                r8 = r0
            L_0x00a8:
                return r8
            L_0x00a9:
                if (r0 == 0) goto L_0x00b6
                r0.close()     // Catch: Exception -> 0x00af
                goto L_0x00b6
            L_0x00af:
                java.lang.String r0 = "ServiceZoneUtil"
                java.lang.String r1 = "cursor Execption"
                com.huawei.updatesdk.p353a.p354a.p356b.p357a.p358a.C3484a.m7777d(r0, r1)
            L_0x00b6:
                throw r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.huawei.updatesdk.service.otaupdate.C3594j.AsyncTaskC3596a.doInBackground(java.lang.Void[]):java.lang.String");
        }
    }

    private C3594j() {
    }

    /* renamed from: a */
    public static C3594j m7339a() {
        return f16686a;
    }

    /* renamed from: a */
    public void m7338a(Context context) {
        this.f16688c = null;
        if (C3554c.m7464b(context)) {
            if (Math.abs(System.currentTimeMillis() - C3523a.m7603a().m7597c()) < JConstants.DAY) {
                m7339a().m7335b(C3523a.m7603a().m7595d());
                return;
            }
            AsyncTaskC3596a aVar = new AsyncTaskC3596a();
            aVar.executeOnExecutor(Executors.newSingleThreadExecutor(), new Void[0]);
            try {
                aVar.get(1000L, TimeUnit.MILLISECONDS);
            } catch (Exception e) {
                aVar.cancel(true);
                Log.e("ServiceZoneUtil", "init AccountZone error: " + e.toString());
            }
        }
    }

    /* renamed from: a */
    public void m7337a(String str) {
        this.f16687b = str;
    }

    /* renamed from: b */
    public String m7336b() {
        return this.f16689d;
    }

    /* renamed from: b */
    public void m7335b(String str) {
        this.f16688c = str;
    }

    /* renamed from: c */
    public String m7334c() {
        return !TextUtils.isEmpty(this.f16687b) ? this.f16687b : this.f16688c;
    }

    /* renamed from: c */
    public void m7333c(String str) {
        this.f16689d = str;
    }

    /* renamed from: d */
    public boolean m7332d() {
        String str = this.f16687b;
        if (str != null) {
            return str.equals(this.f16688c);
        }
        return true;
    }
}
