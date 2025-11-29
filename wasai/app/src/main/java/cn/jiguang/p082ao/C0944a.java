package cn.jiguang.p082ao;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import cn.jiguang.p083ap.C0955a;
import cn.jiguang.p083ap.C0956b;
import cn.jiguang.p083ap.C0957c;
import cn.jiguang.p085ar.C0972a;
import cn.jiguang.p119i.C1199a;
import cn.jiguang.p125o.AbstractC1225a;
import cn.jiguang.p125o.C1229b;
import cn.jiguang.p125o.C1232d;
import cn.jiguang.p136z.C1295c;
import com.zhihu.matisse.filter.Filter;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: cn.jiguang.ao.a */
/* loaded from: classes.dex */
public class C0944a extends AbstractC1225a {
    @SuppressLint({"StaticFieldLeak"})

    /* renamed from: b */
    private static volatile C0944a f5274b;

    /* renamed from: a */
    private Context f5275a;

    /* renamed from: cn.jiguang.ao.a$a */
    /* loaded from: classes.dex */
    class CallableC0945a implements Callable<C0955a> {
        CallableC0945a() {
        }

        /* renamed from: a */
        public C0955a call() {
            try {
                C0947b bVar = new C0947b(C0944a.this.f5275a);
                bVar.m20788b();
                for (int i = 0; i < 20; i++) {
                    C0955a a = bVar.m20790a();
                    if (a != null) {
                        return a;
                    }
                    Thread.sleep(2000L);
                }
                return null;
            } catch (Throwable th) {
                C0972a.m20675e("JLocation", "JLocationCellInfo call failed:" + th.getMessage());
                return null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: cn.jiguang.ao.a$b */
    /* loaded from: classes.dex */
    public class CallableC0946b implements Callable<C0956b> {
        CallableC0946b() {
        }

        /* renamed from: a */
        public C0956b call() {
            try {
                C0950c a = C0950c.m20785a(C0944a.this.f5275a);
                a.m20776c();
                for (int i = 0; i < 30; i++) {
                    if (a.m20778b()) {
                        return a.m20786a();
                    }
                    Thread.sleep(1000L);
                }
                return null;
            } catch (Throwable th) {
                C0972a.m20675e("JLocation", "JLocationGpsInfo call failed:" + th.getMessage());
                return null;
            }
        }
    }

    /* renamed from: a */
    private Bundle m20801a(long j, double d, double d2) {
        Bundle bundle = new Bundle();
        bundle.putLong("time", j);
        bundle.putDouble("lot", d);
        bundle.putDouble("lat", d2);
        return bundle;
    }

    /* renamed from: a */
    public static C0944a m20802a() {
        if (f5274b == null) {
            synchronized (C0944a.class) {
                if (f5274b == null) {
                    f5274b = new C0944a();
                }
            }
        }
        return f5274b;
    }

    /* renamed from: a */
    private JSONObject m20799a(List<C0957c> list, C0955a aVar, C0956b bVar) {
        JSONObject jSONObject = new JSONObject();
        boolean z = false;
        if (C1199a.m19304a().m19303a(1505) && list != null && !list.isEmpty()) {
            JSONArray jSONArray = new JSONArray();
            boolean z2 = false;
            for (int i = 0; i < list.size(); i++) {
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    C0957c cVar = list.get(i);
                    jSONObject2.put("itime", cVar.f5311a);
                    if (cVar.f5313c != null) {
                        jSONObject2.put("tag", cVar.f5313c);
                    }
                    jSONObject2.put("ssid", cVar.f5312b);
                    jSONObject2.put("mac_address", cVar.f5315e);
                    jSONObject2.put("signal_strength", cVar.f5314d);
                    jSONObject2.put("age", 0);
                    jSONArray.put(jSONObject2);
                    jSONObject.put("wifi", jSONArray);
                    z2 = true;
                } catch (JSONException e) {
                    C0972a.m20675e("JLocation", "package wifi json exception:" + e.getMessage());
                }
            }
            z = z2;
        }
        if (C1199a.m19304a().m19303a(1501) && aVar != null) {
            try {
                JSONArray jSONArray2 = new JSONArray();
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("itime", aVar.f5295a);
                jSONObject3.put("radio_type", aVar.f5301g);
                jSONObject3.put("generation", aVar.f5302h);
                jSONObject3.put("carrier", aVar.f5303i);
                jSONObject3.put("mobile_country_code", aVar.f5296b);
                jSONObject3.put("mobile_network_code", aVar.f5297c);
                jSONObject3.put("signal_strength", aVar.f5300f);
                jSONObject3.put("cell_id", aVar.f5299e);
                jSONObject3.put("location_area_code", aVar.f5298d);
                jSONArray2.put(jSONObject3);
                jSONObject.put("cell", jSONArray2);
                z = true;
            } catch (JSONException e2) {
                C0972a.m20675e("JLocation", "package cell json exception:" + e2.getMessage());
            }
        }
        if (C1199a.m19304a().m19303a(1502) && bVar != null) {
            try {
                JSONArray jSONArray3 = new JSONArray();
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("itime", bVar.f5304a);
                jSONObject4.put("tag", bVar.f5305b);
                jSONObject4.put("lat", bVar.f5306c);
                jSONObject4.put("lng", bVar.f5307d);
                jSONObject4.put("alt", bVar.f5308e);
                jSONObject4.put("bear", bVar.f5309f);
                jSONObject4.put("acc", bVar.f5310g);
                jSONArray3.put(jSONObject4);
                jSONObject.put("gps", jSONArray3);
                z = true;
            } catch (JSONException e3) {
                C0972a.m20675e("JLocation", "package gps json exception:" + e3.getMessage());
            }
        }
        if (z) {
            try {
                C1232d.m19122a(this.f5275a, jSONObject, "loc_info");
                if (C1199a.m19304a().m19303a(1504)) {
                    jSONObject.put("network_type", C1232d.m19083k(this.f5275a));
                }
                if (C1199a.m19304a().m19303a(1503)) {
                    jSONObject.put("local_dns", C1232d.m19095f());
                }
            } catch (JSONException e4) {
                C0972a.m20675e("JLocation", "package json exception:" + e4.getMessage());
            }
        }
        return jSONObject;
    }

    /* renamed from: a */
    private JSONObject m20798a(JSONObject jSONObject, JSONObject jSONObject2) {
        JSONArray jSONArray;
        JSONObject jSONObject3;
        JSONException e;
        C0972a.m20678b("JLocation", "currentJson:" + jSONObject + ",cacheJson:" + jSONObject2);
        if (jSONObject == null) {
            return jSONObject2;
        }
        if (jSONObject2 == null) {
            try {
                jSONObject3 = new JSONObject();
                try {
                    JSONArray jSONArray2 = new JSONArray();
                    jSONArray2.put(jSONObject);
                    jSONObject3.put("content", jSONArray2);
                } catch (JSONException e2) {
                    e = e2;
                    C0972a.m20675e("JLocation", "mergeJson exception:" + e.getMessage());
                    return jSONObject3;
                }
            } catch (JSONException e3) {
                e = e3;
                jSONObject3 = jSONObject2;
            }
            return jSONObject3;
        }
        try {
            jSONArray = jSONObject2.getJSONArray("content");
        } catch (JSONException unused) {
            jSONArray = new JSONArray();
        }
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject optJSONObject = jSONArray.optJSONObject(i);
            if (C1199a.m19304a().m19303a(1505)) {
                JSONArray optJSONArray = optJSONObject.optJSONArray("wifi");
                JSONArray optJSONArray2 = jSONObject.optJSONArray("wifi");
                if (optJSONArray != null && optJSONArray.equals(optJSONArray2)) {
                    jSONObject.remove("wifi");
                }
            }
            if (C1199a.m19304a().m19303a(1501)) {
                JSONArray optJSONArray3 = optJSONObject.optJSONArray("cell");
                JSONArray optJSONArray4 = jSONObject.optJSONArray("cell");
                if (optJSONArray3 != null && optJSONArray3.equals(optJSONArray4)) {
                    jSONObject.remove("cell");
                }
            }
            if (C1199a.m19304a().m19303a(1502)) {
                JSONArray optJSONArray5 = optJSONObject.optJSONArray("gps");
                JSONArray optJSONArray6 = jSONObject.optJSONArray("gps");
                if (optJSONArray5 != null && optJSONArray5.equals(optJSONArray6)) {
                    jSONObject.remove("gps");
                }
            }
        }
        if (jSONObject.length() != 0) {
            try {
                if (C1199a.m19304a().m19303a(1504)) {
                    jSONObject.put("network_type", C1232d.m19083k(this.f5275a));
                }
                if (C1199a.m19304a().m19303a(1503)) {
                    jSONObject.put("local_dns", C1232d.m19095f());
                }
                C1232d.m19122a(this.f5275a, jSONObject, "loc_info");
                jSONArray.put(jSONObject);
            } catch (JSONException e4) {
                C0972a.m20675e("JLocation", "package json exception:" + e4.getMessage());
            }
        }
        return jSONObject2;
    }

    /* renamed from: c */
    private List<C0957c> m20796c(Context context, int i) {
        String str;
        String str2;
        List<C0957c> list = null;
        try {
            if (C1199a.m19304a().m19303a(1505)) {
                if (!C1232d.m19110b(context, "android.permission.ACCESS_WIFI_STATE")) {
                    str = "JLocation";
                    str2 = "collect wifi failed because has no android.permission.ACCESS_WIFI_STATE";
                } else if (C1232d.m19084j(context)) {
                    list = new C0953d(context).m20767a(i);
                    C0972a.m20678b("JLocation", "collect wifi success:" + list);
                } else {
                    str = "JLocation";
                    str2 = "collect wifi failed because not enable to collect wifi list";
                }
                C0972a.m20675e(str, str2);
            }
        } catch (Exception e) {
            C0972a.m20678b("JLocation", "collect wifi failed :" + e.getMessage());
        }
        return list;
    }

    /* renamed from: h */
    private C0956b m20793h(Context context) {
        String str;
        StringBuilder sb;
        String str2;
        ExecutionException e;
        InterruptedException e2;
        Throwable th;
        String str3;
        String str4;
        C0956b bVar = null;
        if (!C1199a.m19304a().m19303a(1502)) {
            return null;
        }
        try {
            C0972a.m20678b("JLocation", "coares:" + C1232d.m19125a(context, "android.permission.ACCESS_COARSE_LOCATION"));
            C0972a.m20678b("JLocation", "fine:" + C1232d.m19125a(context, "android.permission.ACCESS_FINE_LOCATION"));
            if (!C1232d.m19125a(context, "android.permission.ACCESS_COARSE_LOCATION") && !C1232d.m19125a(context, "android.permission.ACCESS_FINE_LOCATION")) {
                C0972a.m20675e("JLocation", "collect gps failed because has no Manifest.permission.LOCATION");
                return null;
            }
            if (!C1232d.m19081m(context) || !C0950c.m20785a(context).m20772e()) {
                return null;
            }
            C0956b d = C0950c.m20785a(context).m20774d();
            try {
                if (d == null) {
                    FutureTask futureTask = new FutureTask(new CallableC0946b());
                    C1232d.m19109b(futureTask);
                    C0956b bVar2 = (C0956b) futureTask.get(31000L, TimeUnit.MILLISECONDS);
                    if (bVar2 != null) {
                        str3 = "JLocation";
                        str4 = "collect gps success:" + bVar2.toString();
                    } else {
                        str3 = "JLocation";
                        str4 = "collect gps failed";
                    }
                    C0972a.m20678b(str3, str4);
                    d = bVar2;
                } else {
                    C0972a.m20678b("JLocation", "load  last gps success:" + d.toString());
                }
                if (d != null) {
                    C1229b.m19145t(context, d.f5304a + "," + d.f5307d + "," + d.f5306c);
                }
                return d;
            } catch (InterruptedException e3) {
                e2 = e3;
                bVar = d;
                str2 = "JLocation";
                sb = new StringBuilder();
                sb.append("collect gps exception:");
                str = e2.getMessage();
                sb.append(str);
                C0972a.m20675e(str2, sb.toString());
                return bVar;
            } catch (ExecutionException e4) {
                e = e4;
                bVar = d;
                str2 = "JLocation";
                sb = new StringBuilder();
                sb.append("collect gps exception:");
                str = e.getMessage();
                sb.append(str);
                C0972a.m20675e(str2, sb.toString());
                return bVar;
            } catch (TimeoutException unused) {
                bVar = d;
                C0972a.m20675e("JLocation", "collect gps time out");
                return bVar;
            } catch (Throwable th2) {
                th = th2;
                bVar = d;
                str2 = "JLocation";
                sb = new StringBuilder();
                sb.append("collect gps throwable:");
                str = th.getMessage();
                sb.append(str);
                C0972a.m20675e(str2, sb.toString());
                return bVar;
            }
        } catch (InterruptedException e5) {
            e2 = e5;
        } catch (ExecutionException e6) {
            e = e6;
        } catch (TimeoutException unused2) {
        } catch (Throwable th3) {
            th = th3;
        }
    }

    @Override // cn.jiguang.p125o.AbstractC1225a
    /* renamed from: a */
    protected String mo18965a(Context context) {
        this.f5275a = context;
        return "JLocation";
    }

    @Override // cn.jiguang.p125o.AbstractC1225a
    /* renamed from: a */
    protected void mo18964a(String str, JSONObject jSONObject) {
        if (C1199a.m19304a().m19303a(1500)) {
            int optInt = jSONObject.optInt("cmd");
            JSONObject optJSONObject = jSONObject.optJSONObject("content");
            if (optInt == 5) {
                boolean z = !optJSONObject.optBoolean("disable", true);
                C1229b.m19194a(this.f5275a, "JLocation", z);
                if (z) {
                    C1229b.m19180c(this.f5275a, "JLocation", optJSONObject.optLong("frequency", 0L) * 1000);
                }
            } else if (optInt == 45) {
                C1229b.m19187b(this.f5275a, "JLocation", optJSONObject.optLong("interval", 0L) * 1000);
            }
        }
    }

    @Override // cn.jiguang.p125o.AbstractC1225a
    /* renamed from: a */
    protected boolean mo18986a(Context context, String str) {
        return C1229b.m19198a(context, str);
    }

    /* renamed from: b */
    public ArrayList<String> m20797b(Context context, int i) {
        ArrayList<String> arrayList;
        List<C0957c> c = m20796c(context, Filter.MAX);
        if (c != null) {
            arrayList = new ArrayList<>();
            for (C0957c cVar : c) {
                String str = cVar.f5312b;
                if (!TextUtils.isEmpty(str) && !arrayList.contains(str)) {
                    arrayList.add(str);
                    if (arrayList.size() == i) {
                        break;
                    }
                }
            }
        } else {
            arrayList = null;
        }
        C0972a.m20678b("JLocation", "getWifiNameArray:" + arrayList);
        return arrayList;
    }

    @Override // cn.jiguang.p125o.AbstractC1225a
    /* renamed from: b */
    protected boolean mo19214b() {
        return C1229b.m19161l(this.f5275a, "JLocation");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00df  */
    @Override // cn.jiguang.p125o.AbstractC1225a
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo18962c(android.content.Context r8, java.lang.String r9) {
        /*
            Method dump skipped, instructions count: 254
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.jiguang.p082ao.C0944a.mo18962c(android.content.Context, java.lang.String):void");
    }

    @Override // cn.jiguang.p125o.AbstractC1225a
    /* renamed from: c */
    protected boolean mo18963c() {
        return C1229b.m19163k(this.f5275a, "JLocation");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cn.jiguang.p125o.AbstractC1225a
    /* renamed from: d */
    public void mo18961d(Context context, String str) {
        if (C1199a.m19304a().m19303a(1500)) {
            JSONObject a = C1295c.m18815a(context, "rl.catch");
            if (a == null) {
                C0972a.m20678b("JLocation", "there are no data to report");
                return;
            }
            JSONArray optJSONArray = a.optJSONArray("content");
            if (optJSONArray == null) {
                C0972a.m20678b("JLocation", "there are no content data to report");
                return;
            }
            C1232d.m19127a(context, optJSONArray);
            C0972a.m20678b("JLocation", "clean cache json");
            C1295c.m18809b(context, "rl.catch");
            super.mo18961d(context, str);
        }
    }

    @Override // cn.jiguang.p125o.AbstractC1225a
    /* renamed from: d */
    protected boolean mo19209d(Context context) {
        return true;
    }

    /* renamed from: f */
    public Bundle m20795f(Context context) {
        double d;
        double d2;
        long j;
        C0956b h = m20793h(context);
        if (h != null) {
            j = h.f5304a;
            d2 = h.f5307d;
            d = h.f5306c;
        } else {
            j = 0;
            d2 = 200.0d;
            d = 200.0d;
        }
        return m20801a(j, d2, d);
    }

    /* renamed from: g */
    public Bundle mo18992e(Context context) {
        double d;
        double d2;
        long j;
        String g = C1229b.m19172g(context);
        if (TextUtils.isEmpty(g)) {
            j = 0;
            d2 = 200.0d;
            d = 200.0d;
        } else {
            String[] split = g.split(",");
            j = Long.valueOf(split[0]).longValue();
            d2 = Double.valueOf(split[1]).doubleValue();
            d = Double.valueOf(split[2]).doubleValue();
        }
        return m20801a(j, d2, d);
    }
}
