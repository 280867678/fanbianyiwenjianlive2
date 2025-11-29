package com.huawei.updatesdk.service.otaupdate;

import android.content.Context;
import android.os.AsyncTask;
import android.util.Log;
import com.huawei.updatesdk.service.p377f.C3554c;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/* renamed from: com.huawei.updatesdk.service.otaupdate.e */
/* loaded from: classes.dex */
public class C3585e {

    /* renamed from: com.huawei.updatesdk.service.otaupdate.e$a */
    /* loaded from: classes.dex */
    public interface AbstractC3586a {
        /* renamed from: a */
        void mo7371a(Boolean bool);
    }

    /* renamed from: com.huawei.updatesdk.service.otaupdate.e$b */
    /* loaded from: classes.dex */
    private static class AsyncTaskC3587b extends AsyncTask<Void, Void, Boolean> {

        /* renamed from: a */
        AbstractC3586a f16671a;

        public AsyncTaskC3587b(AbstractC3586a aVar) {
            this.f16671a = aVar;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x0069, code lost:
            if (r10 != null) goto L_0x006b;
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x006b, code lost:
            r10.close();
         */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x006f, code lost:
            com.huawei.updatesdk.p353a.p354a.p356b.p357a.p358a.C3484a.m7777d("AutoUpdateUtil", "cursor Execption");
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x0094, code lost:
            if (0 == 0) goto L_0x0097;
         */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.lang.Boolean doInBackground(java.lang.Void... r10) {
            /*
                r9 = this;
                r10 = 0
                r0 = 0
                com.huawei.updatesdk.a.b.a.a r1 = com.huawei.updatesdk.p353a.p363b.p364a.C3504a.m7692a()     // Catch: all -> 0x0077, Exception -> 0x0079
                android.content.Context r1 = r1.m7690b()     // Catch: all -> 0x0077, Exception -> 0x0079
                java.lang.String r2 = "content://com.huawei.appmarket.commondata/item/4"
                android.net.Uri r4 = android.net.Uri.parse(r2)     // Catch: all -> 0x0077, Exception -> 0x0079
                android.content.ContentResolver r3 = r1.getContentResolver()     // Catch: all -> 0x0077, Exception -> 0x0079
                r5 = 0
                r6 = 0
                r7 = 0
                r8 = 0
                android.database.Cursor r10 = r3.query(r4, r5, r6, r7, r8)     // Catch: all -> 0x0077, Exception -> 0x0079
                if (r10 == 0) goto L_0x0062
                boolean r1 = r10.moveToFirst()     // Catch: all -> 0x0077, Exception -> 0x0079
                if (r1 == 0) goto L_0x0062
                java.lang.String r1 = "isagree"
                int r1 = r10.getColumnIndex(r1)     // Catch: all -> 0x0077, Exception -> 0x0079
                java.lang.String r1 = r10.getString(r1)     // Catch: all -> 0x0077, Exception -> 0x0079
                java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)     // Catch: all -> 0x0077, Exception -> 0x0079
                boolean r1 = r1.booleanValue()     // Catch: all -> 0x0077, Exception -> 0x0079
                java.lang.String r2 = "isopenautoupdate"
                int r2 = r10.getColumnIndex(r2)     // Catch: all -> 0x0077, Exception -> 0x0079
                java.lang.String r2 = r10.getString(r2)     // Catch: all -> 0x0077, Exception -> 0x0079
                java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)     // Catch: all -> 0x0077, Exception -> 0x0079
                boolean r2 = r2.booleanValue()     // Catch: all -> 0x0077, Exception -> 0x0079
                java.lang.String r3 = "isneverreminder"
                int r3 = r10.getColumnIndex(r3)     // Catch: all -> 0x0077, Exception -> 0x0079
                java.lang.String r3 = r10.getString(r3)     // Catch: all -> 0x0077, Exception -> 0x0079
                java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)     // Catch: all -> 0x0077, Exception -> 0x0079
                boolean r3 = r3.booleanValue()     // Catch: all -> 0x0077, Exception -> 0x0079
                if (r1 == 0) goto L_0x0069
                if (r2 != 0) goto L_0x0069
                if (r3 != 0) goto L_0x0069
                r0 = 1
                goto L_0x0069
            L_0x0062:
                java.lang.String r1 = "AutoUpdateUtil"
                java.lang.String r2 = "cursor == null"
                android.util.Log.e(r1, r2)     // Catch: all -> 0x0077, Exception -> 0x0079
            L_0x0069:
                if (r10 == 0) goto L_0x0097
            L_0x006b:
                r10.close()     // Catch: Exception -> 0x006f
                goto L_0x0097
            L_0x006f:
                java.lang.String r10 = "AutoUpdateUtil"
                java.lang.String r1 = "cursor Execption"
                com.huawei.updatesdk.p353a.p354a.p356b.p357a.p358a.C3484a.m7777d(r10, r1)
                goto L_0x0097
            L_0x0077:
                r0 = move-exception
                goto L_0x009c
            L_0x0079:
                r1 = move-exception
                java.lang.String r2 = "AutoUpdateUtil"
                java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: all -> 0x0077
                r3.<init>()     // Catch: all -> 0x0077
                java.lang.String r4 = "close cursor error: "
                r3.append(r4)     // Catch: all -> 0x0077
                java.lang.String r1 = r1.toString()     // Catch: all -> 0x0077
                r3.append(r1)     // Catch: all -> 0x0077
                java.lang.String r1 = r3.toString()     // Catch: all -> 0x0077
                android.util.Log.e(r2, r1)     // Catch: all -> 0x0077
                if (r10 == 0) goto L_0x0097
                goto L_0x006b
            L_0x0097:
                java.lang.Boolean r10 = java.lang.Boolean.valueOf(r0)
                return r10
            L_0x009c:
                if (r10 == 0) goto L_0x00a9
                r10.close()     // Catch: Exception -> 0x00a2
                goto L_0x00a9
            L_0x00a2:
                java.lang.String r10 = "AutoUpdateUtil"
                java.lang.String r1 = "cursor Execption"
                com.huawei.updatesdk.p353a.p354a.p356b.p357a.p358a.C3484a.m7777d(r10, r1)
            L_0x00a9:
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.huawei.updatesdk.service.otaupdate.C3585e.AsyncTaskC3587b.doInBackground(java.lang.Void[]):java.lang.Boolean");
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public void onPostExecute(Boolean bool) {
            AbstractC3586a aVar = this.f16671a;
            if (aVar != null) {
                aVar.mo7371a(bool);
            }
        }
    }

    /* renamed from: a */
    public void m7372a(Context context, AbstractC3586a aVar) {
        if (!C3554c.m7461c(context) || !C3594j.m7339a().m7332d()) {
            aVar.mo7371a(false);
            return;
        }
        AsyncTaskC3587b bVar = new AsyncTaskC3587b(aVar);
        bVar.executeOnExecutor(Executors.newSingleThreadExecutor(), new Void[0]);
        try {
            bVar.get(500L, TimeUnit.MILLISECONDS);
        } catch (Exception e) {
            bVar.cancel(true);
            Log.e("AutoUpdateUtil", "init AutoUpdateInfo error: " + e.toString());
            aVar.mo7371a(false);
        }
    }
}
