package cn.jiguang.p131u;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.webkit.WebView;
import cn.jiguang.internal.JConstants;
import cn.jiguang.p085ar.C0972a;
import cn.jiguang.p116f.C1189g;
import cn.jiguang.p117g.C1192a;
import cn.jiguang.p117g.C1193b;
import cn.jiguang.p119i.C1199a;
import cn.jiguang.p125o.AbstractC1225a;
import cn.jiguang.p125o.AbstractRunnableC1233e;
import cn.jiguang.p125o.C1229b;
import cn.jiguang.p125o.C1232d;
import cn.jiguang.p130t.C1252a;
import cn.jiguang.p130t.C1253b;
import cn.jiguang.p134x.C1272a;
import cn.jiguang.p135y.C1275a;
import cn.jpush.android.api.JThirdPlatFormInterface;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.CountDownLatch;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: cn.jiguang.u.d */
/* loaded from: classes.dex */
public class C1262d extends AbstractC1225a {

    /* renamed from: a */
    private static SharedPreferences f6364a;
    @SuppressLint({"StaticFieldLeak"})

    /* renamed from: g */
    private static volatile C1262d f6365g;

    /* renamed from: b */
    private Context f6366b;

    /* renamed from: c */
    private String f6367c;

    /* renamed from: d */
    private String f6368d;

    /* renamed from: e */
    private String f6369e;

    /* renamed from: f */
    private Map<Integer, String> f6370f = new HashMap();

    /* renamed from: cn.jiguang.u.d$a */
    /* loaded from: classes.dex */
    private class C1264a extends AbstractRunnableC1233e {

        /* renamed from: c */
        private Context f6374c;

        /* renamed from: d */
        private String f6375d;

        public C1264a(Context context, String str) {
            this.f6374c = context;
            this.f6278b = "JDeviceCall#RequestConfigAction";
            this.f6375d = str;
        }

        @Override // cn.jiguang.p125o.AbstractRunnableC1233e
        /* renamed from: a */
        public void mo18816a() {
            SharedPreferences.Editor putBoolean;
            String[] strArr;
            C1262d dVar;
            int i;
            String[] strArr2;
            JSONObject f = C1275a.m18922a().m18909f(this.f6374c);
            if (f != null) {
                try {
                    C1262d.this.m18987a(101, new String[0]);
                    int optInt = f.optInt(JThirdPlatFormInterface.KEY_CODE);
                    String optString = f.optString("nextTime");
                    boolean optBoolean = f.optBoolean("synch", false);
                    C1229b.m19196a(this.f6374c, "JDeviceCA", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(optString).getTime());
                    C1262d.m18975g(this.f6374c).edit().putBoolean("j_m_synch", optBoolean).apply();
                    boolean z = true;
                    if (optInt == 1) {
                        C1262d.this.m18987a(102, new String[0]);
                        Map a = C1262d.this.m18981a(f);
                        if (a != null) {
                            ArrayList arrayList = new ArrayList();
                            Iterator it2 = a.keySet().iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    z = false;
                                    break;
                                }
                                String str = (String) it2.next();
                                List list = (List) a.get(str);
                                if (list != null) {
                                    C0972a.m20678b("JDeviceCA", "start by urltype:" + str);
                                    final HashMap hashMap = new HashMap();
                                    for (int i2 = 0; i2 < list.size(); i2++) {
                                        C1272a aVar = (C1272a) list.get(i2);
                                        if (aVar.m18929e() == null || !aVar.m18929e().equals("WEB")) {
                                            C1275a.m18922a().m18920a(this.f6374c, this.f6375d, aVar.m18929e(), aVar.m18938b(), aVar.m18931d(), aVar.m18934c(), aVar.m18928f(), aVar.m18927g(), aVar.m18926h(), hashMap);
                                        } else {
                                            final CountDownLatch countDownLatch = new CountDownLatch(1);
                                            C1275a.m18922a().m18919a(this.f6374c, aVar.m18938b(), aVar.m18926h(), new C1275a.AbstractC1278a() { // from class: cn.jiguang.u.d.a.1
                                                @Override // cn.jiguang.p135y.C1275a.AbstractC1278a
                                                /* renamed from: a */
                                                public void mo18907a(Map<String, String> map) {
                                                    if (map != null && map.size() > 0) {
                                                        hashMap.putAll(map);
                                                        countDownLatch.countDown();
                                                    }
                                                }
                                            });
                                            Timer timer = new Timer();
                                            timer.schedule(new TimerTask() { // from class: cn.jiguang.u.d.a.2
                                                @Override // java.util.TimerTask, java.lang.Runnable
                                                public void run() {
                                                    countDownLatch.countDown();
                                                }
                                            }, 10000L);
                                            try {
                                                countDownLatch.await();
                                                timer.cancel();
                                            } catch (InterruptedException unused) {
                                                C0972a.m20675e("JDeviceCA", "controller interrupted");
                                            }
                                        }
                                    }
                                    String str2 = (String) hashMap.get("J_TARGET");
                                    if (!TextUtils.isEmpty(str2)) {
                                        C1262d.m18975g(this.f6374c).edit().putBoolean("last_suc", true).apply();
                                        C1262d.this.m18979c(str2);
                                        String string = C1262d.m18975g(this.f6374c).getString("j_m_p1", "");
                                        if (TextUtils.isEmpty(string) || !string.equals(C1189g.m19415d(str2))) {
                                            dVar = C1262d.this;
                                            i = 103;
                                            strArr2 = new String[]{str};
                                        } else {
                                            dVar = C1262d.this;
                                            i = 104;
                                            strArr2 = new String[]{str};
                                        }
                                        dVar.m18987a(i, strArr2);
                                        C1262d.this.mo18961d(this.f6374c, "JDeviceCA");
                                        C1262d.m18975g(this.f6374c).edit().putLong("last_time", System.currentTimeMillis() / 1000).apply();
                                    } else {
                                        arrayList.add(str);
                                    }
                                }
                            }
                            if (!z && (strArr = (String[]) arrayList.toArray(new String[0])) != null) {
                                C1262d.this.m18987a(105, strArr);
                            }
                        }
                        putBoolean = C1262d.m18975g(this.f6374c).edit().putLong("last_time", System.currentTimeMillis() / 1000);
                    } else {
                        putBoolean = C1262d.m18975g(this.f6374c).edit().putBoolean("last_suc", false);
                    }
                    putBoolean.apply();
                } catch (Throwable th) {
                    C0972a.m20678b("JDeviceCA", "[RequestConfigAction] error:" + th);
                }
            }
        }
    }

    private C1262d() {
        this.f6370f.put(101, "get config success");
        this.f6370f.put(102, "request is pass");
        this.f6370f.put(103, "get m data success");
        this.f6370f.put(104, "already get same data");
        this.f6370f.put(105, "get m data failed");
    }

    /* renamed from: a */
    public static C1262d m18988a() {
        if (f6365g == null) {
            synchronized (C1262d.class) {
                if (f6365g == null) {
                    f6365g = new C1262d();
                }
            }
        }
        return f6365g;
    }

    /* renamed from: a */
    private String m18982a(String str) {
        try {
            return new JSONObject(C1232d.m19086h(str)).optString("jg_m_data", null);
        } catch (Throwable th) {
            C0972a.m20675e("JDeviceCA", "parse origindata error:" + th);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public Map<String, List<C1272a>> m18981a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            HashMap hashMap = new HashMap();
            String optString = jSONObject.optString("requests");
            if (TextUtils.isEmpty(optString)) {
                return null;
            }
            JSONArray jSONArray = new JSONArray(C1232d.m19086h(optString));
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject optJSONObject = jSONArray.optJSONObject(i);
                if (optJSONObject != null) {
                    C1272a aVar = new C1272a();
                    aVar.m18937b(optJSONObject.optInt("seq"));
                    aVar.m18940a(optJSONObject.optString("urltype"));
                    aVar.m18930d(optJSONObject.optString("method"));
                    aVar.m18936b(optJSONObject.optString("host"));
                    aVar.m18941a(optJSONObject.optInt("port"));
                    aVar.m18933c(optJSONObject.optString("path"));
                    JSONObject optJSONObject2 = optJSONObject.optJSONObject("header");
                    if (optJSONObject2 != null) {
                        Iterator<String> keys = optJSONObject2.keys();
                        while (keys.hasNext()) {
                            String next = keys.next();
                            aVar.m18939a(next, optJSONObject2.optString(next));
                        }
                    }
                    JSONObject optJSONObject3 = optJSONObject.optJSONObject("body");
                    if (optJSONObject3 != null) {
                        Iterator<String> keys2 = optJSONObject3.keys();
                        while (keys2.hasNext()) {
                            String next2 = keys2.next();
                            aVar.m18935b(next2, optJSONObject3.optString(next2));
                        }
                    }
                    JSONArray optJSONArray = optJSONObject.optJSONArray("regexs");
                    C0972a.m20678b("JDeviceCA", "parseRequests add to regexArray size:" + optJSONArray);
                    if (optJSONArray != null) {
                        for (int i2 = 0; i2 < optJSONArray.length(); i2++) {
                            JSONObject optJSONObject4 = optJSONArray.optJSONObject(i2);
                            if (optJSONObject4 != null) {
                                String optString2 = optJSONObject4.optString("param");
                                String optString3 = optJSONObject4.optString("reg");
                                C0972a.m20678b("JDeviceCA", "parseRequests add to regexArray key:" + optString2 + ", value:" + optString3);
                                aVar.m18932c(optString2, optString3);
                            }
                        }
                    }
                    List list = (List) hashMap.get(aVar.m18942a());
                    if (list != null) {
                        list.add(aVar.m18925i(), aVar);
                    } else {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(aVar);
                        hashMap.put(aVar.m18942a(), arrayList);
                    }
                }
            }
            return hashMap;
        } catch (Exception e) {
            C0972a.m20675e("JDeviceCA", "parseRequests error:" + e);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m18987a(int i, String... strArr) {
        C0972a.m20678b("JDeviceCA", "reportEvent :" + i + " ,urlnames:" + strArr);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", "m_data_event");
            jSONObject.put("eventcode", i);
            jSONObject.put("msg", this.f6370f.get(Integer.valueOf(i)));
            JSONArray jSONArray = new JSONArray();
            for (String str : strArr) {
                jSONArray.put(str);
            }
            if (jSONArray.length() > 0) {
                jSONObject.put("urlnames", jSONArray);
            }
            jSONObject.put("itime", System.currentTimeMillis());
            C1232d.m19127a(this.f6366b, (Object) jSONObject);
        } catch (JSONException e) {
            C0972a.m20675e("JDeviceCA", "report error:" + e);
        }
    }

    /* renamed from: b */
    private JSONObject m18980b(String str) {
        try {
            return new JSONObject(C1232d.m19086h(str));
        } catch (Throwable th) {
            C0972a.m20675e("JDeviceCA", "parse origindata 2 error:" + th);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m18979c(String str) {
        if (C1199a.m19304a().m19303a(1700) && !TextUtils.isEmpty(str)) {
            this.f6369e = str;
            if (!m18975g(this.f6366b).getBoolean("j_m_synch", false)) {
                C0972a.m20678b("JDeviceCA", "[update1] need not synch");
                return;
            }
            C0972a.m20678b("JDeviceCA", "updata m data");
            long currentTimeMillis = System.currentTimeMillis();
            try {
                String str2 = (String) C1193b.m19325a(this.f6366b, C1192a.m19362b());
                String f = m18976f(this.f6366b);
                long j = 0;
                JSONObject jSONObject = null;
                if (!TextUtils.isEmpty(f)) {
                    jSONObject = m18980b(f);
                }
                if (jSONObject == null) {
                    jSONObject = new JSONObject();
                } else {
                    j = jSONObject.optLong("jg_m_time");
                }
                if (currentTimeMillis > j) {
                    jSONObject.put("jg_m_data", str);
                    jSONObject.put("jg_m_time", currentTimeMillis);
                    m18977e(this.f6366b, C1232d.m19089g(jSONObject.toString()));
                }
            } catch (Throwable th) {
                C0972a.m20675e("JDeviceCA", "updata m data failed , " + th);
            }
        }
    }

    /* renamed from: e */
    private void m18978e() {
        try {
            if (!m18975g(this.f6366b).getBoolean("j_m_synch", false)) {
                C0972a.m20678b("JDeviceCA", "[update2] need not synch");
                return;
            }
            String f = m18976f(this.f6366b);
            if (!TextUtils.isEmpty(f)) {
                String a = m18982a(f);
                if (!TextUtils.isEmpty(a)) {
                    this.f6368d = a;
                }
            }
            C0972a.m20678b("JDeviceCA", "get m from local finish , p1= " + this.f6367c + "  , p2 = " + C1232d.m19104c(this.f6368d));
        } catch (Throwable th) {
            C0972a.m20675e("JDeviceCA", "get m from local error:" + th);
        }
    }

    /* renamed from: g */
    public static SharedPreferences m18975g(Context context) {
        if (f6364a == null) {
            f6364a = context.getSharedPreferences("cn.jiguang.common", 0);
        }
        return f6364a;
    }

    @Override // cn.jiguang.p125o.AbstractC1225a
    /* renamed from: a */
    protected String mo18965a(Context context) {
        this.f6366b = context;
        return "JDeviceCA";
    }

    @Override // cn.jiguang.p125o.AbstractC1225a
    /* renamed from: a */
    protected void mo18964a(String str, JSONObject jSONObject) {
    }

    @Override // cn.jiguang.p125o.AbstractC1225a
    /* renamed from: a */
    protected boolean mo18986a(Context context, String str) {
        try {
        } catch (Throwable th) {
            C0972a.m20675e("JDeviceCA", "isBusinessEnable error:" + th);
        }
        if (!C1199a.m19304a().m19303a(1700)) {
            C0972a.m20678b("JDeviceCA", "business not enable");
            return false;
        } else if (!C1275a.m18912c(context)) {
            C0972a.m20675e("JDeviceCA", "device network is not mobile net");
            return false;
        } else if (!C1275a.m18913b(context)) {
            C0972a.m20675e("JDeviceCA", "device network is not enable");
            return false;
        } else if (C1275a.m18910e(context)) {
            C0972a.m20675e("JDeviceCA", "device network is proxy");
            return false;
        } else {
            long h = C1232d.m19087h(context);
            long j = m18975g(context).getLong("j_m_first_time", 0L);
            if (j == 0) {
                m18975g(context).edit().putLong("j_m_first_time", h).apply();
                return false;
            } else if ((h - j) * 1000 < 259200000) {
                return false;
            } else {
                long f = C1229b.m19173f(context, str);
                if (f == 0) {
                    return true;
                }
                C0972a.m20678b("JDeviceCA", "last bussness time = " + f + "   current time = " + System.currentTimeMillis());
                return System.currentTimeMillis() > f;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cn.jiguang.p125o.AbstractC1225a
    /* renamed from: c */
    public void mo18962c(final Context context, String str) {
        C0972a.m20678b("JDeviceCA", "doBusiness");
        if (!C1199a.m19304a().m19303a(1700)) {
            C0972a.m20678b("JDeviceCA", "will not doBusiness");
            return;
        }
        C1229b.m19196a(context, str, System.currentTimeMillis() + JConstants.DAY);
        new Handler(Looper.getMainLooper()).post(new AbstractRunnableC1233e() { // from class: cn.jiguang.u.d.1
            @Override // cn.jiguang.p125o.AbstractRunnableC1233e
            /* renamed from: a */
            public void mo18816a() {
                try {
                    if (Build.VERSION.SDK_INT >= 28) {
                        WebView.setDataDirectorySuffix("jiguang");
                    }
                    String userAgentString = new WebView(context).getSettings().getUserAgentString();
                    C0972a.m20678b("JDeviceCA", "get webview UA = " + userAgentString);
                    C1232d.m19117a(new C1264a(context, userAgentString));
                } catch (Throwable th) {
                    C0972a.m20675e("JDeviceCA", "get webview UA error : " + th);
                }
            }
        });
    }

    @Override // cn.jiguang.p125o.AbstractC1225a
    /* renamed from: c */
    protected boolean mo18963c() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cn.jiguang.p125o.AbstractC1225a
    /* renamed from: d */
    public void mo18961d(Context context, String str) {
        if (!C1199a.m19304a().m19303a(1700)) {
            C0972a.m20678b("JDeviceCA", "will not report");
            return;
        }
        m18978e();
        String string = m18975g(context).getString("j_m_p1", "");
        String string2 = m18975g(context).getString("j_m_p2", "");
        String str2 = "";
        String str3 = "";
        if (!TextUtils.isEmpty(this.f6369e)) {
            str2 = C1232d.m19104c(this.f6369e);
        }
        if (!TextUtils.isEmpty(this.f6368d)) {
            str3 = C1232d.m19104c(this.f6368d);
        }
        if ((TextUtils.isEmpty(str2) || string.equals(str2)) && (TextUtils.isEmpty(str3) || string2.equals(str3))) {
            C0972a.m20678b("JDeviceCA", "m not change, p1 = " + string + " , newP1 = " + str2 + ",  p2 = " + string2 + " , newP2 = " + str3);
            return;
        }
        C0972a.m20678b("JDeviceCA", "report now");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", "m_data");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("p1", this.f6369e);
            jSONObject2.put("p2", this.f6368d);
            jSONObject2.put("itime", System.currentTimeMillis());
            jSONObject.put("data", C1232d.m19089g(jSONObject2.toString()));
            C1232d.m19127a(context, (Object) jSONObject);
        } catch (JSONException e) {
            C0972a.m20675e("JDeviceCA", "report error:" + e);
        }
        if (!TextUtils.isEmpty(str2)) {
            m18975g(context).edit().putString("j_m_p1", str2).apply();
        }
        if (!TextUtils.isEmpty(str3)) {
            m18975g(context).edit().putString("j_m_p2", str3).apply();
        }
        super.mo18961d(context, str);
    }

    /* renamed from: e */
    public void m18977e(Context context, String str) {
        try {
            C1252a.m19018a(context, C1252a.m19014d(C1253b.m19012a(context)), str);
        } catch (Throwable th) {
            C0972a.m20678b("JDeviceCA", "setDesc failed:" + th);
        }
    }

    /* renamed from: f */
    public String m18976f(Context context) {
        try {
            return C1252a.m19015c(C1252a.m19017a(C1252a.m19014d(C1253b.m19012a(context))));
        } catch (Throwable th) {
            C0972a.m20678b("JDeviceCA", "getDesc failed:" + th);
            return null;
        }
    }
}
