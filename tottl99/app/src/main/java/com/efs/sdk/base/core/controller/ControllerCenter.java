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
import com.efs.sdk.base.core.config.C4059a;
import com.efs.sdk.base.core.config.C4068b;
import com.efs.sdk.base.core.config.GlobalEnvStruct;
import com.efs.sdk.base.core.config.p302a.C4063c;
import com.efs.sdk.base.core.controller.p303a.RunnableC4071a;
import com.efs.sdk.base.core.p299a.C4028a;
import com.efs.sdk.base.core.p301c.C4056f;
import com.efs.sdk.base.core.p301c.HandlerC4053d;
import com.efs.sdk.base.core.p304d.C4073b;
import com.efs.sdk.base.core.p305e.C4085d;
import com.efs.sdk.base.core.p307f.C4089b;
import com.efs.sdk.base.core.p307f.C4090c;
import com.efs.sdk.base.core.p307f.C4093f;
import com.efs.sdk.base.core.util.C4112d;
import com.efs.sdk.base.core.util.C4113e;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.core.util.NetworkUtil;
import com.efs.sdk.base.core.util.PackageUtil;
import com.efs.sdk.base.core.util.p308a.C4098a;
import com.efs.sdk.base.core.util.p308a.C4101d;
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
    private static GlobalEnvStruct f15227h;

    /* renamed from: a */
    private int f15228a = 0;

    /* renamed from: b */
    private final int f15229b = 0;

    /* renamed from: c */
    private final int f15230c = 1;

    /* renamed from: d */
    private final int f15231d = 2;

    /* renamed from: e */
    private final int f15232e = 3;

    /* renamed from: f */
    private volatile boolean f15233f = false;

    /* renamed from: g */
    private RunnableC4071a f15234g;

    /* renamed from: i */
    private Handler f15235i;

    public ControllerCenter(EfsReporter.Builder builder) {
        f15227h = builder.getGlobalEnvStruct();
        Handler handler = new Handler(C4098a.f15284a.getLooper(), this);
        this.f15235i = handler;
        handler.sendEmptyMessage(0);
    }

    /* renamed from: a */
    private void m17816a() {
        if (this.f15234g == null) {
            this.f15234g = new RunnableC4071a();
        }
        try {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            f15227h.mAppContext.registerReceiver(this.f15234g, intentFilter);
        } catch (Throwable th) {
            Log.m17873w("efs.base", "register network change receiver error", th);
            int i = this.f15228a + 1;
            this.f15228a = i;
            if (i >= 3) {
                return;
            }
            this.f15235i.sendEmptyMessageDelayed(3, 6000L);
        }
    }

    /* renamed from: a */
    static /* synthetic */ void m17817a(ILogProtocol iLogProtocol) {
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
    private void m17818b(final ILogProtocol iLogProtocol) {
        if (iLogProtocol == null) {
            return;
        }
        C4101d.m17886a(new Runnable() { // from class: com.efs.sdk.base.core.controller.ControllerCenter.1
            {
                ControllerCenter.this = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                C4068b c4068b;
                final C4085d c4085d;
                try {
                    ILogProtocol iLogProtocol2 = iLogProtocol;
                    c4068b = C4068b.C4069a.f15226a;
                    iLogProtocol2.insertGlobal(c4068b.f15224a);
                    if (!"wa".equalsIgnoreCase(iLogProtocol.getLogType())) {
                        ControllerCenter.m17817a(iLogProtocol);
                    }
                    if (!ControllerCenter.getGlobalEnvStruct().isEnableSendLog()) {
                        return;
                    }
                    final C4073b m17819a = C4073b.m17819a(iLogProtocol);
                    c4085d = C4085d.C4087a.f15258a;
                    C4101d.m17886a(new Runnable() { // from class: com.efs.sdk.base.core.e.d.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            c4085d.f15255a.mo14491a(m17819a);
                        }
                    });
                } catch (Throwable th) {
                    Log.m17861e("efs.base", "log send error", th);
                }
            }
        });
    }

    public static GlobalEnvStruct getGlobalEnvStruct() {
        return f15227h;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x01a5 A[Catch: all -> 0x01c0, TryCatch #0 {all -> 0x01c0, blocks: (B:22:0x016e, B:25:0x0180, B:26:0x0184, B:27:0x019b, B:29:0x01a5, B:30:0x01ae, B:41:0x0188, B:43:0x0190, B:44:0x0196), top: B:21:0x016e }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x01e6  */
    @Override // android.os.Handler.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean handleMessage(Message message) {
        C4068b c4068b;
        C4093f c4093f;
        boolean isIntl;
        String str;
        C4093f c4093f2;
        String[] networkAccessMode;
        C4059a c4059a;
        String str2;
        C4056f unused;
        int i = message.what;
        if (i == 0) {
            c4068b = C4068b.C4069a.f15226a;
            C4059a c4059a2 = new C4059a();
            c4068b.f15224a = c4059a2;
            c4059a2.mo14462a("appid", getGlobalEnvStruct().getAppid());
            int m17922a = C4112d.m17922a();
            c4068b.f15224a.mo14462a("pid", Integer.valueOf(m17922a));
            c4068b.f15224a.mo14462a("ps", C4112d.m17923a(m17922a));
            String m17926a = C4113e.m17926a(c4068b.f15225b);
            c4068b.f15224a.mo14462a("wid", m17926a);
            if (TextUtils.isEmpty(getGlobalEnvStruct().getUid())) {
                c4068b.f15224a.mo14462a("uid", m17926a);
            } else {
                c4068b.f15224a.mo14462a("uid", getGlobalEnvStruct().getUid());
            }
            C4059a c4059a3 = c4068b.f15224a;
            C4028a.m17721a();
            c4059a3.mo14462a("stime", Long.valueOf(C4028a.m17724b() - Process.getElapsedCpuTime()));
            c4068b.f15224a.mo14462a("pkg", PackageUtil.getPackageName(c4068b.f15225b));
            c4068b.f15224a.mo14462a("ver", PackageUtil.getAppVersionName(c4068b.f15225b));
            c4068b.f15224a.mo14462a("vcode", PackageUtil.getAppVersionCode(c4068b.f15225b));
            c4068b.f15224a.mo14462a("sdk_ver", BuildConfig.VERSION_NAME);
            c4068b.f15224a.mo14462a("brand", Build.BRAND.toLowerCase());
            C4059a c4059a4 = c4068b.f15224a;
            String str3 = Build.MODEL;
            c4059a4.mo14462a("model", str3 == null ? "unknown" : str3.replace(" ", "-").replace("_", "-").toLowerCase());
            c4068b.f15224a.mo14462a("build_model", str3);
            DisplayMetrics displayMetrics = c4068b.f15225b.getResources().getDisplayMetrics();
            c4068b.f15224a.mo14462a("dsp_w", Integer.valueOf(displayMetrics.widthPixels));
            c4068b.f15224a.mo14462a("dsp_h", Integer.valueOf(displayMetrics.heightPixels));
            c4068b.f15224a.mo14462a("fr", "android");
            c4068b.f15224a.mo14462a("rom", Build.VERSION.RELEASE);
            c4068b.f15224a.mo14462a("sdk", Integer.valueOf(Build.VERSION.SDK_INT));
            c4068b.f15224a.mo14462a("lang", Locale.getDefault().getLanguage());
            c4068b.f15224a.mo14462a("tzone", TimeZone.getDefault().getID());
            c4068b.f15224a.mo14462a("net", NetworkUtil.getNetworkType(c4068b.f15225b));
            try {
                networkAccessMode = NetworkUtil.getNetworkAccessMode(c4068b.f15225b);
            } catch (Throwable th) {
                th.printStackTrace();
            }
            if ("Wi-Fi".equals(networkAccessMode[0])) {
                c4059a = c4068b.f15224a;
                str2 = NetworkUtil.NETWORK_TYPE_WIFI;
            } else if ("2G/3G".equals(networkAccessMode[0])) {
                c4068b.f15224a.mo14462a(UMCrash.KEY_HEADER_ACCESS, "2G/3G");
                if (!"".equals(networkAccessMode[1])) {
                    c4068b.f15224a.mo14462a(UMCrash.KEY_HEADER_ACCESS_SUBTYPE, networkAccessMode[1]);
                }
                c4068b.f15224a.mo14462a(UMCrash.KEY_HEADER_NETWORK_TYPE, Integer.valueOf(NetworkUtil.getNetworkTypeUmeng(c4068b.f15225b)));
                unused = C4056f.C4058a.f15187a;
                C4063c.m17791a().mo14468b();
                m17816a();
                c4093f = C4093f.C4094a.f15276a;
                isIntl = f15227h.isIntl();
                C4090c c4090c = c4093f.f15272a;
                if (!isIntl) {
                    c4090c.f15264a = "https://errlogos.umeng.com/api/crashsdk/logcollect";
                    str = "4ea4e41a3993";
                } else {
                    c4090c.f15264a = "https://errlog.umeng.com/api/crashsdk/logcollect";
                    str = "28ef1713347d";
                }
                c4090c.f15265b = str;
                c4093f.f15273b = this;
                c4093f.f15274c.f15259a = this;
                c4093f.f15275d.f15259a = this;
                this.f15233f = true;
                HandlerC4053d.m17777a().sendEmptyMessageDelayed(0, f15227h.getLogSendDelayMills());
                c4093f2 = C4093f.C4094a.f15276a;
                if (c4093f2.f15273b != null && getGlobalEnvStruct().isEnableWaStat()) {
                    c4093f2.f15273b.send(new C4089b("efs_core", "pvuv", c4093f2.f15272a.f15266c));
                }
            } else {
                c4059a = c4068b.f15224a;
                str2 = "unknow";
            }
            c4059a.mo14462a(UMCrash.KEY_HEADER_ACCESS, str2);
            if (!"".equals(networkAccessMode[1])) {
            }
            c4068b.f15224a.mo14462a(UMCrash.KEY_HEADER_NETWORK_TYPE, Integer.valueOf(NetworkUtil.getNetworkTypeUmeng(c4068b.f15225b)));
            unused = C4056f.C4058a.f15187a;
            C4063c.m17791a().mo14468b();
            m17816a();
            c4093f = C4093f.C4094a.f15276a;
            isIntl = f15227h.isIntl();
            C4090c c4090c2 = c4093f.f15272a;
            if (!isIntl) {
            }
            c4090c2.f15265b = str;
            c4093f.f15273b = this;
            c4093f.f15274c.f15259a = this;
            c4093f.f15275d.f15259a = this;
            this.f15233f = true;
            HandlerC4053d.m17777a().sendEmptyMessageDelayed(0, f15227h.getLogSendDelayMills());
            c4093f2 = C4093f.C4094a.f15276a;
            if (c4093f2.f15273b != null) {
                c4093f2.f15273b.send(new C4089b("efs_core", "pvuv", c4093f2.f15272a.f15266c));
            }
        } else if (i == 1) {
            Object obj = message.obj;
            if (obj != null && (obj instanceof ILogProtocol)) {
                m17818b((ILogProtocol) obj);
            }
        } else if (i == 3) {
            m17816a();
        }
        return true;
    }

    public void send(ILogProtocol iLogProtocol) {
        if (this.f15233f) {
            m17818b(iLogProtocol);
            return;
        }
        Message obtain = Message.obtain();
        obtain.what = 1;
        obtain.obj = iLogProtocol;
        this.f15235i.sendMessage(obtain);
    }

    public HttpResponse sendSyncImmediately(String str, int i, String str2, boolean z, File file) {
        C4085d c4085d;
        C4073b c4073b = new C4073b(str, (byte) 2);
        c4073b.mo14487b(1);
        c4073b.f15248d = file;
        c4073b.mo14485a(str2);
        c4073b.mo14484a(i);
        c4073b.f15246b.f15250b = z;
        c4073b.mo14489c();
        c4085d = C4085d.C4087a.f15258a;
        c4085d.f15255a.mo14491a(c4073b);
        return c4073b.f15246b.f15251c;
    }
}
