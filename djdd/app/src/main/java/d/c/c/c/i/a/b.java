package d.c.c.c.i.a;

import a.b.a.g0;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: ActivityDataManager.java */
/* loaded from: classes.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    private Application f7568a;

    /* renamed from: b  reason: collision with root package name */
    private Context f7569b;

    /* renamed from: g  reason: collision with root package name */
    private String f7574g;

    /* renamed from: h  reason: collision with root package name */
    private long f7575h;

    /* renamed from: i  reason: collision with root package name */
    private String f7576i;

    /* renamed from: j  reason: collision with root package name */
    private long f7577j;

    /* renamed from: k  reason: collision with root package name */
    private String f7578k;
    private long l;
    private String m;
    private long n;
    private String o;
    private long p;
    private int q;

    /* renamed from: c  reason: collision with root package name */
    private List<String> f7570c = new ArrayList();

    /* renamed from: d  reason: collision with root package name */
    private List<Long> f7571d = new ArrayList();

    /* renamed from: e  reason: collision with root package name */
    private List<String> f7572e = new ArrayList();

    /* renamed from: f  reason: collision with root package name */
    private List<Long> f7573f = new ArrayList();
    private final Application.ActivityLifecycleCallbacks r = new a();

    /* compiled from: ActivityDataManager.java */
    /* loaded from: classes.dex */
    class a implements Application.ActivityLifecycleCallbacks {
        a() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            b.this.f7574g = activity.getClass().getName();
            b.this.f7575h = System.currentTimeMillis();
            b.this.f7570c.add(b.this.f7574g);
            b.this.f7571d.add(Long.valueOf(b.this.f7575h));
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            String name = activity.getClass().getName();
            int indexOf = b.this.f7570c.indexOf(name);
            if (indexOf > -1 && indexOf < b.this.f7570c.size()) {
                b.this.f7570c.remove(indexOf);
                b.this.f7571d.remove(indexOf);
            }
            b.this.f7572e.add(name);
            b.this.f7573f.add(Long.valueOf(System.currentTimeMillis()));
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            b.this.m = activity.getClass().getName();
            b.this.n = System.currentTimeMillis();
            b.f(b.this);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            b.this.f7578k = activity.getClass().getName();
            b.this.l = System.currentTimeMillis();
            b.e(b.this);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            b.this.f7576i = activity.getClass().getName();
            b.this.f7577j = System.currentTimeMillis();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            b.this.o = activity.getClass().getName();
            b.this.p = System.currentTimeMillis();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(@g0 Context context) {
        this.f7569b = context;
        if (this.f7569b instanceof Application) {
            this.f7568a = (Application) context;
        }
        c();
    }

    static /* synthetic */ int e(b bVar) {
        int i2 = bVar.q;
        bVar.q = i2 + 1;
        return i2;
    }

    static /* synthetic */ int f(b bVar) {
        int i2 = bVar.q;
        bVar.q = i2 - 1;
        return i2;
    }

    private JSONObject a(String str, long j2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("name", str);
            jSONObject.put("time", j2);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return jSONObject;
    }

    private void c() {
        Application application;
        if (Build.VERSION.SDK_INT >= 14 && (application = this.f7568a) != null) {
            application.registerActivityLifecycleCallbacks(this.r);
        }
    }

    private JSONArray d() {
        JSONArray jSONArray = new JSONArray();
        List<String> list = this.f7570c;
        if (list != null && !list.isEmpty()) {
            for (int i2 = 0; i2 < this.f7570c.size(); i2++) {
                try {
                    jSONArray.put(a(this.f7570c.get(i2), this.f7571d.get(i2).longValue()));
                } catch (Throwable unused) {
                }
            }
        }
        return jSONArray;
    }

    private JSONArray e() {
        JSONArray jSONArray = new JSONArray();
        List<String> list = this.f7572e;
        if (list != null && !list.isEmpty()) {
            for (int i2 = 0; i2 < this.f7572e.size(); i2++) {
                try {
                    jSONArray.put(a(this.f7572e.get(i2), this.f7573f.get(i2).longValue()));
                } catch (Throwable unused) {
                }
            }
        }
        return jSONArray;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0024 A[Catch: Exception -> 0x0077, TryCatch #0 {Exception -> 0x0077, blocks: (B:3:0x0005, B:6:0x0012, B:9:0x001a, B:10:0x001e, B:12:0x0024, B:14:0x002c, B:16:0x0031), top: B:20:0x0005 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public org.json.JSONArray b() {
        /*
            r6 = this;
            org.json.JSONArray r0 = new org.json.JSONArray
            r0.<init>()
            android.content.Context r1 = r6.f7569b     // Catch: Exception -> 0x0077
            java.lang.String r2 = "activity"
            java.lang.Object r1 = r1.getSystemService(r2)     // Catch: Exception -> 0x0077
            android.app.ActivityManager r1 = (android.app.ActivityManager) r1     // Catch: Exception -> 0x0077
            if (r1 != 0) goto L_0x0012
            return r0
        L_0x0012:
            r2 = 5
            java.util.List r1 = r1.getRunningTasks(r2)     // Catch: Exception -> 0x0077
            if (r1 != 0) goto L_0x001a
            return r0
        L_0x001a:
            java.util.Iterator r1 = r1.iterator()     // Catch: Exception -> 0x0077
        L_0x001e:
            boolean r2 = r1.hasNext()     // Catch: Exception -> 0x0077
            if (r2 == 0) goto L_0x0077
            java.lang.Object r2 = r1.next()     // Catch: Exception -> 0x0077
            android.app.ActivityManager$RunningTaskInfo r2 = (android.app.ActivityManager.RunningTaskInfo) r2     // Catch: Exception -> 0x0077
            if (r2 == 0) goto L_0x001e
            android.content.ComponentName r3 = r2.baseActivity     // Catch: Exception -> 0x0077
            if (r3 != 0) goto L_0x0031
            goto L_0x001e
        L_0x0031:
            org.json.JSONObject r3 = new org.json.JSONObject     // Catch: JSONException -> 0x001e, Exception -> 0x0077
            r3.<init>()     // Catch: JSONException -> 0x001e, Exception -> 0x0077
            java.lang.String r4 = "id"
            int r5 = r2.id     // Catch: JSONException -> 0x001e, Exception -> 0x0077
            r3.put(r4, r5)     // Catch: JSONException -> 0x001e, Exception -> 0x0077
            java.lang.String r4 = "package_name"
            android.content.ComponentName r5 = r2.baseActivity     // Catch: JSONException -> 0x001e, Exception -> 0x0077
            java.lang.String r5 = r5.getPackageName()     // Catch: JSONException -> 0x001e, Exception -> 0x0077
            r3.put(r4, r5)     // Catch: JSONException -> 0x001e, Exception -> 0x0077
            java.lang.String r4 = "description"
            java.lang.CharSequence r5 = r2.description     // Catch: JSONException -> 0x001e, Exception -> 0x0077
            r3.put(r4, r5)     // Catch: JSONException -> 0x001e, Exception -> 0x0077
            java.lang.String r4 = "number_of_activities"
            int r5 = r2.numActivities     // Catch: JSONException -> 0x001e, Exception -> 0x0077
            r3.put(r4, r5)     // Catch: JSONException -> 0x001e, Exception -> 0x0077
            java.lang.String r4 = "number_of_running_activities"
            int r5 = r2.numRunning     // Catch: JSONException -> 0x001e, Exception -> 0x0077
            r3.put(r4, r5)     // Catch: JSONException -> 0x001e, Exception -> 0x0077
            java.lang.String r4 = "topActivity"
            android.content.ComponentName r5 = r2.topActivity     // Catch: JSONException -> 0x001e, Exception -> 0x0077
            java.lang.String r5 = r5.toString()     // Catch: JSONException -> 0x001e, Exception -> 0x0077
            r3.put(r4, r5)     // Catch: JSONException -> 0x001e, Exception -> 0x0077
            java.lang.String r4 = "baseActivity"
            android.content.ComponentName r2 = r2.baseActivity     // Catch: JSONException -> 0x001e, Exception -> 0x0077
            java.lang.String r2 = r2.toString()     // Catch: JSONException -> 0x001e, Exception -> 0x0077
            r3.put(r4, r2)     // Catch: JSONException -> 0x001e, Exception -> 0x0077
            r0.put(r3)     // Catch: JSONException -> 0x001e, Exception -> 0x0077
            goto L_0x001e
        L_0x0077:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: d.c.c.c.i.a.b.b():org.json.JSONArray");
    }

    public JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("last_create_activity", a(this.f7574g, this.f7575h));
            jSONObject.put("last_start_activity", a(this.f7576i, this.f7577j));
            jSONObject.put("last_resume_activity", a(this.f7578k, this.l));
            jSONObject.put("last_pause_activity", a(this.m, this.n));
            jSONObject.put("last_stop_activity", a(this.o, this.p));
            jSONObject.put("alive_activities", d());
            jSONObject.put("finish_activities", e());
        } catch (JSONException unused) {
        }
        return jSONObject;
    }
}
