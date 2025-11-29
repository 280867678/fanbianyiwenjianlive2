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
import com.efs.sdk.base.core.c.f;
import com.efs.sdk.base.core.config.GlobalEnvStruct;
import com.efs.sdk.base.core.config.a.c;
import com.efs.sdk.base.core.config.b;
import com.efs.sdk.base.core.controller.a.a;
import com.efs.sdk.base.core.e.d;
import com.efs.sdk.base.core.f.f;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.core.util.NetworkUtil;
import com.efs.sdk.base.core.util.PackageUtil;
import com.efs.sdk.base.core.util.ProcessUtil;
import com.efs.sdk.base.core.util.concurrent.WorkThreadUtil;
import com.efs.sdk.base.core.util.d;
import com.efs.sdk.base.http.HttpResponse;
import com.efs.sdk.base.protocol.ILogProtocol;
import com.qq.e.comm.pi.ACTD;
import com.umeng.umcrash.UMCrash;
import java.io.File;
import java.util.HashMap;
import java.util.Locale;
import java.util.TimeZone;

/* loaded from: classes7.dex */
public class ControllerCenter implements Handler.Callback {
    private static GlobalEnvStruct h;

    /* renamed from: a */
    private int f1203a = 0;

    /* renamed from: b */
    private final int f1204b = 0;
    private final int c = 1;
    private final int d = 2;
    private final int e = 3;
    private volatile boolean f = false;
    private a g;
    private Handler i;

    public ControllerCenter(EfsReporter.Builder builder) {
        h = builder.getGlobalEnvStruct();
        Handler handler = new Handler(com.efs.sdk.base.core.util.concurrent.a.f1245a.getLooper(), this);
        this.i = handler;
        handler.sendEmptyMessage(0);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        b bVar;
        f fVar;
        f fVar2;
        com.efs.sdk.base.core.c.f unused;
        int i = message.what;
        if (i == 0) {
            bVar = b.a.f1202a;
            bVar.f1200a = new com.efs.sdk.base.core.config.a();
            bVar.f1200a.a(ACTD.APPID_KEY, getGlobalEnvStruct().getAppid());
            int myPid = ProcessUtil.myPid();
            bVar.f1200a.a("pid", Integer.valueOf(myPid));
            bVar.f1200a.a("ps", ProcessUtil.getProcessName(myPid));
            String a2 = d.a(bVar.f1201b);
            bVar.f1200a.a("wid", a2);
            if (TextUtils.isEmpty(getGlobalEnvStruct().getUid())) {
                bVar.f1200a.a("uid", a2);
            } else {
                bVar.f1200a.a("uid", getGlobalEnvStruct().getUid());
            }
            com.efs.sdk.base.core.config.a aVar = bVar.f1200a;
            com.efs.sdk.base.core.a.a.a();
            aVar.a("stime", Long.valueOf(com.efs.sdk.base.core.a.a.b() - Process.getElapsedCpuTime()));
            bVar.f1200a.a("pkg", PackageUtil.getPackageName(bVar.f1201b));
            bVar.f1200a.a("ver", PackageUtil.getAppVersionName(bVar.f1201b));
            bVar.f1200a.a("vcode", PackageUtil.getAppVersionCode(bVar.f1201b));
            bVar.f1200a.a("sdk_ver", BuildConfig.VERSION_NAME);
            bVar.f1200a.a("brand", Build.BRAND.toLowerCase());
            bVar.f1200a.a("model", Build.MODEL == null ? "unknown" : Build.MODEL.replace(" ", "-").replace("_", "-").toLowerCase());
            bVar.f1200a.a("build_model", Build.MODEL);
            DisplayMetrics displayMetrics = bVar.f1201b.getResources().getDisplayMetrics();
            bVar.f1200a.a("dsp_w", Integer.valueOf(displayMetrics.widthPixels));
            bVar.f1200a.a("dsp_h", Integer.valueOf(displayMetrics.heightPixels));
            bVar.f1200a.a("fr", "android");
            bVar.f1200a.a("rom", Build.VERSION.RELEASE);
            bVar.f1200a.a("sdk", Integer.valueOf(Build.VERSION.SDK_INT));
            bVar.f1200a.a("lang", Locale.getDefault().getLanguage());
            bVar.f1200a.a("tzone", TimeZone.getDefault().getID());
            bVar.f1200a.a("net", NetworkUtil.getNetworkType(bVar.f1201b));
            try {
                String[] networkAccessMode = NetworkUtil.getNetworkAccessMode(bVar.f1201b);
                if ("Wi-Fi".equals(networkAccessMode[0])) {
                    bVar.f1200a.a(UMCrash.KEY_HEADER_ACCESS, NetworkUtil.NETWORK_TYPE_WIFI);
                } else if ("2G/3G".equals(networkAccessMode[0])) {
                    bVar.f1200a.a(UMCrash.KEY_HEADER_ACCESS, "2G/3G");
                } else {
                    bVar.f1200a.a(UMCrash.KEY_HEADER_ACCESS, "unknow");
                }
                if (!"".equals(networkAccessMode[1])) {
                    bVar.f1200a.a(UMCrash.KEY_HEADER_ACCESS_SUBTYPE, networkAccessMode[1]);
                }
                bVar.f1200a.a(UMCrash.KEY_HEADER_NETWORK_TYPE, Integer.valueOf(NetworkUtil.getNetworkTypeUmeng(bVar.f1201b)));
            } catch (Throwable th) {
                th.printStackTrace();
            }
            unused = f.a.f1187a;
            c.a().b();
            a();
            fVar = f.a.f1228a;
            boolean isIntl = h.isIntl();
            com.efs.sdk.base.core.f.c cVar = fVar.f1226a;
            if (isIntl) {
                cVar.f1223a = "https://errlogos.umeng.com/api/crashsdk/logcollect";
                cVar.f1224b = "4ea4e41a3993";
            } else {
                cVar.f1223a = "https://errlog.umeng.com/api/crashsdk/logcollect";
                cVar.f1224b = "28ef1713347d";
            }
            fVar.f1227b = this;
            fVar.c.f1220a = fVar.f1227b;
            fVar.d.f1220a = fVar.f1227b;
            this.f = true;
            com.efs.sdk.base.core.c.d.a().sendEmptyMessageDelayed(0, h.getLogSendDelayMills());
            fVar2 = f.a.f1228a;
            if (fVar2.f1227b != null && getGlobalEnvStruct().isEnableWaStat()) {
                fVar2.f1227b.send(new com.efs.sdk.base.core.f.b("efs_core", "pvuv", fVar2.f1226a.c));
            }
        } else if (i == 1) {
            Object obj = message.obj;
            if (obj != null && (obj instanceof ILogProtocol)) {
                b((ILogProtocol) obj);
            }
        } else if (i == 3) {
            a();
        }
        return true;
    }

    public static GlobalEnvStruct getGlobalEnvStruct() {
        return h;
    }

    private void a() {
        if (this.g == null) {
            this.g = new a();
        }
        try {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            h.mAppContext.registerReceiver(this.g, intentFilter);
        } catch (Throwable th) {
            Log.w("efs.base", "register network change receiver error", th);
            int i = this.f1203a + 1;
            this.f1203a = i;
            if (i >= 3) {
                return;
            }
            this.i.sendEmptyMessageDelayed(3, 6000L);
        }
    }

    public void send(ILogProtocol iLogProtocol) {
        if (!this.f) {
            Message obtain = Message.obtain();
            obtain.what = 1;
            obtain.obj = iLogProtocol;
            this.i.sendMessage(obtain);
            return;
        }
        b(iLogProtocol);
    }

    private void b(final ILogProtocol iLogProtocol) {
        if (iLogProtocol == null) {
            return;
        }
        WorkThreadUtil.submit(new Runnable() { // from class: com.efs.sdk.base.core.controller.ControllerCenter.1
            {
                ControllerCenter.this = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                b bVar;
                final com.efs.sdk.base.core.e.d dVar;
                try {
                    ILogProtocol iLogProtocol2 = iLogProtocol;
                    bVar = b.a.f1202a;
                    iLogProtocol2.insertGlobal(bVar.f1200a);
                    if (!"wa".equalsIgnoreCase(iLogProtocol.getLogType())) {
                        ControllerCenter.a(iLogProtocol);
                    }
                    if (!ControllerCenter.getGlobalEnvStruct().isEnableSendLog()) {
                        return;
                    }
                    final com.efs.sdk.base.core.d.b a2 = com.efs.sdk.base.core.d.b.a(iLogProtocol);
                    dVar = d.a.f1219a;
                    WorkThreadUtil.submit(new Runnable() { // from class: com.efs.sdk.base.core.e.d.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            dVar.f1216a.a(a2);
                        }
                    });
                } catch (Throwable th) {
                    Log.e("efs.base", "log send error", th);
                }
            }
        });
    }

    public HttpResponse sendSyncImmediately(String str, int i, String str2, boolean z, File file) {
        com.efs.sdk.base.core.e.d dVar;
        com.efs.sdk.base.core.d.b bVar = new com.efs.sdk.base.core.d.b(str, (byte) 2);
        bVar.b(1);
        bVar.d = file;
        bVar.a(str2);
        bVar.a(i);
        bVar.f1210b.f1212b = z;
        bVar.c();
        dVar = d.a.f1219a;
        dVar.f1216a.a(bVar);
        return bVar.f1210b.c;
    }

    static /* synthetic */ void a(ILogProtocol iLogProtocol) {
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
}
