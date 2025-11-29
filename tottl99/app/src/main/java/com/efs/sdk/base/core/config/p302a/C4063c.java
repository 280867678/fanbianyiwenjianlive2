package com.efs.sdk.base.core.config.p302a;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Pair;
import android.webkit.ValueCallback;
import com.efs.sdk.base.IConfigRefreshAction;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.p301c.C4056f;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.core.util.p308a.C4098a;
import com.efs.sdk.base.observer.IConfigCallback;
import com.efs.sdk.base.observer.IEfsReporterObserver;
import com.just.agentweb.DefaultWebClient;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import org.json.JSONObject;

/* renamed from: com.efs.sdk.base.core.config.a.c */
/* loaded from: classes.dex */
public final class C4063c implements Handler.Callback {

    /* renamed from: a */
    public static final Random f15212a = new Random();

    /* renamed from: b */
    public IConfigRefreshAction f15213b;

    /* renamed from: c */
    public boolean f15214c;

    /* renamed from: d */
    public C4062b f15215d;

    /* renamed from: e */
    public Map<IConfigCallback, String[]> f15216e;

    /* renamed from: f */
    private Handler f15217f;

    /* renamed from: g */
    private SharedPreferences$OnSharedPreferenceChangeListenerC4067e f15218g;

    /* renamed from: h */
    private long f15219h;

    /* renamed from: com.efs.sdk.base.core.config.a.c$a */
    /* loaded from: classes.dex */
    public static class C4065a {

        /* renamed from: a */
        private static final C4063c f15221a = new C4063c((byte) 0);
    }

    private C4063c() {
        this.f15214c = true;
        this.f15216e = new HashMap();
        this.f15217f = new Handler(C4098a.f15284a.getLooper(), this);
        this.f15218g = new SharedPreferences$OnSharedPreferenceChangeListenerC4067e();
        this.f15215d = C4062b.m17789a();
        this.f15219h = ControllerCenter.getGlobalEnvStruct().configRefreshDelayMills;
    }

    /* synthetic */ C4063c(byte b) {
        this();
    }

    /* renamed from: a */
    public static C4063c m17791a() {
        return C4065a.f15221a;
    }

    /* renamed from: a */
    private boolean m17793a(C4062b c4062b) {
        if (this.f15215d.f15205a >= c4062b.f15205a) {
            return true;
        }
        Log.m17864i("efs.config", "current config version (" + this.f15215d.f15205a + ") is older than another (" + c4062b.f15205a + ")");
        return false;
    }

    /* renamed from: e */
    private void m17795e() {
        C4056f c4056f;
        String str;
        c4056f = C4056f.C4058a.f15187a;
        if (!c4056f.mo14432a()) {
            str = "has no permission to refresh config from remote";
        } else if (this.f15214c) {
            String refresh = m17797g().refresh();
            Log.m17864i("efs.config", "from server. efs config is ".concat(String.valueOf(refresh)));
            if (TextUtils.isEmpty(refresh)) {
                return;
            }
            mo14467a(refresh);
            return;
        } else {
            str = "disable refresh config from remote";
        }
        Log.m17864i("efs.config", str);
    }

    /* renamed from: f */
    private void m17796f() {
        boolean z;
        try {
            z = this.f15218g.mo14473a(this.f15215d);
        } catch (Throwable unused) {
            z = false;
        }
        if (!z) {
            this.f15217f.sendEmptyMessageDelayed(3, 3000L);
        }
    }

    /* renamed from: g */
    private IConfigRefreshAction m17797g() {
        IConfigRefreshAction iConfigRefreshAction = this.f15213b;
        return iConfigRefreshAction == null ? C4060a.m17787a() : iConfigRefreshAction;
    }

    /* renamed from: h */
    private boolean m17798h() {
        SharedPreferences$OnSharedPreferenceChangeListenerC4067e.m17810b();
        long j = 0;
        try {
            SharedPreferences$OnSharedPreferenceChangeListenerC4067e sharedPreferences$OnSharedPreferenceChangeListenerC4067e = this.f15218g;
            sharedPreferences$OnSharedPreferenceChangeListenerC4067e.mo14474c();
            if (sharedPreferences$OnSharedPreferenceChangeListenerC4067e.f15223a != null) {
                j = sharedPreferences$OnSharedPreferenceChangeListenerC4067e.f15223a.getLong("last_refresh_time", 0L);
            }
        } catch (Throwable unused) {
        }
        return System.currentTimeMillis() - j >= (this.f15215d.f15208d * 60) * 1000;
    }

    /* renamed from: i */
    private void m17799i() {
        try {
            for (ValueCallback<Pair<Message, Message>> valueCallback : ControllerCenter.getGlobalEnvStruct().getCallback(1)) {
                Message obtain = Message.obtain(null, 1, new JSONObject(this.f15215d.f15210f).toString());
                Message obtain2 = Message.obtain();
                valueCallback.onReceiveValue(new Pair<>(obtain, obtain2));
                obtain.recycle();
                obtain2.recycle();
            }
            for (IEfsReporterObserver iEfsReporterObserver : ControllerCenter.getGlobalEnvStruct().getEfsReporterObservers()) {
                iEfsReporterObserver.onConfigChange();
            }
        } catch (Throwable th) {
            Log.m17862e("efs.config", th);
        }
    }

    /* renamed from: a */
    public final String mo14465a(boolean z) {
        StringBuilder sb;
        if (z) {
            sb = new StringBuilder(DefaultWebClient.HTTPS_SCHEME);
        } else {
            sb = new StringBuilder();
            sb.append(this.f15215d.f15206b);
        }
        sb.append(this.f15215d.f15207c);
        return sb.toString();
    }

    /* renamed from: a */
    public final void mo14466a(int i) {
        if (i <= this.f15215d.f15205a) {
            Log.m17864i("efs.config", "current config version is " + i + ", no need to refresh");
            return;
        }
        Message obtain = Message.obtain();
        obtain.arg1 = i;
        obtain.what = 1;
        this.f15217f.sendMessage(obtain);
    }

    /* renamed from: a */
    public final void mo14467a(String str) {
        C4062b m17789a = C4062b.m17789a();
        if (!C4066d.m17808a(str, m17789a)) {
            this.f15217f.sendEmptyMessageDelayed(1, 3000L);
        } else if (m17793a(m17789a)) {
        } else {
            this.f15215d = m17789a;
            m17796f();
            m17799i();
            mo14470d();
        }
    }

    /* renamed from: b */
    public final void mo14468b() {
        this.f15217f.sendEmptyMessage(0);
        this.f15217f.sendEmptyMessageDelayed(2, this.f15219h);
    }

    /* renamed from: c */
    public final Map<String, String> mo14469c() {
        return new HashMap(this.f15215d.f15210f);
    }

    /* renamed from: d */
    public final void mo14470d() {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.efs.sdk.base.core.config.a.c.1
            {
                C4063c.this = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    for (IConfigCallback iConfigCallback : C4063c.this.f15216e.keySet()) {
                        String[] strArr = (String[]) C4063c.this.f15216e.get(iConfigCallback);
                        HashMap hashMap = new HashMap();
                        if (strArr != null && strArr.length != 0) {
                            for (String str : strArr) {
                                if (C4063c.this.f15215d.f15210f.containsKey(str)) {
                                    hashMap.put(str, C4063c.this.mo14469c().get(str));
                                    Log.m17864i("efs.config", "--->>> configCallback key is " + str + " ## value is " + C4063c.this.mo14469c().get(str));
                                }
                            }
                        }
                        iConfigCallback.onChange(hashMap);
                    }
                    C4063c.this.f15216e.clear();
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        C4062b c4062b;
        String str;
        C4056f c4056f;
        int i = message.what;
        if (i != 0) {
            if (i == 1) {
                int i2 = message.arg1;
                if (i2 <= this.f15215d.f15205a) {
                    Log.m17864i("efs.config", "current config version is " + i2 + ", no need to refresh");
                    str = "current config version(" + this.f15215d.f15205a + ") is " + i2 + ", no need to refresh";
                } else {
                    m17795e();
                }
            } else if (i == 2) {
                try {
                    c4056f = C4056f.C4058a.f15187a;
                    if (c4056f.mo14432a()) {
                        if (!m17798h()) {
                            Log.m17864i("efs.config", "No update is required, less than 8h since the last update");
                        } else {
                            m17795e();
                        }
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            } else if (i == 3) {
                m17796f();
            }
            return true;
        }
        boolean m17809a = SharedPreferences$OnSharedPreferenceChangeListenerC4067e.m17809a();
        Log.m17864i("efs.config", "delete old config is ".concat(String.valueOf(m17809a)));
        if (m17809a) {
            this.f15217f.sendEmptyMessage(1);
        } else {
            SharedPreferences$OnSharedPreferenceChangeListenerC4067e sharedPreferences$OnSharedPreferenceChangeListenerC4067e = this.f15218g;
            sharedPreferences$OnSharedPreferenceChangeListenerC4067e.mo14474c();
            if (sharedPreferences$OnSharedPreferenceChangeListenerC4067e.f15223a == null) {
                c4062b = null;
            } else {
                C4062b m17789a = C4062b.m17789a();
                m17789a.f15205a = sharedPreferences$OnSharedPreferenceChangeListenerC4067e.f15223a.getInt("cver", -1);
                Set<String> keySet = sharedPreferences$OnSharedPreferenceChangeListenerC4067e.f15223a.getAll().keySet();
                HashMap hashMap = new HashMap();
                for (String str2 : keySet) {
                    String string = sharedPreferences$OnSharedPreferenceChangeListenerC4067e.f15223a.getString(str2, "");
                    if (!TextUtils.isEmpty(string)) {
                        hashMap.put(str2, string);
                    }
                }
                m17789a.mo14464a(hashMap);
                c4062b = m17789a;
            }
            if (c4062b == null) {
                str = "first load local config false.";
            } else if (m17793a(c4062b)) {
                str = "current config to same.";
            } else {
                this.f15215d = c4062b;
                String str3 = "load config from storage";
                if (-1 != c4062b.f15205a) {
                    m17799i();
                    mo14470d();
                    str3 = str3 + " and notify observer";
                }
                Log.m17864i("efs.config", str3);
            }
        }
        return true;
        Log.m17864i("efs.config", str);
        return true;
    }
}
