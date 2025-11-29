package com.efs.sdk.base.core.controller;

import android.content.IntentFilter;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.os.Process;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Pair;
import android.webkit.ValueCallback;
import com.efs.sdk.base.BuildConfig;
import com.efs.sdk.base.EfsReporter;
import com.efs.sdk.base.core.config.C4080a;
import com.efs.sdk.base.core.config.C4089b;
import com.efs.sdk.base.core.config.GlobalEnvStruct;
import com.efs.sdk.base.core.config.p301a.C4084c;
import com.efs.sdk.base.core.controller.p302a.RunnableC4092a;
import com.efs.sdk.base.core.p298a.C4049a;
import com.efs.sdk.base.core.p300c.C4077f;
import com.efs.sdk.base.core.p300c.HandlerC4074d;
import com.efs.sdk.base.core.p303d.C4094b;
import com.efs.sdk.base.core.p304e.C4106d;
import com.efs.sdk.base.core.p306f.C4110b;
import com.efs.sdk.base.core.p306f.C4111c;
import com.efs.sdk.base.core.p306f.C4114f;
import com.efs.sdk.base.core.util.C4133d;
import com.efs.sdk.base.core.util.C4134e;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.core.util.NetworkUtil;
import com.efs.sdk.base.core.util.PackageUtil;
import com.efs.sdk.base.core.util.p307a.C4119a;
import com.efs.sdk.base.core.util.p307a.C4122d;
import com.efs.sdk.base.http.HttpResponse;
import com.efs.sdk.base.protocol.ILogProtocol;
import com.umeng.umcrash.UMCrash;
import java.io.File;
import java.util.HashMap;
import java.util.Locale;
import java.util.TimeZone;

/* loaded from: classes.dex */
public class ControllerCenter implements Handler.Callback {

    /* renamed from: h */
    private static GlobalEnvStruct f15238h;

    /* renamed from: a */
    private int f15239a = 0;

    /* renamed from: b */
    private final int f15240b = 0;

    /* renamed from: c */
    private final int f15241c = 1;

    /* renamed from: d */
    private final int f15242d = 2;

    /* renamed from: e */
    private final int f15243e = 3;

    /* renamed from: f */
    private volatile boolean f15244f = false;

    /* renamed from: g */
    private RunnableC4092a f15245g;

    /* renamed from: i */
    private Handler f15246i;

    public ControllerCenter(EfsReporter.Builder builder) {
        f15238h = builder.getGlobalEnvStruct();
        Handler handler = new Handler(C4119a.f15295a.getLooper(), this);
        this.f15246i = handler;
        handler.sendEmptyMessage(0);
    }

    /* renamed from: a */
    private void m12611a() {
        if (this.f15245g == null) {
            this.f15245g = new RunnableC4092a();
        }
        try {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            f15238h.mAppContext.registerReceiver(this.f15245g, intentFilter);
        } catch (Throwable th) {
            Log.m12562w("efs.base", "register network change receiver error", th);
            int i = this.f15239a + 1;
            this.f15239a = i;
            if (i >= 3) {
                return;
            }
            this.f15246i.sendEmptyMessageDelayed(3, 6000L);
        }
    }

    /* renamed from: a */
    static /* synthetic */ void m12610a(ILogProtocol iLogProtocol) {
        for (ValueCallback<Pair<Message, Message>> valueCallback : getGlobalEnvStruct().getCallback(9)) {
            HashMap hashMap = new HashMap(4);
            hashMap.put("log_type", iLogProtocol.getLogType());
            hashMap.put("log_data", iLogProtocol.generateString());
            hashMap.put("link_key", iLogProtocol.getLinkKey());
            hashMap.put("link_id", iLogProtocol.getLinkId());
            Message obtain = Message.obtain(null, 9, hashMap);
            Message obtain2 = Message.obtain();
            valueCallback.onReceiveValue(new Pair<>(obtain, obtain2));
            obtain.recycle();
            obtain2.recycle();
        }
    }

    /* renamed from: b */
    private void m12609b(final ILogProtocol iLogProtocol) {
        if (iLogProtocol == null) {
            return;
        }
        C4122d.m12550a(new Runnable() { // from class: com.efs.sdk.base.core.controller.ControllerCenter.1
            {
                ControllerCenter.this = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                C4089b c4089b;
                final C4106d c4106d;
                try {
                    ILogProtocol iLogProtocol2 = iLogProtocol;
                    c4089b = C4089b.C4090a.f15237a;
                    iLogProtocol2.insertGlobal(c4089b.f15235a);
                    if (!"wa".equalsIgnoreCase(iLogProtocol.getLogType())) {
                        ControllerCenter.m12610a(iLogProtocol);
                    }
                    if (!ControllerCenter.getGlobalEnvStruct().isEnableSendLog()) {
                        return;
                    }
                    final C4094b m12606a = C4094b.m12606a(iLogProtocol);
                    c4106d = C4106d.C4108a.f15269a;
                    C4122d.m12550a(new Runnable() { // from class: com.efs.sdk.base.core.e.d.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            c4106d.f15266a.m12599a(m12606a);
                        }
                    });
                } catch (Throwable th) {
                    Log.m12574e("efs.base", "log send error", th);
                }
            }
        });
    }

    public static GlobalEnvStruct getGlobalEnvStruct() {
        return f15238h;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x01a5 A[Catch: all -> 0x01c0, TryCatch #0 {all -> 0x01c0, blocks: (B:22:0x016e, B:25:0x0180, B:26:0x0184, B:27:0x019b, B:29:0x01a5, B:30:0x01ae, B:41:0x0188, B:43:0x0190, B:44:0x0196), top: B:21:0x016e }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x01e6  */
    @Override // android.os.Handler.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean handleMessage(Message message) {
        C4089b c4089b;
        C4114f c4114f;
        boolean isIntl;
        String str;
        C4114f c4114f2;
        String[] networkAccessMode;
        C4080a c4080a;
        String str2;
        C4077f unused;
        int i = message.what;
        if (i == 0) {
            c4089b = C4089b.C4090a.f15237a;
            C4080a c4080a2 = new C4080a();
            c4089b.f15235a = c4080a2;
            c4080a2.m12642a("appid", getGlobalEnvStruct().getAppid());
            int m12514a = C4133d.m12514a();
            c4089b.f15235a.m12642a("pid", Integer.valueOf(m12514a));
            c4089b.f15235a.m12642a("ps", C4133d.m12513a(m12514a));
            String m12510a = C4134e.m12510a(c4089b.f15236b);
            c4089b.f15235a.m12642a("wid", m12510a);
            if (TextUtils.isEmpty(getGlobalEnvStruct().getUid())) {
                c4089b.f15235a.m12642a("uid", m12510a);
            } else {
                c4089b.f15235a.m12642a("uid", getGlobalEnvStruct().getUid());
            }
            C4080a c4080a3 = c4089b.f15235a;
            C4049a.m12693a();
            c4080a3.m12642a("stime", Long.valueOf(C4049a.m12689b() - Process.getElapsedCpuTime()));
            c4089b.f15235a.m12642a("pkg", PackageUtil.getPackageName(c4089b.f15236b));
            c4089b.f15235a.m12642a("ver", PackageUtil.getAppVersionName(c4089b.f15236b));
            c4089b.f15235a.m12642a("vcode", PackageUtil.getAppVersionCode(c4089b.f15236b));
            c4089b.f15235a.m12642a("sdk_ver", BuildConfig.VERSION_NAME);
            c4089b.f15235a.m12642a("brand", Build.BRAND.toLowerCase());
            C4080a c4080a4 = c4089b.f15235a;
            String str3 = Build.MODEL;
            c4080a4.m12642a("model", str3 == null ? "unknown" : str3.replace(" ", "-").replace("_", "-").toLowerCase());
            c4089b.f15235a.m12642a("build_model", str3);
            DisplayMetrics displayMetrics = c4089b.f15236b.getResources().getDisplayMetrics();
            c4089b.f15235a.m12642a("dsp_w", Integer.valueOf(displayMetrics.widthPixels));
            c4089b.f15235a.m12642a("dsp_h", Integer.valueOf(displayMetrics.heightPixels));
            c4089b.f15235a.m12642a("fr", "android");
            c4089b.f15235a.m12642a("rom", Build.VERSION.RELEASE);
            c4089b.f15235a.m12642a("sdk", Integer.valueOf(Build.VERSION.SDK_INT));
            c4089b.f15235a.m12642a("lang", Locale.getDefault().getLanguage());
            c4089b.f15235a.m12642a("tzone", TimeZone.getDefault().getID());
            c4089b.f15235a.m12642a("net", NetworkUtil.getNetworkType(c4089b.f15236b));
            try {
                networkAccessMode = NetworkUtil.getNetworkAccessMode(c4089b.f15236b);
            } catch (Throwable th) {
                th.printStackTrace();
            }
            if ("Wi-Fi".equals(networkAccessMode[0])) {
                c4080a = c4089b.f15235a;
                str2 = NetworkUtil.NETWORK_TYPE_WIFI;
            } else if ("2G/3G".equals(networkAccessMode[0])) {
                c4089b.f15235a.m12642a(UMCrash.KEY_HEADER_ACCESS, "2G/3G");
                if (!"".equals(networkAccessMode[1])) {
                    c4089b.f15235a.m12642a(UMCrash.KEY_HEADER_ACCESS_SUBTYPE, networkAccessMode[1]);
                }
                c4089b.f15235a.m12642a(UMCrash.KEY_HEADER_NETWORK_TYPE, Integer.valueOf(NetworkUtil.getNetworkTypeUmeng(c4089b.f15236b)));
                unused = C4077f.C4079a.f15198a;
                C4084c.m12636a().m12630b();
                m12611a();
                c4114f = C4114f.C4115a.f15287a;
                isIntl = f15238h.isIntl();
                C4111c c4111c = c4114f.f15283a;
                if (!isIntl) {
                    c4111c.f15275a = "https://errlogos.umeng.com/api/crashsdk/logcollect";
                    str = "4ea4e41a3993";
                } else {
                    c4111c.f15275a = "https://errlog.umeng.com/api/crashsdk/logcollect";
                    str = "28ef1713347d";
                }
                c4111c.f15276b = str;
                c4114f.f15284b = this;
                c4114f.f15285c.f15270a = this;
                c4114f.f15286d.f15270a = this;
                this.f15244f = true;
                HandlerC4074d.m12650a().sendEmptyMessageDelayed(0, f15238h.getLogSendDelayMills());
                c4114f2 = C4114f.C4115a.f15287a;
                if (c4114f2.f15284b != null && getGlobalEnvStruct().isEnableWaStat()) {
                    c4114f2.f15284b.send(new C4110b("efs_core", "pvuv", c4114f2.f15283a.f15277c));
                }
            } else {
                c4080a = c4089b.f15235a;
                str2 = "unknow";
            }
            c4080a.m12642a(UMCrash.KEY_HEADER_ACCESS, str2);
            if (!"".equals(networkAccessMode[1])) {
            }
            c4089b.f15235a.m12642a(UMCrash.KEY_HEADER_NETWORK_TYPE, Integer.valueOf(NetworkUtil.getNetworkTypeUmeng(c4089b.f15236b)));
            unused = C4077f.C4079a.f15198a;
            C4084c.m12636a().m12630b();
            m12611a();
            c4114f = C4114f.C4115a.f15287a;
            isIntl = f15238h.isIntl();
            C4111c c4111c2 = c4114f.f15283a;
            if (!isIntl) {
            }
            c4111c2.f15276b = str;
            c4114f.f15284b = this;
            c4114f.f15285c.f15270a = this;
            c4114f.f15286d.f15270a = this;
            this.f15244f = true;
            HandlerC4074d.m12650a().sendEmptyMessageDelayed(0, f15238h.getLogSendDelayMills());
            c4114f2 = C4114f.C4115a.f15287a;
            if (c4114f2.f15284b != null) {
                c4114f2.f15284b.send(new C4110b("efs_core", "pvuv", c4114f2.f15283a.f15277c));
            }
        } else if (i == 1) {
            Object obj = message.obj;
            if (obj != null && (obj instanceof ILogProtocol)) {
                m12609b((ILogProtocol) obj);
            }
        } else if (i == 3) {
            m12611a();
        }
        return true;
    }

    public void send(ILogProtocol iLogProtocol) {
        if (this.f15244f) {
            m12609b(iLogProtocol);
            return;
        }
        Message obtain = Message.obtain();
        obtain.what = 1;
        obtain.obj = iLogProtocol;
        this.f15246i.sendMessage(obtain);
    }

    public HttpResponse sendSyncImmediately(String str, int i, String str2, boolean z, File file) {
        C4106d c4106d;
        C4094b c4094b = new C4094b(str, (byte) 2);
        c4094b.m12602b(1);
        c4094b.f15259d = file;
        c4094b.m12605a(str2);
        c4094b.m12607a(i);
        c4094b.f15257b.f15261b = z;
        c4094b.m12601c();
        c4106d = C4106d.C4108a.f15269a;
        c4106d.f15266a.m12599a(c4094b);
        return c4094b.f15257b.f15262c;
    }
}
