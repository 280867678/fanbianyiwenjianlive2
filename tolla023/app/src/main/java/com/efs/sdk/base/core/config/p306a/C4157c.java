package com.efs.sdk.base.core.config.p306a;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Pair;
import android.webkit.ValueCallback;
import com.efs.sdk.base.IConfigRefreshAction;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.p305c.C4150f;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.core.util.p312a.C4192a;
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
public final class C4157c implements Handler.Callback {

    /* renamed from: a */
    public static final Random f15396a = new Random();

    /* renamed from: b */
    public IConfigRefreshAction f15397b;

    /* renamed from: c */
    public boolean f15398c;

    /* renamed from: d */
    public C4156b f15399d;

    /* renamed from: e */
    public Map<IConfigCallback, String[]> f15400e;

    /* renamed from: f */
    private Handler f15401f;

    /* renamed from: g */
    private SharedPreferences$OnSharedPreferenceChangeListenerC4161e f15402g;

    /* renamed from: h */
    private long f15403h;

    /* renamed from: com.efs.sdk.base.core.config.a.c$a */
    /* loaded from: classes.dex */
    public static class C4159a {

        /* renamed from: a */
        private static final C4157c f15405a = new C4157c((byte) 0);
    }

    private C4157c() {
        this.f15398c = true;
        this.f15400e = new HashMap();
        this.f15401f = new Handler(C4192a.f15468a.getLooper(), this);
        this.f15402g = new SharedPreferences$OnSharedPreferenceChangeListenerC4161e();
        this.f15399d = C4156b.m13549a();
        this.f15403h = ControllerCenter.getGlobalEnvStruct().configRefreshDelayMills;
    }

    /* synthetic */ C4157c(byte b) {
        this();
    }

    /* renamed from: a */
    public static C4157c m13547a() {
        return C4159a.f15405a;
    }

    /* renamed from: a */
    private boolean m13545a(C4156b c4156b) {
        if (this.f15399d.f15389a >= c4156b.f15389a) {
            return true;
        }
        Log.m13482i("efs.config", "current config version (" + this.f15399d.f15389a + ") is older than another (" + c4156b.f15389a + ")");
        return false;
    }

    /* renamed from: e */
    private void m13537e() {
        C4150f c4150f;
        String str;
        c4150f = C4150f.C4152a.f15371a;
        if (!c4150f.m13558a()) {
            str = "has no permission to refresh config from remote";
        } else if (this.f15398c) {
            String refresh = m13535g().refresh();
            Log.m13482i("efs.config", "from server. efs config is ".concat(String.valueOf(refresh)));
            if (TextUtils.isEmpty(refresh)) {
                return;
            }
            m13543a(refresh);
            return;
        } else {
            str = "disable refresh config from remote";
        }
        Log.m13482i("efs.config", str);
    }

    /* renamed from: f */
    private void m13536f() {
        boolean z;
        try {
            z = this.f15402g.m13528a(this.f15399d);
        } catch (Throwable unused) {
            z = false;
        }
        if (!z) {
            this.f15401f.sendEmptyMessageDelayed(3, 3000L);
        }
    }

    /* renamed from: g */
    private IConfigRefreshAction m13535g() {
        IConfigRefreshAction iConfigRefreshAction = this.f15397b;
        return iConfigRefreshAction == null ? C4154a.m13551a() : iConfigRefreshAction;
    }

    /* renamed from: h */
    private boolean m13534h() {
        SharedPreferences$OnSharedPreferenceChangeListenerC4161e.m13527b();
        long j = 0;
        try {
            SharedPreferences$OnSharedPreferenceChangeListenerC4161e sharedPreferences$OnSharedPreferenceChangeListenerC4161e = this.f15402g;
            sharedPreferences$OnSharedPreferenceChangeListenerC4161e.m13526c();
            if (sharedPreferences$OnSharedPreferenceChangeListenerC4161e.f15407a != null) {
                j = sharedPreferences$OnSharedPreferenceChangeListenerC4161e.f15407a.getLong("last_refresh_time", 0L);
            }
        } catch (Throwable unused) {
        }
        return System.currentTimeMillis() - j >= (this.f15399d.f15392d * 60) * 1000;
    }

    /* renamed from: i */
    private void m13533i() {
        try {
            for (ValueCallback<Pair<Message, Message>> valueCallback : ControllerCenter.getGlobalEnvStruct().getCallback(1)) {
                Message obtain = Message.obtain(null, 1, new JSONObject(this.f15399d.f15394f).toString());
                Message obtain2 = Message.obtain();
                valueCallback.onReceiveValue(new Pair<>(obtain, obtain2));
                obtain.recycle();
                obtain2.recycle();
            }
            for (IEfsReporterObserver iEfsReporterObserver : ControllerCenter.getGlobalEnvStruct().getEfsReporterObservers()) {
                iEfsReporterObserver.onConfigChange();
            }
        } catch (Throwable th) {
            Log.m13484e("efs.config", th);
        }
    }

    /* renamed from: a */
    public final String m13542a(boolean z) {
        StringBuilder sb;
        if (z) {
            sb = new StringBuilder(DefaultWebClient.HTTPS_SCHEME);
        } else {
            sb = new StringBuilder();
            sb.append(this.f15399d.f15390b);
        }
        sb.append(this.f15399d.f15391c);
        return sb.toString();
    }

    /* renamed from: a */
    public final void m13546a(int i) {
        if (i <= this.f15399d.f15389a) {
            Log.m13482i("efs.config", "current config version is " + i + ", no need to refresh");
            return;
        }
        Message obtain = Message.obtain();
        obtain.arg1 = i;
        obtain.what = 1;
        this.f15401f.sendMessage(obtain);
    }

    /* renamed from: a */
    public final void m13543a(String str) {
        C4156b m13549a = C4156b.m13549a();
        if (!C4160d.m13531a(str, m13549a)) {
            this.f15401f.sendEmptyMessageDelayed(1, 3000L);
        } else if (m13545a(m13549a)) {
        } else {
            this.f15399d = m13549a;
            m13536f();
            m13533i();
            m13538d();
        }
    }

    /* renamed from: b */
    public final void m13541b() {
        this.f15401f.sendEmptyMessage(0);
        this.f15401f.sendEmptyMessageDelayed(2, this.f15403h);
    }

    /* renamed from: c */
    public final Map<String, String> m13539c() {
        return new HashMap(this.f15399d.f15394f);
    }

    /* renamed from: d */
    public final void m13538d() {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.efs.sdk.base.core.config.a.c.1
            {
                C4157c.this = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    for (IConfigCallback iConfigCallback : C4157c.this.f15400e.keySet()) {
                        String[] strArr = (String[]) C4157c.this.f15400e.get(iConfigCallback);
                        HashMap hashMap = new HashMap();
                        if (strArr != null && strArr.length != 0) {
                            for (String str : strArr) {
                                if (C4157c.this.f15399d.f15394f.containsKey(str)) {
                                    hashMap.put(str, C4157c.this.m13539c().get(str));
                                    Log.m13482i("efs.config", "--->>> configCallback key is " + str + " ## value is " + C4157c.this.m13539c().get(str));
                                }
                            }
                        }
                        iConfigCallback.onChange(hashMap);
                    }
                    C4157c.this.f15400e.clear();
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        C4156b c4156b;
        String str;
        C4150f c4150f;
        int i = message.what;
        if (i != 0) {
            if (i == 1) {
                int i2 = message.arg1;
                if (i2 <= this.f15399d.f15389a) {
                    Log.m13482i("efs.config", "current config version is " + i2 + ", no need to refresh");
                    str = "current config version(" + this.f15399d.f15389a + ") is " + i2 + ", no need to refresh";
                } else {
                    m13537e();
                }
            } else if (i == 2) {
                try {
                    c4150f = C4150f.C4152a.f15371a;
                    if (c4150f.m13558a()) {
                        if (!m13534h()) {
                            Log.m13482i("efs.config", "No update is required, less than 8h since the last update");
                        } else {
                            m13537e();
                        }
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            } else if (i == 3) {
                m13536f();
            }
            return true;
        }
        boolean m13529a = SharedPreferences$OnSharedPreferenceChangeListenerC4161e.m13529a();
        Log.m13482i("efs.config", "delete old config is ".concat(String.valueOf(m13529a)));
        if (m13529a) {
            this.f15401f.sendEmptyMessage(1);
        } else {
            SharedPreferences$OnSharedPreferenceChangeListenerC4161e sharedPreferences$OnSharedPreferenceChangeListenerC4161e = this.f15402g;
            sharedPreferences$OnSharedPreferenceChangeListenerC4161e.m13526c();
            if (sharedPreferences$OnSharedPreferenceChangeListenerC4161e.f15407a == null) {
                c4156b = null;
            } else {
                C4156b m13549a = C4156b.m13549a();
                m13549a.f15389a = sharedPreferences$OnSharedPreferenceChangeListenerC4161e.f15407a.getInt("cver", -1);
                Set<String> keySet = sharedPreferences$OnSharedPreferenceChangeListenerC4161e.f15407a.getAll().keySet();
                HashMap hashMap = new HashMap();
                for (String str2 : keySet) {
                    String string = sharedPreferences$OnSharedPreferenceChangeListenerC4161e.f15407a.getString(str2, "");
                    if (!TextUtils.isEmpty(string)) {
                        hashMap.put(str2, string);
                    }
                }
                m13549a.m13548a(hashMap);
                c4156b = m13549a;
            }
            if (c4156b == null) {
                str = "first load local config false.";
            } else if (m13545a(c4156b)) {
                str = "current config to same.";
            } else {
                this.f15399d = c4156b;
                String str3 = "load config from storage";
                if (-1 != c4156b.f15389a) {
                    m13533i();
                    m13538d();
                    str3 = str3 + " and notify observer";
                }
                Log.m13482i("efs.config", str3);
            }
        }
        return true;
        Log.m13482i("efs.config", str);
        return true;
    }
}
