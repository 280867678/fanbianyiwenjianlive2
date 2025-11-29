package cn.jiguang.p120j;

import android.annotation.SuppressLint;
import android.content.Context;
import cn.jiguang.common.app.entity.C1161b;
import cn.jiguang.common.app.entity.C1162c;
import cn.jiguang.common.app.helper.C1168b;
import cn.jiguang.common.app.helper.C1169c;
import cn.jiguang.p085ar.C0972a;
import cn.jiguang.p119i.C1199a;
import cn.jiguang.p125o.AbstractC1225a;
import cn.jiguang.p125o.C1229b;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: cn.jiguang.j.e */
/* loaded from: classes.dex */
public class C1209e extends AbstractC1225a {
    @SuppressLint({"StaticFieldLeak"})

    /* renamed from: d */
    private static volatile C1209e f6191d;

    /* renamed from: a */
    private Context f6192a;

    /* renamed from: b */
    private List<C1161b> f6193b;

    /* renamed from: c */
    private List<C1162c> f6194c;

    /* renamed from: a */
    public static C1209e m19282a() {
        if (f6191d == null) {
            synchronized (C1209e.class) {
                if (f6191d == null) {
                    f6191d = new C1209e();
                }
            }
        }
        return f6191d;
    }

    @Override // cn.jiguang.p125o.AbstractC1225a
    /* renamed from: a */
    protected String mo18965a(Context context) {
        this.f6192a = context;
        return "JAppRunning";
    }

    @Override // cn.jiguang.p125o.AbstractC1225a
    /* renamed from: a */
    protected void mo18964a(String str, JSONObject jSONObject) {
        JSONObject optJSONObject = jSONObject.optJSONObject("content");
        try {
            long j = optJSONObject.getLong("interval");
            if (j == -1) {
                C1229b.m19194a(this.f6192a, "JAppRunning", false);
            } else {
                int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                if (i == 0) {
                    C1229b.m19194a(this.f6192a, "JAppRunning", true);
                } else {
                    int optInt = optJSONObject.optInt("app_type", 0);
                    int optInt2 = optJSONObject.optInt("process_type", 0);
                    C1229b.m19194a(this.f6192a, "JAppRunning", true);
                    C1229b.m19200a(this.f6192a, optInt);
                    C1229b.m19190b(this.f6192a, optInt2);
                    if (i > 0) {
                        C1229b.m19180c(this.f6192a, "JAppRunning", j);
                    }
                }
            }
        } catch (JSONException e) {
            C0972a.m20675e("JAppRunning", "parse interval exception:" + e.getMessage());
        }
    }

    @Override // cn.jiguang.p125o.AbstractC1225a
    /* renamed from: b */
    protected boolean mo19214b() {
        C0972a.m20678b("JAppRunning", "for googlePlay:false");
        return C1199a.m19304a().m19303a(1102);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cn.jiguang.p125o.AbstractC1225a
    /* renamed from: c */
    public void mo18962c(Context context, String str) {
        if (C1199a.m19304a().m19303a(1102)) {
            int d = C1229b.m19179d(context);
            int e = C1229b.m19176e(context);
            if (d > 0) {
                this.f6193b = C1168b.m19618b(context);
            } else {
                C0972a.m20675e("JAppRunning", "can't collect runningApp because reportRunningAppType:" + d);
            }
            if (e > 0) {
                this.f6194c = C1169c.m19605a(e);
            } else {
                C0972a.m20675e("JAppRunning", "can't collect runningProcess because reportRunningProcessType:" + e);
            }
            List<C1161b> list = this.f6193b;
            if (list != null && !list.isEmpty()) {
                C0972a.m20678b("JAppRunning", "collect runningAppList success");
            }
            List<C1162c> list2 = this.f6194c;
            if (list2 != null && !list2.isEmpty()) {
                C0972a.m20678b("JAppRunning", "collect runningProcessList success");
            }
            super.mo18962c(context, str);
        }
    }

    @Override // cn.jiguang.p125o.AbstractC1225a
    /* renamed from: c */
    protected boolean mo18963c() {
        return C1229b.m19163k(this.f6192a, "JAppRunning");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:61:? A[RETURN, SYNTHETIC] */
    @Override // cn.jiguang.p125o.AbstractC1225a
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo18961d(android.content.Context r7, java.lang.String r8) {
        /*
            r6 = this;
            cn.jiguang.i.a r0 = cn.jiguang.p119i.C1199a.m19304a()
            r1 = 1102(0x44e, float:1.544E-42)
            boolean r0 = r0.m19303a(r1)
            if (r0 != 0) goto L_0x000d
            return
        L_0x000d:
            java.util.List<cn.jiguang.common.app.entity.b> r0 = r6.f6193b
            r1 = 128(0x80, float:1.794E-43)
            r2 = 0
            if (r0 == 0) goto L_0x003b
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L_0x003b
            org.json.JSONArray r0 = new org.json.JSONArray
            r0.<init>()
            java.util.List<cn.jiguang.common.app.entity.b> r3 = r6.f6193b
            java.util.Iterator r3 = r3.iterator()
        L_0x0025:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x0043
            java.lang.Object r4 = r3.next()
            cn.jiguang.common.app.entity.b r4 = (cn.jiguang.common.app.entity.C1161b) r4
            org.json.JSONObject r4 = r4.m19663a(r1)
            if (r4 == 0) goto L_0x0025
            r0.put(r4)
            goto L_0x0025
        L_0x003b:
            java.lang.String r0 = "JAppRunning"
            java.lang.String r3 = "there are no running app to report"
            cn.jiguang.p085ar.C0972a.m20675e(r0, r3)
            r0 = r2
        L_0x0043:
            java.util.List<cn.jiguang.common.app.entity.c> r3 = r6.f6194c
            if (r3 == 0) goto L_0x006e
            boolean r3 = r3.isEmpty()
            if (r3 != 0) goto L_0x006e
            org.json.JSONArray r3 = new org.json.JSONArray
            r3.<init>()
            java.util.List<cn.jiguang.common.app.entity.c> r4 = r6.f6194c
            java.util.Iterator r4 = r4.iterator()
        L_0x0058:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L_0x0076
            java.lang.Object r5 = r4.next()
            cn.jiguang.common.app.entity.c r5 = (cn.jiguang.common.app.entity.C1162c) r5
            org.json.JSONObject r5 = r5.m19660a(r1)
            if (r5 == 0) goto L_0x0058
            r3.put(r5)
            goto L_0x0058
        L_0x006e:
            java.lang.String r1 = "JAppRunning"
            java.lang.String r3 = "there are no running process to report"
            cn.jiguang.p085ar.C0972a.m20675e(r1, r3)
            r3 = r2
        L_0x0076:
            r6.f6193b = r2
            r6.f6194c = r2
            r1 = 0
            org.json.JSONObject r4 = new org.json.JSONObject     // Catch: JSONException -> 0x00a1
            r4.<init>()     // Catch: JSONException -> 0x00a1
            r2 = 1
            if (r0 == 0) goto L_0x0092
            int r5 = r0.length()     // Catch: JSONException -> 0x0090
            if (r5 <= 0) goto L_0x0092
            java.lang.String r5 = "app"
            r4.put(r5, r0)     // Catch: JSONException -> 0x0090
            r1 = 1
            goto L_0x0092
        L_0x0090:
            r0 = move-exception
            goto L_0x00a3
        L_0x0092:
            if (r3 == 0) goto L_0x00bd
            int r0 = r3.length()     // Catch: JSONException -> 0x0090
            if (r0 <= 0) goto L_0x00bd
            java.lang.String r0 = "process"
            r4.put(r0, r3)     // Catch: JSONException -> 0x0090
            r1 = 1
            goto L_0x00bd
        L_0x00a1:
            r0 = move-exception
            r4 = r2
        L_0x00a3:
            java.lang.String r2 = "JAppRunning"
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r5 = "package json exception:"
            r3.append(r5)
            java.lang.String r0 = r0.getMessage()
            r3.append(r0)
            java.lang.String r0 = r3.toString()
            cn.jiguang.p085ar.C0972a.m20675e(r2, r0)
        L_0x00bd:
            if (r1 == 0) goto L_0x00ca
            java.lang.String r0 = "app_running"
            cn.jiguang.p125o.C1232d.m19122a(r7, r4, r0)
            cn.jiguang.p125o.C1232d.m19127a(r7, r4)
            super.mo18961d(r7, r8)
        L_0x00ca:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.jiguang.p120j.C1209e.mo18961d(android.content.Context, java.lang.String):void");
    }
}
