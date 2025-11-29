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
import com.efs.sdk.base.core.config.C4153a;
import com.efs.sdk.base.core.config.C4162b;
import com.efs.sdk.base.core.config.GlobalEnvStruct;
import com.efs.sdk.base.core.config.p306a.C4157c;
import com.efs.sdk.base.core.controller.p307a.RunnableC4165a;
import com.efs.sdk.base.core.p303a.C4122a;
import com.efs.sdk.base.core.p305c.C4150f;
import com.efs.sdk.base.core.p305c.HandlerC4147d;
import com.efs.sdk.base.core.p308d.C4167b;
import com.efs.sdk.base.core.p309e.C4179d;
import com.efs.sdk.base.core.p311f.C4183b;
import com.efs.sdk.base.core.p311f.C4184c;
import com.efs.sdk.base.core.p311f.C4187f;
import com.efs.sdk.base.core.util.C4206d;
import com.efs.sdk.base.core.util.C4207e;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.core.util.NetworkUtil;
import com.efs.sdk.base.core.util.PackageUtil;
import com.efs.sdk.base.core.util.p312a.C4192a;
import com.efs.sdk.base.core.util.p312a.C4195d;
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
    private static GlobalEnvStruct f15411h;

    /* renamed from: a */
    private int f15412a = 0;

    /* renamed from: b */
    private final int f15413b = 0;

    /* renamed from: c */
    private final int f15414c = 1;

    /* renamed from: d */
    private final int f15415d = 2;

    /* renamed from: e */
    private final int f15416e = 3;

    /* renamed from: f */
    private volatile boolean f15417f = false;

    /* renamed from: g */
    private RunnableC4165a f15418g;

    /* renamed from: i */
    private Handler f15419i;

    public ControllerCenter(EfsReporter.Builder builder) {
        f15411h = builder.getGlobalEnvStruct();
        Handler handler = new Handler(C4192a.f15468a.getLooper(), this);
        this.f15419i = handler;
        handler.sendEmptyMessage(0);
    }

    /* renamed from: a */
    private void m13522a() {
        if (this.f15418g == null) {
            this.f15418g = new RunnableC4165a();
        }
        try {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            f15411h.mAppContext.registerReceiver(this.f15418g, intentFilter);
        } catch (Throwable th) {
            Log.m13473w("efs.base", "register network change receiver error", th);
            int i = this.f15412a + 1;
            this.f15412a = i;
            if (i >= 3) {
                return;
            }
            this.f15419i.sendEmptyMessageDelayed(3, 6000L);
        }
    }

    /* renamed from: a */
    static /* synthetic */ void m13521a(ILogProtocol iLogProtocol) {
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
    private void m13520b(final ILogProtocol iLogProtocol) {
        if (iLogProtocol == null) {
            return;
        }
        C4195d.m13461a(new Runnable() { // from class: com.efs.sdk.base.core.controller.ControllerCenter.1
            {
                ControllerCenter.this = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                C4162b c4162b;
                final C4179d c4179d;
                try {
                    ILogProtocol iLogProtocol2 = iLogProtocol;
                    c4162b = C4162b.C4163a.f15410a;
                    iLogProtocol2.insertGlobal(c4162b.f15408a);
                    if (!"wa".equalsIgnoreCase(iLogProtocol.getLogType())) {
                        ControllerCenter.m13521a(iLogProtocol);
                    }
                    if (!ControllerCenter.getGlobalEnvStruct().isEnableSendLog()) {
                        return;
                    }
                    final C4167b m13517a = C4167b.m13517a(iLogProtocol);
                    c4179d = C4179d.C4181a.f15442a;
                    C4195d.m13461a(new Runnable() { // from class: com.efs.sdk.base.core.e.d.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            c4179d.f15439a.m13510a(m13517a);
                        }
                    });
                } catch (Throwable th) {
                    Log.m13485e("efs.base", "log send error", th);
                }
            }
        });
    }

    public static GlobalEnvStruct getGlobalEnvStruct() {
        return f15411h;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x01a5 A[Catch: all -> 0x01c0, TryCatch #0 {all -> 0x01c0, blocks: (B:22:0x016e, B:25:0x0180, B:26:0x0184, B:27:0x019b, B:29:0x01a5, B:30:0x01ae, B:41:0x0188, B:43:0x0190, B:44:0x0196), top: B:21:0x016e }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x01e6  */
    @Override // android.os.Handler.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean handleMessage(Message message) {
        C4162b c4162b;
        C4187f c4187f;
        boolean isIntl;
        String str;
        C4187f c4187f2;
        String[] networkAccessMode;
        C4153a c4153a;
        String str2;
        C4150f unused;
        int i = message.what;
        if (i == 0) {
            c4162b = C4162b.C4163a.f15410a;
            C4153a c4153a2 = new C4153a();
            c4162b.f15408a = c4153a2;
            c4153a2.m13553a("appid", getGlobalEnvStruct().getAppid());
            int m13425a = C4206d.m13425a();
            c4162b.f15408a.m13553a("pid", Integer.valueOf(m13425a));
            c4162b.f15408a.m13553a("ps", C4206d.m13424a(m13425a));
            String m13421a = C4207e.m13421a(c4162b.f15409b);
            c4162b.f15408a.m13553a("wid", m13421a);
            if (TextUtils.isEmpty(getGlobalEnvStruct().getUid())) {
                c4162b.f15408a.m13553a("uid", m13421a);
            } else {
                c4162b.f15408a.m13553a("uid", getGlobalEnvStruct().getUid());
            }
            C4153a c4153a3 = c4162b.f15408a;
            C4122a.m13604a();
            c4153a3.m13553a("stime", Long.valueOf(C4122a.m13600b() - Process.getElapsedCpuTime()));
            c4162b.f15408a.m13553a("pkg", PackageUtil.getPackageName(c4162b.f15409b));
            c4162b.f15408a.m13553a("ver", PackageUtil.getAppVersionName(c4162b.f15409b));
            c4162b.f15408a.m13553a("vcode", PackageUtil.getAppVersionCode(c4162b.f15409b));
            c4162b.f15408a.m13553a("sdk_ver", BuildConfig.VERSION_NAME);
            c4162b.f15408a.m13553a("brand", Build.BRAND.toLowerCase());
            C4153a c4153a4 = c4162b.f15408a;
            String str3 = Build.MODEL;
            c4153a4.m13553a("model", str3 == null ? "unknown" : str3.replace(" ", "-").replace("_", "-").toLowerCase());
            c4162b.f15408a.m13553a("build_model", str3);
            DisplayMetrics displayMetrics = c4162b.f15409b.getResources().getDisplayMetrics();
            c4162b.f15408a.m13553a("dsp_w", Integer.valueOf(displayMetrics.widthPixels));
            c4162b.f15408a.m13553a("dsp_h", Integer.valueOf(displayMetrics.heightPixels));
            c4162b.f15408a.m13553a("fr", "android");
            c4162b.f15408a.m13553a("rom", Build.VERSION.RELEASE);
            c4162b.f15408a.m13553a("sdk", Integer.valueOf(Build.VERSION.SDK_INT));
            c4162b.f15408a.m13553a("lang", Locale.getDefault().getLanguage());
            c4162b.f15408a.m13553a("tzone", TimeZone.getDefault().getID());
            c4162b.f15408a.m13553a("net", NetworkUtil.getNetworkType(c4162b.f15409b));
            try {
                networkAccessMode = NetworkUtil.getNetworkAccessMode(c4162b.f15409b);
            } catch (Throwable th) {
                th.printStackTrace();
            }
            if ("Wi-Fi".equals(networkAccessMode[0])) {
                c4153a = c4162b.f15408a;
                str2 = NetworkUtil.NETWORK_TYPE_WIFI;
            } else if ("2G/3G".equals(networkAccessMode[0])) {
                c4162b.f15408a.m13553a(UMCrash.KEY_HEADER_ACCESS, "2G/3G");
                if (!"".equals(networkAccessMode[1])) {
                    c4162b.f15408a.m13553a(UMCrash.KEY_HEADER_ACCESS_SUBTYPE, networkAccessMode[1]);
                }
                c4162b.f15408a.m13553a(UMCrash.KEY_HEADER_NETWORK_TYPE, Integer.valueOf(NetworkUtil.getNetworkTypeUmeng(c4162b.f15409b)));
                unused = C4150f.C4152a.f15371a;
                C4157c.m13547a().m13541b();
                m13522a();
                c4187f = C4187f.C4188a.f15460a;
                isIntl = f15411h.isIntl();
                C4184c c4184c = c4187f.f15456a;
                if (!isIntl) {
                    c4184c.f15448a = "https://errlogos.umeng.com/api/crashsdk/logcollect";
                    str = "4ea4e41a3993";
                } else {
                    c4184c.f15448a = "https://errlog.umeng.com/api/crashsdk/logcollect";
                    str = "28ef1713347d";
                }
                c4184c.f15449b = str;
                c4187f.f15457b = this;
                c4187f.f15458c.f15443a = this;
                c4187f.f15459d.f15443a = this;
                this.f15417f = true;
                HandlerC4147d.m13561a().sendEmptyMessageDelayed(0, f15411h.getLogSendDelayMills());
                c4187f2 = C4187f.C4188a.f15460a;
                if (c4187f2.f15457b != null && getGlobalEnvStruct().isEnableWaStat()) {
                    c4187f2.f15457b.send(new C4183b("efs_core", "pvuv", c4187f2.f15456a.f15450c));
                }
            } else {
                c4153a = c4162b.f15408a;
                str2 = "unknow";
            }
            c4153a.m13553a(UMCrash.KEY_HEADER_ACCESS, str2);
            if (!"".equals(networkAccessMode[1])) {
            }
            c4162b.f15408a.m13553a(UMCrash.KEY_HEADER_NETWORK_TYPE, Integer.valueOf(NetworkUtil.getNetworkTypeUmeng(c4162b.f15409b)));
            unused = C4150f.C4152a.f15371a;
            C4157c.m13547a().m13541b();
            m13522a();
            c4187f = C4187f.C4188a.f15460a;
            isIntl = f15411h.isIntl();
            C4184c c4184c2 = c4187f.f15456a;
            if (!isIntl) {
            }
            c4184c2.f15449b = str;
            c4187f.f15457b = this;
            c4187f.f15458c.f15443a = this;
            c4187f.f15459d.f15443a = this;
            this.f15417f = true;
            HandlerC4147d.m13561a().sendEmptyMessageDelayed(0, f15411h.getLogSendDelayMills());
            c4187f2 = C4187f.C4188a.f15460a;
            if (c4187f2.f15457b != null) {
                c4187f2.f15457b.send(new C4183b("efs_core", "pvuv", c4187f2.f15456a.f15450c));
            }
        } else if (i == 1) {
            Object obj = message.obj;
            if (obj != null && (obj instanceof ILogProtocol)) {
                m13520b((ILogProtocol) obj);
            }
        } else if (i == 3) {
            m13522a();
        }
        return true;
    }

    public void send(ILogProtocol iLogProtocol) {
        if (this.f15417f) {
            m13520b(iLogProtocol);
            return;
        }
        Message obtain = Message.obtain();
        obtain.what = 1;
        obtain.obj = iLogProtocol;
        this.f15419i.sendMessage(obtain);
    }

    public HttpResponse sendSyncImmediately(String str, int i, String str2, boolean z, File file) {
        C4179d c4179d;
        C4167b c4167b = new C4167b(str, (byte) 2);
        c4167b.m13513b(1);
        c4167b.f15432d = file;
        c4167b.m13516a(str2);
        c4167b.m13518a(i);
        c4167b.f15430b.f15434b = z;
        c4167b.m13512c();
        c4179d = C4179d.C4181a.f15442a;
        c4179d.f15439a.m13510a(c4167b);
        return c4167b.f15430b.f15435c;
    }
}
