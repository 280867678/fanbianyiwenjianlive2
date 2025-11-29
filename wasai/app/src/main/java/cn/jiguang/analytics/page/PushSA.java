package cn.jiguang.analytics.page;

import android.app.Application;
import android.app.TabActivity;
import android.content.Context;
import android.text.TextUtils;
import cn.jiguang.p097bc.C1037c;
import cn.jiguang.p098bd.C1050f;
import cn.jiguang.p110bp.AbstractRunnableC1142b;
import cn.jiguang.p110bp.C1146d;
import cn.jiguang.p113d.C1170a;
import cn.jiguang.p116f.C1182b;
import cn.jiguang.p116f.C1189g;
import cn.jiguang.p117g.C1192a;
import cn.jiguang.p117g.C1193b;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class PushSA {
    public static final String CACHE_PATH = "push_stat_cache.json";
    private static final String KEY_SESSION_ID = "session_id";
    public static final String REPORT_ACTIVE_LAUNCH = "active_launch";
    public static final String REPORT_ACTIVE_TERMINATE = "active_terminate";
    private static final String SESSION_END_MILLIS = "cse";
    private static final String SESSION_START_MILLIS = "css";
    private static final String TAG = "PushSA";
    private static volatile PushSA instance = null;
    public static boolean isOnPauseInvoke = false;
    public static boolean isOnResumeInvoke = false;
    private String cur_activity = null;
    private String cur_session_id = null;
    private long interval = 30;
    private long latestResumeTime = 0;
    private long latestPauseTime = 0;
    private boolean firstResume = true;
    private boolean activitySwitch = false;
    private boolean stat_enable = true;
    private long tempTimelong = 0;
    private JSONObject flow_cache = null;
    private final Object cur_session_file_lock = new Object();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: cn.jiguang.analytics.page.PushSA$a */
    /* loaded from: classes.dex */
    public static class C0942a extends AbstractRunnableC1142b {

        /* renamed from: a */
        boolean f5270a;

        /* renamed from: b */
        Context f5271b;

        /* renamed from: c */
        PushSA f5272c;

        public C0942a(boolean z, Context context, PushSA pushSA) {
            this.f5270a = z;
            this.f5271b = context;
            this.f5272c = pushSA;
            this.f5980h = PushSA.TAG;
        }

        @Override // cn.jiguang.p110bp.AbstractRunnableC1142b
        /* renamed from: a */
        public void mo19294a() {
            try {
                if (this.f5270a) {
                    this.f5272c.sendLogRoutine(this.f5271b);
                } else {
                    this.f5272c.saveLogRoutine(this.f5271b);
                }
            } catch (Throwable unused) {
            }
        }
    }

    private PushSA() {
    }

    private void clearCurrentLogFile(Context context) {
        C1050f.m20281a(context, CACHE_PATH, (JSONObject) null);
    }

    private JSONObject createNewSession(Context context, long j) {
        this.cur_session_id = generateSessionID(context, j);
        C1193b.m19321a(context, C1192a.m19335r().m19365a((C1192a<Long>) Long.valueOf(this.latestResumeTime)), C1192a.m19332u().m19365a((C1192a<String>) this.cur_session_id));
        JSONObject jSONObject = new JSONObject();
        try {
            wrapDate(jSONObject);
            C1170a.m19593a(context, jSONObject, REPORT_ACTIVE_LAUNCH);
            jSONObject.put(KEY_SESSION_ID, this.cur_session_id);
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }

    private String generateSessionID(Context context, long j) {
        StringBuilder sb = new StringBuilder();
        String e = C1170a.m19588e(context);
        if (!TextUtils.isEmpty(e)) {
            sb.append(e);
        }
        sb.append(j);
        return C1189g.m19415d(sb.toString());
    }

    private JSONObject getFlowCache(Context context) {
        if (this.flow_cache == null) {
            this.flow_cache = C1170a.m19594a(context, CACHE_PATH);
        }
        return this.flow_cache;
    }

    public static PushSA getInstance() {
        if (instance == null) {
            synchronized (PushSA.class) {
                instance = new PushSA();
            }
        }
        return instance;
    }

    private boolean invokeCheck(Context context, String str) {
        if (!this.stat_enable) {
            C1037c.m20340e(TAG, "stat function has been disabled");
            return false;
        } else if (context == null) {
            C1037c.m20340e(TAG, "context is null");
            return false;
        } else if (!(context instanceof Application)) {
            return true;
        } else {
            C1037c.m20334j(TAG, "Context should be an Activity on this method : " + str);
            return false;
        }
    }

    private boolean isNewSession(Context context) {
        if (this.firstResume) {
            this.firstResume = false;
            C1037c.m20344c(TAG, "statistics start");
            long longValue = ((Long) C1193b.m19325a(context, C1192a.m19333t())).longValue();
            C1037c.m20344c(TAG, "lastPause:" + longValue + ",latestResumeTime:" + this.latestResumeTime + ",interval:" + (this.interval * 1000) + ",a:" + (this.latestResumeTime - longValue));
            if (longValue > 0 && this.latestResumeTime - longValue <= this.interval * 1000) {
                return false;
            }
        } else if (this.latestResumeTime - this.latestPauseTime <= this.interval * 1000) {
            return false;
        }
        return true;
    }

    private void saveCurrentLog(Context context, JSONObject jSONObject) {
        C1050f.m20281a(context, CACHE_PATH, jSONObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void saveLogRoutine(Context context) {
        if (context != null) {
            synchronized (this.cur_session_file_lock) {
                C1193b.m19321a(context, C1192a.m19333t().m19365a((C1192a<Long>) Long.valueOf(this.latestPauseTime)), C1192a.m19334s().m19365a((C1192a<Long>) Long.valueOf(this.latestPauseTime)));
                JSONObject flowCache = getFlowCache(context);
                if (flowCache == null) {
                    flowCache = new JSONObject();
                }
                try {
                    updateFlowInfo(flowCache, context);
                } catch (Exception unused) {
                }
                updateFlowCache(flowCache);
                saveCurrentLog(context, flowCache);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendLogRoutine(Context context) {
        JSONObject flowCache;
        if (isNewSession(context)) {
            C1037c.m20340e(TAG, "new statistics session");
            JSONArray jSONArray = new JSONArray();
            JSONObject createNewSession = createNewSession(context, this.latestResumeTime);
            if (createNewSession != null) {
                jSONArray.put(createNewSession);
            }
            synchronized (this.cur_session_file_lock) {
                flowCache = getFlowCache(context);
                if (flowCache != null && flowCache.length() > 0) {
                    try {
                        C1170a.m19593a(context, flowCache, REPORT_ACTIVE_TERMINATE);
                    } catch (Exception unused) {
                    }
                    clearCurrentLogFile(context);
                    this.flow_cache = null;
                }
            }
            if (flowCache != null && flowCache.length() > 0) {
                jSONArray.put(flowCache);
            }
            C1170a.m19595a(context, jSONArray);
            return;
        }
        this.cur_session_id = (String) C1193b.m19318b(context, C1192a.m19332u());
    }

    private void updateFlowCache(JSONObject jSONObject) {
        this.flow_cache = jSONObject;
    }

    private void updateFlowInfo(JSONObject jSONObject, Context context) {
        long j;
        long longValue = ((Long) C1193b.m19325a(context, C1192a.m19335r())).longValue();
        if (longValue <= 0) {
            long j2 = this.latestPauseTime - this.tempTimelong;
            j = j2 > 0 ? j2 / 1000 : 10L;
            C1193b.m19321a(context, C1192a.m19335r().m19365a((C1192a<Long>) Long.valueOf(this.tempTimelong)));
        } else {
            j = (this.latestPauseTime - longValue) / 1000;
        }
        jSONObject.put("duration", j);
        jSONObject.put("itime", System.currentTimeMillis() / 1000);
        jSONObject.put(KEY_SESSION_ID, this.cur_session_id);
        wrapDate(jSONObject);
    }

    private void wrapDate(JSONObject jSONObject) {
        String a = C1182b.m19466a();
        String str = a.split("_")[0];
        String str2 = a.split("_")[1];
        jSONObject.put("date", str);
        jSONObject.put("time", str2);
    }

    public long getInterval() {
        return this.interval;
    }

    public boolean isStatEnable() {
        return this.stat_enable;
    }

    public void onFragmentPause(Context context, String str) {
        if (!this.activitySwitch) {
            C1037c.m20344c(TAG, "JCoreInterface.onPause() must be called after called JCoreInterface.onResume() in this Activity or Fragment");
            return;
        }
        this.activitySwitch = false;
        String str2 = this.cur_activity;
        if (str2 == null || !str2.equals(str)) {
            C1037c.m20334j(TAG, "page name didn't match the last one passed by onResume");
            return;
        }
        this.latestPauseTime = System.currentTimeMillis();
        final Context applicationContext = context.getApplicationContext();
        try {
            C1146d.m19769a("FUTURE_TASK", new AbstractRunnableC1142b("PushSA#onFragmentPause") { // from class: cn.jiguang.analytics.page.PushSA.2
                @Override // cn.jiguang.p110bp.AbstractRunnableC1142b
                /* renamed from: a */
                public void mo19294a() {
                    try {
                        PushSA.this.saveLogRoutine(applicationContext);
                    } catch (Throwable unused) {
                    }
                }
            });
        } catch (Throwable unused) {
        }
    }

    public void onFragmentResume(Context context, String str) {
        if (this.activitySwitch) {
            C1037c.m20344c(TAG, "JCoreInterface.onResume() must be called after called JCoreInterface.onPause() in last Activity or Fragment");
            return;
        }
        this.activitySwitch = true;
        this.cur_activity = str;
        this.latestResumeTime = System.currentTimeMillis();
        final Context applicationContext = context.getApplicationContext();
        try {
            C1146d.m19769a("FUTURE_TASK", new AbstractRunnableC1142b("PushSA#onFragmentResume") { // from class: cn.jiguang.analytics.page.PushSA.1
                @Override // cn.jiguang.p110bp.AbstractRunnableC1142b
                /* renamed from: a */
                public void mo19294a() {
                    try {
                        PushSA.this.sendLogRoutine(applicationContext);
                    } catch (Throwable unused) {
                    }
                }
            });
        } catch (Throwable unused) {
        }
    }

    public void onKillProcess(Context context) {
        try {
            if (this.cur_activity != null && this.activitySwitch) {
                this.latestPauseTime = System.currentTimeMillis();
                final Context applicationContext = context.getApplicationContext();
                C1146d.m19769a("FUTURE_TASK", new AbstractRunnableC1142b("PushSA#onKillProcess") { // from class: cn.jiguang.analytics.page.PushSA.3
                    @Override // cn.jiguang.p110bp.AbstractRunnableC1142b
                    /* renamed from: a */
                    public void mo19294a() {
                        try {
                            PushSA.this.saveLogRoutine(applicationContext);
                        } catch (Throwable unused) {
                        }
                    }
                });
            }
        } catch (Throwable unused) {
        }
    }

    public void onPause(Context context) {
        if (invokeCheck(context, "onPause")) {
            isOnPauseInvoke = true;
            try {
                TabActivity tabActivity = (TabActivity) context;
                this.activitySwitch = true;
            } catch (ClassCastException unused) {
            } catch (Exception e) {
                e.printStackTrace();
            }
            if (this.activitySwitch) {
                this.activitySwitch = false;
                String str = this.cur_activity;
                if (str == null || !str.equals(context.getClass().getName())) {
                    C1037c.m20340e(TAG, "the activity pass by onPause didn't match last one passed by onResume");
                    return;
                }
                this.latestPauseTime = System.currentTimeMillis();
                this.tempTimelong = this.latestResumeTime;
                try {
                    C1146d.m19769a("FUTURE_TASK", new C0942a(false, context.getApplicationContext(), this));
                } catch (Throwable unused2) {
                }
            }
        }
    }

    public void onResume(Context context) {
        if (invokeCheck(context, "onResume")) {
            isOnResumeInvoke = true;
            try {
                TabActivity tabActivity = (TabActivity) context;
                this.activitySwitch = false;
            } catch (ClassCastException | Exception unused) {
            }
            if (!this.activitySwitch) {
                this.activitySwitch = true;
                this.latestResumeTime = System.currentTimeMillis();
                this.cur_activity = context.getClass().getName();
                try {
                    C1146d.m19769a("FUTURE_TASK", new C0942a(true, context.getApplicationContext(), this));
                } catch (Throwable unused2) {
                }
            }
        }
    }

    public void setInterval(long j) {
        this.interval = j;
    }

    public void setStatEnable(boolean z) {
        this.stat_enable = z;
    }
}
