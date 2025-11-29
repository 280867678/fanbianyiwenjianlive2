package cn.jpush.android.p142b;

import android.content.Context;
import android.text.TextUtils;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.p155o.C1395a;
import cn.jpush.android.p155o.C1397c;
import cn.jpush.android.p155o.C1398d;
import cn.jpush.android.p155o.C1400e;
import org.json.JSONObject;

/* renamed from: cn.jpush.android.b.d */
/* loaded from: classes.dex */
public class C1348d {

    /* renamed from: a */
    private static C1348d f6600a;

    /* renamed from: b */
    private static final Object f6601b = new Object();

    /* renamed from: c */
    private AbstractC1345c f6602c;

    /* renamed from: d */
    private C1400e f6603d;

    private C1348d(Context context) {
        m18502b(context);
    }

    /* renamed from: a */
    public static C1348d m18508a(Context context) {
        if (f6600a == null) {
            synchronized (f6601b) {
                if (f6600a == null) {
                    f6600a = new C1348d(context);
                }
            }
        }
        return f6600a;
    }

    /* renamed from: b */
    private void m18502b(Context context) {
        if (context == null) {
            Logger.m18397dd("GeofenceManager", "context is null,init failed");
            return;
        }
        C1398d.m18275a().m18273a(context);
        this.f6602c = new C1340a(context);
        this.f6603d = new C1400e(context);
    }

    /* renamed from: a */
    public void m18512a() {
        this.f6602c.mo18515b();
    }

    /* renamed from: a */
    public void m18511a(int i) {
        C1398d.m18275a().m18274a(i);
    }

    /* renamed from: a */
    public void m18510a(long j) {
        this.f6602c.mo18519a(j);
    }

    /* renamed from: a */
    public void m18509a(long j, int i, C1397c cVar) {
        this.f6603d.m18247a(j, i, cVar);
    }

    /* renamed from: a */
    public void m18507a(C1344b bVar) {
        Logger.m18397dd("GeofenceManager", "recv geofence...");
        C1398d.m18275a().m18261b(bVar);
    }

    /* renamed from: a */
    public void m18506a(C1395a aVar) {
        this.f6603d.m18246a(aVar);
    }

    /* renamed from: a */
    public void m18505a(String str) {
        C1398d.m18275a().m18268a(str);
    }

    /* renamed from: a */
    public void m18504a(JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject("content");
            if (jSONObject2 != null && jSONObject2.length() > 0) {
                String optString = jSONObject2.optString("op");
                String optString2 = jSONObject2.optString("geofenceid");
                if (!TextUtils.isEmpty(optString) && !TextUtils.isEmpty(optString2)) {
                    char c = 65535;
                    int hashCode = optString.hashCode();
                    if (hashCode != 96417) {
                        if (hashCode != 99339) {
                            if (hashCode == 116009 && optString.equals("upd")) {
                                c = 1;
                            }
                        } else if (optString.equals("del")) {
                            c = 2;
                        }
                    } else if (optString.equals("add")) {
                        c = 0;
                    }
                    switch (c) {
                        case 0:
                            C1398d.m18275a().m18261b(C1344b.m18522a(jSONObject2));
                            return;
                        case 1:
                            C1398d.m18275a().m18266a(optString2, jSONObject2, true);
                            return;
                        case 2:
                            C1398d.m18275a().m18268a(optString2);
                            return;
                        default:
                            Logger.m18388w("GeofenceManager", "operation " + optString + " not supported");
                            return;
                    }
                }
                Logger.m18388w("GeofenceManager", "json error: required key not found");
            }
        } catch (Throwable th) {
            Logger.m18388w("GeofenceManager", "json error:" + th);
        }
    }

    /* renamed from: b */
    public void m18503b() {
        this.f6602c.mo18520a();
    }

    /* renamed from: c */
    public void m18501c() {
        this.f6603d.m18250a();
    }

    /* renamed from: d */
    public void m18500d() {
        this.f6603d.m18243b();
    }
}
