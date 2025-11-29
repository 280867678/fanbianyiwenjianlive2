package com.efs.sdk.base.core.config.p301a;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Pair;
import android.webkit.ValueCallback;
import com.efs.sdk.base.IConfigRefreshAction;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.p300c.C4077f;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.core.util.p307a.C4119a;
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
public final class C4084c implements Handler.Callback {

    /* renamed from: a */
    public static final Random f15223a = new Random();

    /* renamed from: b */
    public IConfigRefreshAction f15224b;

    /* renamed from: c */
    public boolean f15225c;

    /* renamed from: d */
    public C4083b f15226d;

    /* renamed from: e */
    public Map<IConfigCallback, String[]> f15227e;

    /* renamed from: f */
    private Handler f15228f;

    /* renamed from: g */
    private SharedPreferences$OnSharedPreferenceChangeListenerC4088e f15229g;

    /* renamed from: h */
    private long f15230h;

    /* renamed from: com.efs.sdk.base.core.config.a.c$a */
    /* loaded from: classes.dex */
    public static class C4086a {

        /* renamed from: a */
        private static final C4084c f15232a = new C4084c((byte) 0);
    }

    private C4084c() {
        this.f15225c = true;
        this.f15227e = new HashMap();
        this.f15228f = new Handler(C4119a.f15295a.getLooper(), this);
        this.f15229g = new SharedPreferences$OnSharedPreferenceChangeListenerC4088e();
        this.f15226d = C4083b.m12638a();
        this.f15230h = ControllerCenter.getGlobalEnvStruct().configRefreshDelayMills;
    }

    /* synthetic */ C4084c(byte b) {
        this();
    }

    /* renamed from: a */
    public static C4084c m12636a() {
        return C4086a.f15232a;
    }

    /* renamed from: a */
    private boolean m12634a(C4083b c4083b) {
        if (this.f15226d.f15216a >= c4083b.f15216a) {
            return true;
        }
        Log.m12571i("efs.config", "current config version (" + this.f15226d.f15216a + ") is older than another (" + c4083b.f15216a + ")");
        return false;
    }

    /* renamed from: e */
    private void m12626e() {
        C4077f c4077f;
        String str;
        c4077f = C4077f.C4079a.f15198a;
        if (!c4077f.m12647a()) {
            str = "has no permission to refresh config from remote";
        } else if (this.f15225c) {
            String refresh = m12624g().refresh();
            Log.m12571i("efs.config", "from server. efs config is ".concat(String.valueOf(refresh)));
            if (TextUtils.isEmpty(refresh)) {
                return;
            }
            m12632a(refresh);
            return;
        } else {
            str = "disable refresh config from remote";
        }
        Log.m12571i("efs.config", str);
    }

    /* renamed from: f */
    private void m12625f() {
        boolean z;
        try {
            z = this.f15229g.m12617a(this.f15226d);
        } catch (Throwable unused) {
            z = false;
        }
        if (!z) {
            this.f15228f.sendEmptyMessageDelayed(3, 3000L);
        }
    }

    /* renamed from: g */
    private IConfigRefreshAction m12624g() {
        IConfigRefreshAction iConfigRefreshAction = this.f15224b;
        return iConfigRefreshAction == null ? C4081a.m12640a() : iConfigRefreshAction;
    }

    /* renamed from: h */
    private boolean m12623h() {
        SharedPreferences$OnSharedPreferenceChangeListenerC4088e.m12616b();
        long j = 0;
        try {
            SharedPreferences$OnSharedPreferenceChangeListenerC4088e sharedPreferences$OnSharedPreferenceChangeListenerC4088e = this.f15229g;
            sharedPreferences$OnSharedPreferenceChangeListenerC4088e.m12615c();
            if (sharedPreferences$OnSharedPreferenceChangeListenerC4088e.f15234a != null) {
                j = sharedPreferences$OnSharedPreferenceChangeListenerC4088e.f15234a.getLong("last_refresh_time", 0L);
            }
        } catch (Throwable unused) {
        }
        return System.currentTimeMillis() - j >= (this.f15226d.f15219d * 60) * 1000;
    }

    /* renamed from: i */
    private void m12622i() {
        try {
            for (ValueCallback<Pair<Message, Message>> valueCallback : ControllerCenter.getGlobalEnvStruct().getCallback(1)) {
                Message obtain = Message.obtain(null, 1, new JSONObject(this.f15226d.f15221f).toString());
                Message obtain2 = Message.obtain();
                valueCallback.onReceiveValue(new Pair<>(obtain, obtain2));
                obtain.recycle();
                obtain2.recycle();
            }
            for (IEfsReporterObserver iEfsReporterObserver : ControllerCenter.getGlobalEnvStruct().getEfsReporterObservers()) {
                iEfsReporterObserver.onConfigChange();
            }
        } catch (Throwable th) {
            Log.m12573e("efs.config", th);
        }
    }

    /* renamed from: a */
    public final String m12631a(boolean z) {
        StringBuilder sb;
        if (z) {
            sb = new StringBuilder(DefaultWebClient.HTTPS_SCHEME);
        } else {
            sb = new StringBuilder();
            sb.append(this.f15226d.f15217b);
        }
        sb.append(this.f15226d.f15218c);
        return sb.toString();
    }

    /* renamed from: a */
    public final void m12635a(int i) {
        if (i <= this.f15226d.f15216a) {
            Log.m12571i("efs.config", "current config version is " + i + ", no need to refresh");
            return;
        }
        Message obtain = Message.obtain();
        obtain.arg1 = i;
        obtain.what = 1;
        this.f15228f.sendMessage(obtain);
    }

    /* renamed from: a */
    public final void m12632a(String str) {
        C4083b m12638a = C4083b.m12638a();
        if (!C4087d.m12620a(str, m12638a)) {
            this.f15228f.sendEmptyMessageDelayed(1, 3000L);
        } else if (m12634a(m12638a)) {
        } else {
            this.f15226d = m12638a;
            m12625f();
            m12622i();
            m12627d();
        }
    }

    /* renamed from: b */
    public final void m12630b() {
        this.f15228f.sendEmptyMessage(0);
        this.f15228f.sendEmptyMessageDelayed(2, this.f15230h);
    }

    /* renamed from: c */
    public final Map<String, String> m12628c() {
        return new HashMap(this.f15226d.f15221f);
    }

    /* renamed from: d */
    public final void m12627d() {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.efs.sdk.base.core.config.a.c.1
            {
                C4084c.this = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    for (IConfigCallback iConfigCallback : C4084c.this.f15227e.keySet()) {
                        String[] strArr = (String[]) C4084c.this.f15227e.get(iConfigCallback);
                        HashMap hashMap = new HashMap();
                        if (strArr != null && strArr.length != 0) {
                            for (String str : strArr) {
                                if (C4084c.this.f15226d.f15221f.containsKey(str)) {
                                    hashMap.put(str, C4084c.this.m12628c().get(str));
                                    Log.m12571i("efs.config", "--->>> configCallback key is " + str + " ## value is " + C4084c.this.m12628c().get(str));
                                }
                            }
                        }
                        iConfigCallback.onChange(hashMap);
                    }
                    C4084c.this.f15227e.clear();
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        C4083b c4083b;
        String str;
        C4077f c4077f;
        int i = message.what;
        if (i != 0) {
            if (i == 1) {
                int i2 = message.arg1;
                if (i2 <= this.f15226d.f15216a) {
                    Log.m12571i("efs.config", "current config version is " + i2 + ", no need to refresh");
                    str = "current config version(" + this.f15226d.f15216a + ") is " + i2 + ", no need to refresh";
                } else {
                    m12626e();
                }
            } else if (i == 2) {
                try {
                    c4077f = C4077f.C4079a.f15198a;
                    if (c4077f.m12647a()) {
                        if (!m12623h()) {
                            Log.m12571i("efs.config", "No update is required, less than 8h since the last update");
                        } else {
                            m12626e();
                        }
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            } else if (i == 3) {
                m12625f();
            }
            return true;
        }
        boolean m12618a = SharedPreferences$OnSharedPreferenceChangeListenerC4088e.m12618a();
        Log.m12571i("efs.config", "delete old config is ".concat(String.valueOf(m12618a)));
        if (m12618a) {
            this.f15228f.sendEmptyMessage(1);
        } else {
            SharedPreferences$OnSharedPreferenceChangeListenerC4088e sharedPreferences$OnSharedPreferenceChangeListenerC4088e = this.f15229g;
            sharedPreferences$OnSharedPreferenceChangeListenerC4088e.m12615c();
            if (sharedPreferences$OnSharedPreferenceChangeListenerC4088e.f15234a == null) {
                c4083b = null;
            } else {
                C4083b m12638a = C4083b.m12638a();
                m12638a.f15216a = sharedPreferences$OnSharedPreferenceChangeListenerC4088e.f15234a.getInt("cver", -1);
                Set<String> keySet = sharedPreferences$OnSharedPreferenceChangeListenerC4088e.f15234a.getAll().keySet();
                HashMap hashMap = new HashMap();
                for (String str2 : keySet) {
                    String string = sharedPreferences$OnSharedPreferenceChangeListenerC4088e.f15234a.getString(str2, "");
                    if (!TextUtils.isEmpty(string)) {
                        hashMap.put(str2, string);
                    }
                }
                m12638a.m12637a(hashMap);
                c4083b = m12638a;
            }
            if (c4083b == null) {
                str = "first load local config false.";
            } else if (m12634a(c4083b)) {
                str = "current config to same.";
            } else {
                this.f15226d = c4083b;
                String str3 = "load config from storage";
                if (-1 != c4083b.f15216a) {
                    m12622i();
                    m12627d();
                    str3 = str3 + " and notify observer";
                }
                Log.m12571i("efs.config", str3);
            }
        }
        return true;
        Log.m12571i("efs.config", str);
        return true;
    }
}
