package e.t.a.i;

import android.app.Application;
import android.os.Parcelable;
import android.text.TextUtils;
import com.slzhibo.library.R$string;
import com.slzhibo.library.analytics.SensorsDataAPI;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.LogEventConfigCacheEntity;
import com.slzhibo.library.model.LogEventConfigEntity;
import com.slzhibo.library.model.db.AnchorLiveDataEntity;
import com.slzhibo.library.model.db.LiveDataEntity;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GsonUtils;
import com.slzhibo.library.utils.UserInfoManager;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import e.b.a.b.j;
import e.b.a.b.m;
import e.t.a.d.i;
import f.a.r;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: SensorsDataAPIUtils.java */
/* loaded from: classes2.dex */
public class x {

    /* renamed from: a  reason: collision with root package name */
    public static String f14078a = "SensorsData";

    /* renamed from: b  reason: collision with root package name */
    public static AtomicInteger f14079b = new AtomicInteger(0);

    /* compiled from: SensorsDataAPIUtils.java */
    /* loaded from: classes2.dex */
    public static class b implements e.t.a.d.f {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Application f14081a;

        public b(Application application) {
            this.f14081a = application;
        }

        @Override // e.t.a.d.f
        public void a(List<JSONObject> list) {
            String str = x.f14078a;
            j.a(str, "rawList = " + list);
            LogEventConfigCacheEntity logEventConfigCacheEntity = (LogEventConfigCacheEntity) e.b.a.b.c.c().a(ConstantUtils.LOG_EVENT_KEY, (Parcelable.Creator<Object>) LogEventConfigCacheEntity.CREATOR);
            if (logEventConfigCacheEntity == null) {
                j.a(x.f14078a, "没有上报配置，就都不上报");
                x.d(list);
                return;
            }
            List<LogEventConfigEntity> eventList = logEventConfigCacheEntity.getEventList();
            for (int i2 = 0; i2 < eventList.size(); i2++) {
                LogEventConfigEntity logEventConfigEntity = eventList.get(i2);
                ArrayList arrayList = new ArrayList();
                String events = logEventConfigEntity.getEvents();
                int timeLimit = logEventConfigEntity.getTimeLimit();
                int quantityLimit = logEventConfigEntity.getQuantityLimit();
                if (quantityLimit <= 0) {
                    quantityLimit = 100;
                }
                String id = logEventConfigEntity.getId();
                List asList = Arrays.asList(events.split(","));
                for (JSONObject jSONObject : list) {
                    if (asList.contains(jSONObject.optString("eventId"))) {
                        arrayList.add(jSONObject);
                    }
                }
                if (arrayList.size() != 0) {
                    list.removeAll(arrayList);
                    x.b(arrayList, timeLimit, quantityLimit, id, this.f14081a);
                }
            }
            x.d(list);
        }
    }

    /* compiled from: SensorsDataAPIUtils.java */
    /* loaded from: classes2.dex */
    public static class c extends SimpleRxObserver<List<LogEventConfigEntity>> {
        public c(boolean z) {
            super(z);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onError(Throwable th) {
            super.onError(th);
            j.a(x.f14078a, th.getMessage());
            x.c();
        }

        public void accept(List<LogEventConfigEntity> list) {
            j.a(x.f14078a, list);
            o.f14040a = x.e(list);
            LogEventConfigCacheEntity logEventConfigCacheEntity = new LogEventConfigCacheEntity();
            logEventConfigCacheEntity.setEventList(list);
            e.b.a.b.c.c().a(ConstantUtils.LOG_EVENT_KEY, (Parcelable) logEventConfigCacheEntity);
            x.f(list);
            x.c();
        }
    }

    /* compiled from: SensorsDataAPIUtils.java */
    /* loaded from: classes2.dex */
    public static class d extends HttpResultFunction<List<LogEventConfigEntity>> {
    }

    /* compiled from: SensorsDataAPIUtils.java */
    /* loaded from: classes2.dex */
    public static class e extends ServerResultFunction<List<LogEventConfigEntity>> {
    }

    /* compiled from: SensorsDataAPIUtils.java */
    /* loaded from: classes2.dex */
    public static class f extends SimpleRxObserver<Object> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ List f14082b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(boolean z, List list) {
            super(z);
            this.f14082b = list;
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void accept(Object obj) {
            String str = x.f14078a;
            j.a(str, "数据统计上报成功：" + this.f14082b);
            x.f14079b.set(0);
            e.t.a.d.v.a.i().a(this.f14082b);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onError(Throwable th) {
            super.onError(th);
            j.a(x.f14078a, "数据统计上报失败");
            x.f14079b.incrementAndGet();
            if (x.f14079b.get() >= 3) {
                SensorsDataAPI.t().g();
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            super.onSubscribe(bVar);
            j.a(x.f14078a, "数据统计开始上报：");
        }
    }

    /* compiled from: SensorsDataAPIUtils.java */
    /* loaded from: classes2.dex */
    public static class g extends HttpResultFunction<LogEventConfigEntity> {
    }

    /* compiled from: SensorsDataAPIUtils.java */
    /* loaded from: classes2.dex */
    public static class h extends ServerResultFunction<Object> {
    }

    public static void d(List<JSONObject> list) {
        if (list.size() > 0) {
            ArrayList arrayList = new ArrayList();
            for (JSONObject jSONObject : list) {
                arrayList.add((String) jSONObject.remove("DB_ID_KEY"));
                String str = f14078a;
                j.a(str, "删除不在配置内的数据：" + jSONObject.optString("eventId"));
            }
            e.t.a.d.v.a.i().a(arrayList);
        }
    }

    public static List<String> e(List<LogEventConfigEntity> list) {
        ArrayList arrayList = new ArrayList();
        for (LogEventConfigEntity logEventConfigEntity : list) {
            arrayList.addAll(Arrays.asList(logEventConfigEntity.getEvents().split(",")));
        }
        return arrayList;
    }

    public static void f(List<LogEventConfigEntity> list) {
        if (list != null) {
            int i2 = 0;
            for (LogEventConfigEntity logEventConfigEntity : list) {
                int timeLimit = logEventConfigEntity.getTimeLimit();
                if (i2 == 0) {
                    i2 = timeLimit;
                }
                i2 = Math.min(i2, timeLimit);
            }
            if (i2 > 0) {
                SensorsDataAPI.t().c(i2 * 1000);
            }
        }
    }

    public static void c() {
        e();
        LiveDataEntity g2 = e.t.a.i.h.g();
        if (g2 != null) {
            o.a(g2);
            e.t.a.i.h.a(LiveDataEntity.class);
        }
        AnchorLiveDataEntity f2 = e.t.a.i.h.f();
        if (f2 != null) {
            o.a(f2);
            e.t.a.i.h.a(AnchorLiveDataEntity.class);
        }
    }

    public static void b(List<JSONObject> list, int i2, int i3, String str, Application application) {
        long b2 = m.d(ConstantUtils.UPLOAD_TIME_KEY).b(str);
        if (list.size() >= i3 || System.currentTimeMillis() - b2 >= i2 * 1000) {
            a(list, application);
            m.d(ConstantUtils.UPLOAD_TIME_KEY).b(str, System.currentTimeMillis());
        }
    }

    public static void a(Application application) {
        if (application != null && AppUtils.isEnableLogEventReport() && AppUtils.isEventStatisticsService()) {
            i iVar = new i();
            iVar.a(11);
            iVar.a();
            SensorsDataAPI.a(application, iVar);
            SensorsDataAPI.t().a();
            d();
            LogEventConfigCacheEntity logEventConfigCacheEntity = (LogEventConfigCacheEntity) e.b.a.b.c.c().a(ConstantUtils.LOG_EVENT_KEY, (Parcelable.Creator<Object>) LogEventConfigCacheEntity.CREATOR);
            if (logEventConfigCacheEntity != null) {
                f(logEventConfigCacheEntity.getEventList());
            }
            SensorsDataAPI.t().a(new a(application));
            SensorsDataAPI.t().a(new b(application));
        }
    }

    public static void e() {
        boolean a2 = m.a().a("IsAppInstall", true);
        if (AppUtils.isEnableLogEventReport() && a2) {
            o.c();
            m.a().b("IsAppInstall", false);
        }
    }

    public static void d() {
        if (AppUtils.isEventStatisticsService()) {
            e.t.a.g.g.c().a().getLogEventConfigService(new RequestParams().getDefaultParams()).c(new e()).d(new d()).b(f.a.f0.b.b()).a(f.a.f0.b.b()).a((r) new c(false));
        }
    }

    /* compiled from: SensorsDataAPIUtils.java */
    /* loaded from: classes2.dex */
    public static class a implements e.t.a.d.d {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Application f14080a;

        public a(Application application) {
            this.f14080a = application;
        }

        @Override // e.t.a.d.d
        public String a() {
            return "com.slzhibo.library";
        }

        @Override // e.t.a.d.d
        public JSONObject a(String str) {
            JSONObject jSONObject = new JSONObject();
            String b2 = e.t.a.d.x.c.b(this.f14080a);
            try {
                String str2 = "1";
                jSONObject.put("wifi", "WIFI".equals(b2) ? str2 : "0");
                jSONObject.put("networkType", b2);
                jSONObject.put("openId", UserInfoManager.getInstance().getAppOpenId());
                jSONObject.put("time", String.valueOf(System.currentTimeMillis()));
                jSONObject.put("isFirstDay", String.valueOf(w.b()));
                if (!TextUtils.equals(str, "AppInstall")) {
                    str2 = "0";
                }
                jSONObject.put("isFirstTime", str2);
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
            return jSONObject;
        }

        @Override // e.t.a.d.d
        public void a(String str, JSONObject jSONObject) {
            char c2;
            int hashCode = str.hashCode();
            if (hashCode == 401582162) {
                if (str.equals("AppViewScreen")) {
                    c2 = 2;
                }
                c2 = 65535;
            } else if (hashCode != 1221389025) {
                if (hashCode == 1967735578 && str.equals("AppEnd")) {
                    c2 = 1;
                }
                c2 = 65535;
            } else {
                if (str.equals("AppStart")) {
                    c2 = 0;
                }
                c2 = 65535;
            }
            if (c2 == 0 || c2 == 1) {
                jSONObject.remove("screenName");
                jSONObject.remove("title");
            } else if (c2 == 2) {
                jSONObject.remove("screenName");
            }
        }
    }

    public static void a(List<JSONObject> list, Application application) {
        ArrayList arrayList = new ArrayList();
        for (JSONObject jSONObject : list) {
            arrayList.add((String) jSONObject.remove("DB_ID_KEY"));
        }
        Map<String, Object> b2 = w.b(application);
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("device", new JSONObject(b2));
            jSONObject2.put("events", new JSONArray((Collection) list));
            jSONObject2.put("appId", UserInfoManager.getInstance().getAppId());
            jSONObject2.put("appVersion", w.a(application));
            jSONObject2.put("lib", application.getString(R$string.fq_live_lib));
            jSONObject2.put("libVersion", w.a());
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        j.a(f14078a, (Object) e.t.a.d.x.b.a(jSONObject2.toString()));
        Map<String, Object> map = (Map) GsonUtils.fromJson(jSONObject2.toString(), (Class<Object>) Map.class);
        if (AppUtils.isEventStatisticsService()) {
            e.t.a.g.h.d().a().uploadLogEventService(map).c(new h()).d(new g()).b(f.a.f0.b.b()).a(f.a.f0.b.b()).a((r) new f(false, arrayList));
        }
    }
}
