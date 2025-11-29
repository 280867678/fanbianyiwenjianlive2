package com.huawei.hms.framework.network.grs.p323b;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import cn.jpush.android.local.JPushConstants;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import com.huawei.hms.framework.network.grs.local.C3317b;
import com.huawei.hms.framework.network.grs.local.model.C3322a;
import com.huawei.hms.framework.network.grs.p322a.C3280a;
import com.huawei.hms.framework.network.grs.p323b.p324a.C3285a;
import com.huawei.hms.framework.network.grs.p323b.p325b.C3290c;
import com.huawei.hms.framework.network.grs.p326c.C3311d;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.json.JSONArray;

/* renamed from: com.huawei.hms.framework.network.grs.b.c */
/* loaded from: classes.dex */
public class C3291c implements AbstractC3284a {

    /* renamed from: a */
    private static final String f15688a = "c";

    /* renamed from: b */
    private GrsBaseInfo f15689b;

    /* renamed from: c */
    private Context f15690c;

    /* renamed from: d */
    private C3280a f15691d;

    /* renamed from: e */
    private C3293d f15692e;

    /* renamed from: k */
    private C3290c f15698k;

    /* renamed from: f */
    private ArrayList<Future<C3293d>> f15693f = new ArrayList<>();

    /* renamed from: g */
    private ArrayList<C3293d> f15694g = new ArrayList<>();

    /* renamed from: h */
    private JSONArray f15695h = new JSONArray();

    /* renamed from: i */
    private ArrayList<String> f15696i = new ArrayList<>();

    /* renamed from: j */
    private ArrayList<String> f15697j = new ArrayList<>();

    /* renamed from: l */
    private long f15699l = 1;

    public C3291c(GrsBaseInfo grsBaseInfo, Context context, C3280a aVar) {
        this.f15689b = grsBaseInfo;
        this.f15690c = context;
        this.f15691d = aVar;
        m8893b();
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0083 A[LOOP:0: B:3:0x0004->B:31:0x0083, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x007b A[SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private com.huawei.hms.framework.network.grs.p323b.C3293d m8894a(java.util.concurrent.ExecutorService r12, java.util.ArrayList<java.lang.String> r13, java.lang.String r14) {
        /*
            r11 = this;
            r0 = 0
            r1 = 0
            r8 = r1
            r1 = 0
        L_0x0004:
            int r2 = r13.size()
            if (r1 >= r2) goto L_0x0087
            java.lang.Object r2 = r13.get(r1)
            r3 = r2
            java.lang.String r3 = (java.lang.String) r3
            boolean r2 = android.text.TextUtils.isEmpty(r3)
            r9 = 1
            if (r2 != 0) goto L_0x0078
            com.huawei.hms.framework.network.grs.b.b r10 = new com.huawei.hms.framework.network.grs.b.b
            android.content.Context r6 = r11.f15690c
            r2 = r10
            r4 = r1
            r5 = r11
            r7 = r14
            r2.<init>(r3, r4, r5, r6, r7)
            java.util.concurrent.Callable r2 = r10.m8911f()
            java.util.concurrent.Future r2 = r12.submit(r2)
            java.util.ArrayList<java.util.concurrent.Future<com.huawei.hms.framework.network.grs.b.d>> r3 = r11.f15693f
            r3.add(r2)
            long r3 = r11.f15699l     // Catch: TimeoutException -> 0x0050, InterruptedException -> 0x0059, ExecutionException -> 0x0063, CancellationException -> 0x006e
            java.util.concurrent.TimeUnit r5 = java.util.concurrent.TimeUnit.SECONDS     // Catch: TimeoutException -> 0x0050, InterruptedException -> 0x0059, ExecutionException -> 0x0063, CancellationException -> 0x006e
            java.lang.Object r2 = r2.get(r3, r5)     // Catch: TimeoutException -> 0x0050, InterruptedException -> 0x0059, ExecutionException -> 0x0063, CancellationException -> 0x006e
            com.huawei.hms.framework.network.grs.b.d r2 = (com.huawei.hms.framework.network.grs.p323b.C3293d) r2     // Catch: TimeoutException -> 0x0050, InterruptedException -> 0x0059, ExecutionException -> 0x0063, CancellationException -> 0x006e
            if (r2 == 0) goto L_0x004e
            boolean r3 = r2.m8868h()     // Catch: InterruptedException -> 0x004a, ExecutionException -> 0x004c, TimeoutException -> 0x0051, CancellationException -> 0x006f
            if (r3 == 0) goto L_0x004e
            java.lang.String r3 = com.huawei.hms.framework.network.grs.p323b.C3291c.f15688a     // Catch: InterruptedException -> 0x004a, ExecutionException -> 0x004c, TimeoutException -> 0x0051, CancellationException -> 0x006f
            java.lang.String r4 = "grs request return body is not null and is OK."
            com.huawei.hms.framework.common.Logger.m8956i(r3, r4)     // Catch: InterruptedException -> 0x004a, ExecutionException -> 0x004c, TimeoutException -> 0x0051, CancellationException -> 0x006f
            goto L_0x0076
        L_0x004a:
            r3 = move-exception
            goto L_0x005b
        L_0x004c:
            r3 = move-exception
            goto L_0x0065
        L_0x004e:
            r9 = 0
            goto L_0x0076
        L_0x0050:
            r2 = r8
        L_0x0051:
            java.lang.String r3 = com.huawei.hms.framework.network.grs.p323b.C3291c.f15688a
            java.lang.String r4 = "the wait timed out"
            com.huawei.hms.framework.common.Logger.m8952w(r3, r4)
            goto L_0x006c
        L_0x0059:
            r3 = move-exception
            r2 = r8
        L_0x005b:
            java.lang.String r4 = com.huawei.hms.framework.network.grs.p323b.C3291c.f15688a
            java.lang.String r5 = "the current thread was interrupted while waiting"
            com.huawei.hms.framework.common.Logger.m8951w(r4, r5, r3)
            goto L_0x0076
        L_0x0063:
            r3 = move-exception
            r2 = r8
        L_0x0065:
            java.lang.String r4 = com.huawei.hms.framework.network.grs.p323b.C3291c.f15688a
            java.lang.String r5 = "the computation threw an ExecutionException"
            com.huawei.hms.framework.common.Logger.m8951w(r4, r5, r3)
        L_0x006c:
            r8 = r2
            goto L_0x0078
        L_0x006e:
            r2 = r8
        L_0x006f:
            java.lang.String r3 = com.huawei.hms.framework.network.grs.p323b.C3291c.f15688a
            java.lang.String r4 = "{requestServer} the computation was cancelled"
            com.huawei.hms.framework.common.Logger.m8956i(r3, r4)
        L_0x0076:
            r8 = r2
            goto L_0x0079
        L_0x0078:
            r9 = 0
        L_0x0079:
            if (r9 == 0) goto L_0x0083
            java.lang.String r12 = com.huawei.hms.framework.network.grs.p323b.C3291c.f15688a
            java.lang.String r13 = "needBreak is true so need break current circulation"
            com.huawei.hms.framework.common.Logger.m8954v(r12, r13)
            goto L_0x0087
        L_0x0083:
            int r1 = r1 + 1
            goto L_0x0004
        L_0x0087:
            com.huawei.hms.framework.network.grs.b.d r12 = r11.m8892b(r8)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.framework.network.grs.p323b.C3291c.m8894a(java.util.concurrent.ExecutorService, java.util.ArrayList, java.lang.String):com.huawei.hms.framework.network.grs.b.d");
    }

    /* renamed from: b */
    private C3293d m8892b(C3293d dVar) {
        String str;
        String str2;
        Throwable e;
        int size = this.f15693f.size();
        for (int i = 0; i < size && (dVar == null || !dVar.m8868h()); i++) {
            try {
                dVar = this.f15693f.get(i).get(40000L, TimeUnit.MILLISECONDS);
            } catch (InterruptedException e2) {
                e = e2;
                str2 = f15688a;
                str = "{checkResponse} when check result, find InterruptedException, check others";
                Logger.m8951w(str2, str, e);
            } catch (CancellationException unused) {
                Logger.m8956i(f15688a, "{checkResponse} when check result, find CancellationException, check others");
            } catch (ExecutionException e3) {
                e = e3;
                str2 = f15688a;
                str = "{checkResponse} when check result, find ExecutionException, check others";
                Logger.m8951w(str2, str, e);
            } catch (TimeoutException unused2) {
                Logger.m8952w(f15688a, "{checkResponse} when check result, find TimeoutException, cancel current request task");
                if (!this.f15693f.get(i).isCancelled()) {
                    this.f15693f.get(i).cancel(true);
                }
            }
        }
        return dVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public C3293d m8891b(ExecutorService executorService, String str) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        C3293d a = m8894a(executorService, this.f15697j, str);
        int l = a == null ? 0 : a.m8864l();
        Logger.m8953v(f15688a, "use 2.0 interface return http's code is：{%s}", Integer.valueOf(l));
        if (l == 404 || l == 401) {
            if (!TextUtils.isEmpty(m8890c()) || !TextUtils.isEmpty(this.f15689b.getAppName())) {
                this.f15693f.clear();
                Logger.m8956i(f15688a, "this env has not deploy new interface,so use old interface.");
                a = m8894a(executorService, this.f15696i, str);
            } else {
                Logger.m8956i(f15688a, "request grs server use 1.0 API must set appName,please check.");
                return null;
            }
        }
        C3294e.m8857a(this.f15694g, SystemClock.elapsedRealtime() - elapsedRealtime, this.f15695h, this.f15690c);
        return a;
    }

    /* renamed from: b */
    private void m8893b() {
        C3290c a = C3285a.m8918a(this.f15690c);
        if (a == null) {
            Logger.m8952w(f15688a, "g*s***_se****er_conf*** maybe has a big error");
            return;
        }
        m8898a(a);
        List<String> c = a.m8901c();
        if (c == null || c.size() <= 0) {
            Logger.m8954v(f15688a, "maybe grs_base_url config with [],please check.");
        } else if (c.size() <= 10) {
            String a2 = a.m8907a();
            String b = a.m8903b();
            if (c.size() > 0) {
                for (String str : c) {
                    if (!str.startsWith(JPushConstants.HTTPS_PRE)) {
                        Logger.m8952w(f15688a, "grs server just support https scheme url,please check.");
                    } else {
                        StringBuilder sb = new StringBuilder();
                        sb.append(str);
                        Locale locale = Locale.ROOT;
                        Object[] objArr = new Object[1];
                        objArr[0] = TextUtils.isEmpty(m8890c()) ? this.f15689b.getAppName() : m8890c();
                        sb.append(String.format(locale, a2, objArr));
                        String grsReqParamJoint = this.f15689b.getGrsReqParamJoint(false, false, "1.0", this.f15690c);
                        if (!TextUtils.isEmpty(grsReqParamJoint)) {
                            sb.append("?");
                            sb.append(grsReqParamJoint);
                        }
                        this.f15696i.add(sb.toString());
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(str);
                        sb2.append(b);
                        String grsReqParamJoint2 = this.f15689b.getGrsReqParamJoint(false, false, m8890c(), this.f15690c);
                        if (!TextUtils.isEmpty(grsReqParamJoint2)) {
                            sb2.append("?");
                            sb2.append(grsReqParamJoint2);
                        }
                        this.f15697j.add(sb2.toString());
                    }
                }
            }
            Logger.m8953v(f15688a, "request to GRS server url is{%s} and {%s}", this.f15696i, this.f15697j);
        } else {
            throw new IllegalArgumentException("grs_base_url's count is larger than MAX value 10");
        }
    }

    /* renamed from: c */
    private String m8890c() {
        C3322a a = C3317b.m8785a(this.f15690c.getPackageName()).m8790a();
        if (a == null) {
            return "";
        }
        String a2 = a.m8776a();
        Logger.m8953v(f15688a, "get appName from local assets is{%s}", a2);
        return a2;
    }

    /* renamed from: a */
    public C3290c m8899a() {
        return this.f15698k;
    }

    /* renamed from: a */
    public C3293d m8895a(final ExecutorService executorService, final String str) {
        String str2;
        Throwable e;
        String str3;
        if (this.f15696i == null || this.f15697j == null) {
            return null;
        }
        try {
            C3290c a = m8899a();
            return (C3293d) executorService.submit(new Callable<C3293d>() { // from class: com.huawei.hms.framework.network.grs.b.c.1
                /* renamed from: a */
                public C3293d call() {
                    return C3291c.this.m8891b(executorService, str);
                }
            }).get(a != null ? a.m8900d() : 10, TimeUnit.SECONDS);
        } catch (InterruptedException e2) {
            e = e2;
            str2 = f15688a;
            str3 = "{submitExcutorTaskWithTimeout} the current thread was interrupted while waiting";
            Logger.m8951w(str2, str3, e);
            return null;
        } catch (CancellationException unused) {
            Logger.m8956i(f15688a, "{submitExcutorTaskWithTimeout} the computation was cancelled");
            return null;
        } catch (ExecutionException e3) {
            e = e3;
            str2 = f15688a;
            str3 = "{submitExcutorTaskWithTimeout} the computation threw an ExecutionException";
            Logger.m8951w(str2, str3, e);
            return null;
        } catch (TimeoutException unused2) {
            Logger.m8952w(f15688a, "{submitExcutorTaskWithTimeout} the wait timed out");
            return null;
        } catch (Exception e4) {
            e = e4;
            str2 = f15688a;
            str3 = "{submitExcutorTaskWithTimeout} catch Exception";
            Logger.m8951w(str2, str3, e);
            return null;
        }
    }

    /* renamed from: a */
    public void m8898a(C3290c cVar) {
        this.f15698k = cVar;
    }

    @Override // com.huawei.hms.framework.network.grs.p323b.AbstractC3284a
    /* renamed from: a */
    public synchronized void mo8896a(C3293d dVar) {
        this.f15694g.add(dVar);
        if (this.f15692e == null || !this.f15692e.m8868h()) {
            if (dVar.m8867i()) {
                Logger.m8956i(f15688a, "GRS server open 503 limiting strategy.");
                C3311d.m8804a(this.f15689b.getGrsParasKey(false, true, this.f15690c), new C3311d.C3312a(dVar.m8872e(), SystemClock.elapsedRealtime()));
            } else if (!dVar.m8868h()) {
                Logger.m8954v(f15688a, "grsResponseResult has exception so need return");
            } else {
                this.f15692e = dVar;
                this.f15691d.m8934a(this.f15689b, this.f15692e, this.f15690c);
                for (int i = 0; i < this.f15693f.size(); i++) {
                    if (!this.f15696i.get(i).equals(dVar.m8865k()) && !this.f15697j.get(i).equals(dVar.m8865k()) && !this.f15693f.get(i).isCancelled()) {
                        Logger.m8956i(f15688a, "future cancel");
                        this.f15693f.get(i).cancel(true);
                    }
                }
            }
        } else {
            Logger.m8954v(f15688a, "grsResponseResult is ok");
        }
    }
}
