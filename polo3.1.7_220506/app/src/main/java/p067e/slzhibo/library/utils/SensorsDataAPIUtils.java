package p067e.slzhibo.library.utils;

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
import com.slzhibo.library.model.p017db.AnchorLiveDataEntity;
import com.slzhibo.library.model.p017db.LiveDataEntity;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GsonUtils;
import com.slzhibo.library.utils.UserInfoManager;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p067e.blankj.utilcode.util.CacheDiskUtils;
import p067e.blankj.utilcode.util.LogUtils;
import p067e.blankj.utilcode.util.SPUtils;
import p067e.slzhibo.library.analytics.CustomProperties;
import p067e.slzhibo.library.analytics.GetAnalyticsDataListener;
import p067e.slzhibo.library.analytics.SAConfigOptions;
import p067e.slzhibo.library.analytics.data.DbAdapter;
import p067e.slzhibo.library.analytics.util.JSONUtils;
import p067e.slzhibo.library.analytics.util.NetworkUtils;
import p067e.slzhibo.library.http.EventConfigRetrofit;
import p067e.slzhibo.library.http.EventReportRetrofit;
import io1.reactivex.Observer;
import io1.reactivex.schedulers.Schedulers;
import io1.reactivex.p507y.Disposable;

/* renamed from: e.t.a.i.x */
/* loaded from: classes2.dex */
public class SensorsDataAPIUtils {

    /* renamed from: a */
    public static String f20329a = "SensorsData";

    /* renamed from: b */
    public static AtomicInteger f20330b = new AtomicInteger(0);

    /* compiled from: SensorsDataAPIUtils.java */
    /* renamed from: e.t.a.i.x$b */
    /* loaded from: classes2.dex */
    public static class C6059b implements GetAnalyticsDataListener {

        /* renamed from: a */
        public final /* synthetic */ Application f20332a;

        public C6059b(Application application) {
            this.f20332a = application;
        }

        @Override // p067e.p304t.p305a.p306d.GetAnalyticsDataListener
        /* renamed from: a */
        public void mo1094a(List<JSONObject> list) {
            String str = SensorsDataAPIUtils.f20329a;
            LogUtils.m10313a(str, "rawList = " + list);
            LogEventConfigCacheEntity logEventConfigCacheEntity = (LogEventConfigCacheEntity) CacheDiskUtils.m10387c().m10400a(ConstantUtils.LOG_EVENT_KEY, (Parcelable.Creator<Object>) LogEventConfigCacheEntity.CREATOR);
            if (logEventConfigCacheEntity == null) {
                LogUtils.m10313a(SensorsDataAPIUtils.f20329a, "没有上报配置，就都不上报");
                SensorsDataAPIUtils.m1101d(list);
                return;
            }
            List<LogEventConfigEntity> eventList = logEventConfigCacheEntity.getEventList();
            for (int i = 0; i < eventList.size(); i++) {
                LogEventConfigEntity logEventConfigEntity = eventList.get(i);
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
                    SensorsDataAPIUtils.m1105b(arrayList, timeLimit, quantityLimit, id, this.f20332a);
                }
            }
            SensorsDataAPIUtils.m1101d(list);
        }
    }

    /* compiled from: SensorsDataAPIUtils.java */
    /* renamed from: e.t.a.i.x$c */
    /* loaded from: classes2.dex */
    public static class C6060c extends SimpleRxObserver<List<LogEventConfigEntity>> {
        public C6060c(boolean z) {
            super(z);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onError(Throwable th) {
            super.onError(th);
            LogUtils.m10313a(SensorsDataAPIUtils.f20329a, th.getMessage());
            SensorsDataAPIUtils.m1104c();
        }

        public void accept(List<LogEventConfigEntity> list) {
            LogUtils.m10315a(SensorsDataAPIUtils.f20329a, list);
            LogEventUtils.f20291a = SensorsDataAPIUtils.m1099e(list);
            LogEventConfigCacheEntity logEventConfigCacheEntity = new LogEventConfigCacheEntity();
            logEventConfigCacheEntity.setEventList(list);
            CacheDiskUtils.m10387c().m10398a(ConstantUtils.LOG_EVENT_KEY, (Parcelable) logEventConfigCacheEntity);
            SensorsDataAPIUtils.m1098f(list);
            SensorsDataAPIUtils.m1104c();
        }
    }

    /* compiled from: SensorsDataAPIUtils.java */
    /* renamed from: e.t.a.i.x$d */
    /* loaded from: classes2.dex */
    public static class C6061d extends HttpResultFunction<List<LogEventConfigEntity>> {
    }

    /* compiled from: SensorsDataAPIUtils.java */
    /* renamed from: e.t.a.i.x$e */
    /* loaded from: classes2.dex */
    public static class C6062e extends ServerResultFunction<List<LogEventConfigEntity>> {
    }

    /* compiled from: SensorsDataAPIUtils.java */
    /* renamed from: e.t.a.i.x$f */
    /* loaded from: classes2.dex */
    public static class C6063f extends SimpleRxObserver<Object> {

        /* renamed from: b */
        public final /* synthetic */ List f20333b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6063f(boolean z, List list) {
            super(z);
            this.f20333b = list;
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void accept(Object obj) {
            String str = SensorsDataAPIUtils.f20329a;
            LogUtils.m10313a(str, "数据统计上报成功：" + this.f20333b);
            SensorsDataAPIUtils.f20330b.set(0);
            DbAdapter.m4475i().m4486a(this.f20333b);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onError(Throwable th) {
            super.onError(th);
            LogUtils.m10313a(SensorsDataAPIUtils.f20329a, "数据统计上报失败");
            SensorsDataAPIUtils.f20330b.incrementAndGet();
            if (SensorsDataAPIUtils.f20330b.get() >= 3) {
                SensorsDataAPI.m18441t().mo4539g();
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            super.onSubscribe(bVar);
            LogUtils.m10313a(SensorsDataAPIUtils.f20329a, "数据统计开始上报：");
        }
    }

    /* compiled from: SensorsDataAPIUtils.java */
    /* renamed from: e.t.a.i.x$g */
    /* loaded from: classes2.dex */
    public static class C6064g extends HttpResultFunction<LogEventConfigEntity> {
    }

    /* compiled from: SensorsDataAPIUtils.java */
    /* renamed from: e.t.a.i.x$h */
    /* loaded from: classes2.dex */
    public static class C6065h extends ServerResultFunction<Object> {
    }

    /* renamed from: d */
    public static void m1101d(List<JSONObject> list) {
        if (list.size() > 0) {
            ArrayList arrayList = new ArrayList();
            for (JSONObject jSONObject : list) {
                arrayList.add((String) jSONObject.remove("DB_ID_KEY"));
                String str = f20329a;
                LogUtils.m10313a(str, "删除不在配置内的数据：" + jSONObject.optString("eventId"));
            }
            DbAdapter.m4475i().m4486a(arrayList);
        }
    }

    /* renamed from: e */
    public static List<String> m1099e(List<LogEventConfigEntity> list) {
        ArrayList arrayList = new ArrayList();
        for (LogEventConfigEntity logEventConfigEntity : list) {
            arrayList.addAll(Arrays.asList(logEventConfigEntity.getEvents().split(",")));
        }
        return arrayList;
    }

    /* renamed from: f */
    public static void m1098f(List<LogEventConfigEntity> list) {
        if (list != null) {
            int i = 0;
            for (LogEventConfigEntity logEventConfigEntity : list) {
                int timeLimit = logEventConfigEntity.getTimeLimit();
                if (i == 0) {
                    i = timeLimit;
                }
                i = Math.min(i, timeLimit);
            }
            if (i > 0) {
                SensorsDataAPI.m18441t().mo4544c(i * 1000);
            }
        }
    }

    /* renamed from: c */
    public static void m1104c() {
        m1100e();
        LiveDataEntity g = DBUtils.m1525g();
        if (g != null) {
            LogEventUtils.m1178a(g);
            DBUtils.m1562a(LiveDataEntity.class);
        }
        AnchorLiveDataEntity f = DBUtils.m1527f();
        if (f != null) {
            LogEventUtils.m1179a(f);
            DBUtils.m1562a(AnchorLiveDataEntity.class);
        }
    }

    /* renamed from: b */
    public static void m1105b(List<JSONObject> list, int i, int i2, String str, Application application) {
        long b = SPUtils.m10234d(ConstantUtils.UPLOAD_TIME_KEY).m10242b(str);
        if (list.size() >= i2 || System.currentTimeMillis() - b >= i * 1000) {
            m1108a(list, application);
            SPUtils.m10234d(ConstantUtils.UPLOAD_TIME_KEY).m10240b(str, System.currentTimeMillis());
        }
    }

    /* renamed from: a */
    public static void m1111a(Application application) {
        if (application != null && AppUtils.isEnableLogEventReport() && AppUtils.isEventStatisticsService()) {
            SAConfigOptions iVar = new SAConfigOptions();
            iVar.m4559a(11);
            iVar.m4560a();
            SensorsDataAPI.m18465a(application, iVar);
            SensorsDataAPI.m18441t().mo4453a();
            m1102d();
            LogEventConfigCacheEntity logEventConfigCacheEntity = (LogEventConfigCacheEntity) CacheDiskUtils.m10387c().m10400a(ConstantUtils.LOG_EVENT_KEY, (Parcelable.Creator<Object>) LogEventConfigCacheEntity.CREATOR);
            if (logEventConfigCacheEntity != null) {
                m1098f(logEventConfigCacheEntity.getEventList());
            }
            SensorsDataAPI.m18441t().m18457a(new C6058a(application));
            SensorsDataAPI.m18441t().m18456a(new C6059b(application));
        }
    }

    /* renamed from: e */
    public static void m1100e() {
        boolean a = SPUtils.m10252a().m10244a("IsAppInstall", true);
        if (AppUtils.isEnableLogEventReport() && a) {
            LogEventUtils.m1161c();
            SPUtils.m10252a().m10238b("IsAppInstall", false);
        }
    }

    /* renamed from: d */
    public static void m1102d() {
        if (AppUtils.isEventStatisticsService()) {
            EventConfigRetrofit.m4331c().m4334a().getLogEventConfigService(new RequestParams().getDefaultParams()).m484c(new C6062e()).m479d(new C6061d()).m489b(Schedulers.m549b()).m507a(Schedulers.m549b()).mo118a((Observer) new C6060c(false));
        }
    }

    /* compiled from: SensorsDataAPIUtils.java */
    /* renamed from: e.t.a.i.x$a */
    /* loaded from: classes2.dex */
    public static class C6058a implements CustomProperties {

        /* renamed from: a */
        public final /* synthetic */ Application f20331a;

        public C6058a(Application application) {
            this.f20331a = application;
        }

        @Override // p067e.p304t.p305a.p306d.CustomProperties
        /* renamed from: a */
        public String mo1097a() {
            return "com.slzhibo.library";
        }

        @Override // p067e.p304t.p305a.p306d.CustomProperties
        /* renamed from: a */
        public JSONObject mo1096a(String str) {
            JSONObject jSONObject = new JSONObject();
            String b = NetworkUtils.m4443b(this.f20331a);
            try {
                String str2 = "1";
                jSONObject.put("wifi", "WIFI".equals(b) ? str2 : "0");
                jSONObject.put("networkType", b);
                jSONObject.put("openId", UserInfoManager.getInstance().getAppOpenId());
                jSONObject.put("time", String.valueOf(System.currentTimeMillis()));
                jSONObject.put("isFirstDay", String.valueOf(C6057w.m1114b()));
                if (!TextUtils.equals(str, "AppInstall")) {
                    str2 = "0";
                }
                jSONObject.put("isFirstTime", str2);
            } catch (JSONException e) {
                e.printStackTrace();
            }
            return jSONObject;
        }

        @Override // p067e.p304t.p305a.p306d.CustomProperties
        /* renamed from: a */
        public void mo1095a(String str, JSONObject jSONObject) {
            char c;
            int hashCode = str.hashCode();
            if (hashCode == 401582162) {
                if (str.equals("AppViewScreen")) {
                    c = 2;
                }
                c = 65535;
            } else if (hashCode != 1221389025) {
                if (hashCode == 1967735578 && str.equals("AppEnd")) {
                    c = 1;
                }
                c = 65535;
            } else {
                if (str.equals("AppStart")) {
                    c = 0;
                }
                c = 65535;
            }
            if (c == 0 || c == 1) {
                jSONObject.remove("screenName");
                jSONObject.remove("title");
            } else if (c == 2) {
                jSONObject.remove("screenName");
            }
        }
    }

    /* renamed from: a */
    public static void m1108a(List<JSONObject> list, Application application) {
        ArrayList arrayList = new ArrayList();
        for (JSONObject jSONObject : list) {
            arrayList.add((String) jSONObject.remove("DB_ID_KEY"));
        }
        Map<String, Object> b = C6057w.m1113b(application);
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("device", new JSONObject(b));
            jSONObject2.put("events", new JSONArray((Collection) list));
            jSONObject2.put("appId", UserInfoManager.getInstance().getAppId());
            jSONObject2.put("appVersion", C6057w.m1115a(application));
            jSONObject2.put("lib", application.getString(R$string.fq_live_lib));
            jSONObject2.put("libVersion", C6057w.m1116a());
        } catch (JSONException e) {
            e.printStackTrace();
        }
        LogUtils.m10315a(f20329a, (Object) JSONUtils.m4448a(jSONObject2.toString()));
        Map<String, Object> map = (Map) GsonUtils.fromJson(jSONObject2.toString(), (Class<Object>) Map.class);
        if (AppUtils.isEventStatisticsService()) {
            EventReportRetrofit.m4325d().m4329a().uploadLogEventService(map).m484c(new C6065h()).m479d(new C6064g()).m489b(Schedulers.m549b()).m507a(Schedulers.m549b()).mo118a((Observer) new C6063f(false, arrayList));
        }
    }
}
