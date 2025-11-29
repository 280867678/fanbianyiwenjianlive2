package com.huawei.updatesdk.p353a.p363b.p368d;

import android.os.AsyncTask;
import android.text.TextUtils;
import android.util.Log;
import com.huawei.updatesdk.p353a.p354a.p355a.C3479b;
import com.huawei.updatesdk.p353a.p354a.p356b.p357a.p358a.C3484a;
import com.huawei.updatesdk.p353a.p354a.p359c.AbstractC3503g;
import com.huawei.updatesdk.p353a.p363b.p368d.p369a.AbstractC3514a;
import com.huawei.updatesdk.p353a.p363b.p368d.p369a.C3517c;
import com.huawei.updatesdk.p353a.p363b.p368d.p369a.C3518d;
import com.huawei.updatesdk.service.p375e.p376a.C3549a;
import com.huawei.updatesdk.service.p375e.p376a.C3550b;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ConnectException;
import java.net.SocketTimeoutException;
import java.util.concurrent.Executor;
import org.apache.http.conn.ConnectTimeoutException;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.huawei.updatesdk.a.b.d.b */
/* loaded from: classes.dex */
public class AsyncTaskC3520b extends AsyncTask<C3517c, Void, C3518d> {

    /* renamed from: a */
    protected C3517c f16480a;

    /* renamed from: c */
    private AbstractC3514a f16482c;

    /* renamed from: b */
    private C3518d f16481b = null;

    /* renamed from: d */
    private C3479b f16483d = null;

    /* renamed from: e */
    private int f16484e = 0;

    /* renamed from: f */
    private int f16485f = 0;

    public AsyncTaskC3520b(C3517c cVar, AbstractC3514a aVar) {
        this.f16480a = null;
        this.f16482c = null;
        this.f16480a = cVar;
        this.f16482c = aVar;
    }

    /* renamed from: a */
    private C3518d m7623a(String str, String str2, C3518d dVar) {
        try {
            dVar.m7649a(new JSONObject(str2));
            dVar.m7637a(0);
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | JSONException e) {
            C3484a.m7780a("StoreTask", "parse json error", e);
        }
        return dVar;
    }

    /* renamed from: a */
    private void m7626a(C3518d dVar, int i, C3518d.EnumC3519a aVar, Throwable th) {
        if (dVar != null) {
            dVar.m7637a(i);
            dVar.m7636a(aVar);
            dVar.m7635a(th.toString());
        }
    }

    /* renamed from: a */
    private void m7625a(C3518d dVar, Throwable th, String str) {
        C3518d.EnumC3519a aVar;
        int i;
        C3518d.EnumC3519a aVar2;
        if (th instanceof ConnectException) {
            aVar = C3518d.EnumC3519a.CONNECT_EXCEPTION;
        } else {
            if (!(th instanceof SocketTimeoutException) && !(th instanceof ConnectTimeoutException)) {
                if (th instanceof IllegalArgumentException) {
                    i = 5;
                    aVar2 = C3518d.EnumC3519a.PARAM_ERROR;
                } else if (th instanceof IllegalAccessException) {
                    aVar = C3518d.EnumC3519a.UNKNOWN_EXCEPTION;
                } else if (th instanceof ArrayIndexOutOfBoundsException) {
                    i = 6;
                    aVar2 = C3518d.EnumC3519a.NO_PROGUARD;
                } else if ((th instanceof InterruptedException) || (th instanceof InterruptedIOException)) {
                    m7626a(dVar, 0, C3518d.EnumC3519a.NORMAL, th);
                    Log.e("StoreTask", "UpdateSDK task is canceled");
                } else if (th instanceof IOException) {
                    aVar = C3518d.EnumC3519a.IO_EXCEPTION;
                } else if (dVar != null) {
                    dVar.m7635a(th.toString());
                }
                m7626a(dVar, i, aVar2, th);
            } else {
                m7626a(dVar, 2, C3518d.EnumC3519a.CONNECT_EXCEPTION, th);
            }
            m7622a(str, th);
        }
        m7626a(dVar, 1, aVar, th);
        m7622a(str, th);
    }

    /* renamed from: a */
    private void m7622a(String str, Throwable th) {
        StringBuilder sb = new StringBuilder();
        sb.append("invoke store error");
        sb.append(", exceptionType:");
        sb.append(th.toString());
        sb.append(", url:");
        sb.append(str);
        sb.append(", method:");
        sb.append(this.f16480a.m7645a());
        sb.append(", retryTimes:" + this.f16484e);
        C3484a.m7780a("StoreTask", sb.toString(), th);
        Log.e("StoreTask", "UpdateSDK call store error: " + th.toString());
    }

    /* renamed from: a */
    private boolean m7624a(String str) {
        return TextUtils.isEmpty(str) || !AbstractC3503g.m7696b(str);
    }

    /* renamed from: b */
    private void m7617b(String str) {
        String str2;
        String str3;
        if (TextUtils.isEmpty(str)) {
            str2 = "StoreTask";
            str3 = "UpdateSDK response error, resData == null";
        } else {
            str2 = "StoreTask";
            str3 = "UpdateSDK response error, resData is not json string";
        }
        Log.e(str2, str3);
    }

    /* renamed from: c */
    private boolean m7615c(C3518d dVar) {
        if (isCancelled()) {
            return false;
        }
        if (dVar.m7634b() != 1 && dVar.m7634b() != 2) {
            return false;
        }
        int i = this.f16484e;
        this.f16484e = i + 1;
        if (i >= 3) {
            C3484a.m7781a("StoreTask", "retry completed total times = " + this.f16484e + ",response.responseCode = " + dVar.m7634b());
            return false;
        }
        C3484a.m7781a("StoreTask", "retry times = " + this.f16484e + ",response.responseCode = " + dVar.m7634b());
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x004e  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m7613d(com.huawei.updatesdk.p353a.p363b.p368d.p369a.C3518d r5) {
        /*
            r4 = this;
            boolean r0 = r4.isCancelled()
            if (r0 != 0) goto L_0x005e
            com.huawei.updatesdk.a.b.d.a.a r0 = r4.f16482c
            if (r0 == 0) goto L_0x005e
            if (r5 != 0) goto L_0x0057
            java.lang.String r0 = "StoreTask"
            java.lang.String r1 = "notifyResult, response is null"
            com.huawei.updatesdk.p353a.p354a.p356b.p357a.p358a.C3484a.m7777d(r0, r1)
            com.huawei.updatesdk.a.b.d.a.c r0 = r4.f16480a     // Catch: IllegalAccessException -> 0x001e, InstantiationException -> 0x0027
            java.lang.String r0 = r0.m7645a()     // Catch: IllegalAccessException -> 0x001e, InstantiationException -> 0x0027
            com.huawei.updatesdk.a.b.d.a.d r5 = com.huawei.updatesdk.p353a.p363b.p368d.C3513a.m7658a(r0)     // Catch: IllegalAccessException -> 0x001e, InstantiationException -> 0x0027
            goto L_0x0044
        L_0x001e:
            r0 = move-exception
            java.lang.String r1 = "StoreTask"
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            goto L_0x002f
        L_0x0027:
            r0 = move-exception
            java.lang.String r1 = "StoreTask"
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
        L_0x002f:
            java.lang.String r3 = "notifyResult, create response error, method:"
            r2.append(r3)
            com.huawei.updatesdk.a.b.d.a.c r3 = r4.f16480a
            java.lang.String r3 = r3.m7645a()
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            com.huawei.updatesdk.p353a.p354a.p356b.p357a.p358a.C3484a.m7780a(r1, r2, r0)
        L_0x0044:
            if (r5 != 0) goto L_0x004e
            com.huawei.updatesdk.a.b.d.a.d r5 = new com.huawei.updatesdk.a.b.d.a.d
            r5.<init>()
            com.huawei.updatesdk.a.b.d.a.d$a r0 = com.huawei.updatesdk.p353a.p363b.p368d.p369a.C3518d.EnumC3519a.PARAM_ERROR
            goto L_0x0050
        L_0x004e:
            com.huawei.updatesdk.a.b.d.a.d$a r0 = com.huawei.updatesdk.p353a.p363b.p368d.p369a.C3518d.EnumC3519a.UNKNOWN_EXCEPTION
        L_0x0050:
            r5.m7636a(r0)
            r0 = 1
            r5.m7637a(r0)
        L_0x0057:
            com.huawei.updatesdk.a.b.d.a.a r0 = r4.f16482c
            com.huawei.updatesdk.a.b.d.a.c r1 = r4.f16480a
            r0.mo7348b(r1, r5)
        L_0x005e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.updatesdk.p353a.p363b.p368d.AsyncTaskC3520b.m7613d(com.huawei.updatesdk.a.b.d.a.d):void");
    }

    /* renamed from: e */
    private void m7612e() {
        m7613d(this.f16481b);
    }

    /* renamed from: a */
    public final C3518d m7628a() {
        C3518d dVar = null;
        do {
            if (this.f16484e > 0 && dVar != null) {
                C3484a.m7781a("StoreTask", "call store error! responseCode:" + dVar.m7634b() + ", retryTimes:" + this.f16484e);
            }
            dVar = m7619b();
            m7627a(dVar);
        } while (m7615c(dVar));
        this.f16481b = dVar;
        return this.f16481b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public C3518d doInBackground(C3517c... cVarArr) {
        C3484a.m7781a("StoreTask", "doInBackground, method:" + this.f16480a.m7645a());
        C3550b.m7479a(this);
        C3518d a = m7628a();
        AbstractC3514a aVar = this.f16482c;
        if (aVar != null) {
            aVar.mo7349a(this.f16480a, a);
        }
        return a;
    }

    /* renamed from: a */
    public void m7627a(C3518d dVar) {
    }

    /* renamed from: a */
    public final void m7621a(Executor executor) {
        executeOnExecutor(executor, this.f16480a);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected com.huawei.updatesdk.p353a.p363b.p368d.p369a.C3518d m7619b() {
        /*
            Method dump skipped, instructions count: 275
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.updatesdk.p353a.p363b.p368d.AsyncTaskC3520b.m7619b():com.huawei.updatesdk.a.b.d.a.d");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public void onPostExecute(C3518d dVar) {
        C3484a.m7781a("StoreTask", "onPostExecute, method:" + this.f16480a.m7645a());
        C3550b.m7480a().remove(this);
        m7612e();
    }

    /* renamed from: c */
    protected String m7616c() {
        String a = C3549a.m7482a();
        return TextUtils.isEmpty(a) ? "Android/1.0" : a;
    }

    /* renamed from: d */
    public void m7614d() {
        C3479b bVar = this.f16483d;
        if (bVar != null) {
            bVar.m7797a();
            this.f16483d = null;
        }
    }
}
