package com.tencent.beacon.event.open;

import android.app.Application;
import android.content.Context;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.tencent.beacon.a.a.b;
import com.tencent.beacon.a.b.d;
import com.tencent.beacon.a.e.c;
import com.tencent.beacon.a.e.e;
import com.tencent.beacon.core.info.BeaconPubParams;
import com.tencent.beacon.event.open.EventResult;
import com.tencent.beacon.module.BeaconModule;
import com.tencent.beacon.module.EventModule;
import com.tencent.beacon.module.ModuleName;
import com.tencent.beacon.qimei.IAsyncQimeiListener;
import com.tencent.beacon.qimei.Qimei;
import com.tencent.beacon.qimei.QimeiSDK;
import com.tencent.smtt.export.external.TbsCoreSettings;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public final class BeaconReport {

    /* renamed from: a  reason: collision with root package name */
    public static volatile BeaconReport f6199a;

    /* renamed from: b  reason: collision with root package name */
    public Context f6200b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f6201c;

    /* renamed from: d  reason: collision with root package name */
    public String f6202d;

    /* renamed from: e  reason: collision with root package name */
    public BeaconConfig f6203e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f6204f;

    /* renamed from: g  reason: collision with root package name */
    public String f6205g;

    /* loaded from: classes2.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                BeaconReport.this.b();
                BeaconReport.this.a();
                BeaconReport.this.c();
                e.a(BeaconReport.this.f6200b);
                c.a("BeaconReport", "App: %s start success!", BeaconReport.this.f6202d);
            } catch (Throwable th) {
                d b2 = d.b();
                b2.a(ConstantUtils.QM_TASK_STATUS_201, "sdk init error! msg:" + th.getMessage(), th);
                c.b("BeaconReport init error: " + th.getMessage(), new Object[0]);
                c.a(th);
            }
        }
    }

    public static BeaconReport getInstance() {
        if (f6199a == null) {
            synchronized (BeaconReport.class) {
                if (f6199a == null) {
                    f6199a = new BeaconReport();
                }
            }
        }
        return f6199a;
    }

    public BeaconPubParams getCommonParams(Context context) {
        if (context == null) {
            return null;
        }
        return BeaconPubParams.getPubParams(context);
    }

    public String getOAID() {
        return com.tencent.beacon.a.c.e.k().s();
    }

    public void getQimei(IAsyncQimeiListener iAsyncQimeiListener) {
        QimeiSDK.getInstance().getQimei(iAsyncQimeiListener);
    }

    public String getSDKVersion() {
        return "4.1.13";
    }

    public EventResult report(BeaconEvent beaconEvent) {
        if (TextUtils.isEmpty(beaconEvent.getCode())) {
            return EventResult.a.a(106);
        }
        BeaconEvent build = BeaconEvent.newBuilder(beaconEvent).build();
        EventModule eventModule = (EventModule) com.tencent.beacon.a.c.c.d().a(ModuleName.EVENT);
        if (eventModule != null && eventModule.d()) {
            return eventModule.a(build);
        }
        HashMap hashMap = new HashMap();
        hashMap.put("b_e", build);
        b.a().a(new com.tencent.beacon.a.a.c(6, hashMap));
        return new EventResult(0, -1L, "Beacon SDK not init beaconEvent add to cache!");
    }

    public void resumeReport() {
        c.a("BeaconReport", "resume report by user.", new Object[0]);
        com.tencent.beacon.a.b.a.a().b();
        com.tencent.beacon.base.net.d.c().e();
    }

    public void setAdditionalParams(@NonNull Map<String, String> map) {
        setAdditionalParams(this.f6202d, map);
    }

    public void setAppVersion(String str) {
        if (!TextUtils.isEmpty(str)) {
            com.tencent.beacon.a.c.b.f5929a = str;
        }
    }

    public void setChannelID(String str) {
        this.f6205g = str;
        com.tencent.beacon.a.c.c.d().a(str);
    }

    public void setCollectAndroidID(boolean z) {
        HashMap hashMap = new HashMap();
        hashMap.put("u_c_a_i_e", Boolean.valueOf(z));
        b.a().b(new com.tencent.beacon.a.a.c(8, hashMap));
    }

    public void setCollectImei(boolean z) {
        HashMap hashMap = new HashMap();
        hashMap.put("u_c_i_e", Boolean.valueOf(z));
        b.a().b(new com.tencent.beacon.a.a.c(8, hashMap));
    }

    public void setCollectMac(boolean z) {
        HashMap hashMap = new HashMap();
        hashMap.put("u_c_m_e", Boolean.valueOf(z));
        b.a().b(new com.tencent.beacon.a.a.c(8, hashMap));
    }

    public void setCollectProcessInfo(boolean z) {
        HashMap hashMap = new HashMap();
        hashMap.put("u_c_p_i_e", Boolean.valueOf(z));
        b.a().b(new com.tencent.beacon.a.a.c(8, hashMap));
    }

    public void setLogAble(boolean z) {
        this.f6204f = z;
        c.a(z);
    }

    @Deprecated
    public void setOAID(String str) {
    }

    public void setOmgID(String str) {
        QimeiSDK.getInstance().setOmgId(str);
    }

    public void setQQ(String str) {
        com.tencent.beacon.a.c.b.a(str);
    }

    public void setStrictMode(boolean z) {
        e.f5983a.set(z);
    }

    public void setUserID(String str) {
        setUserID(this.f6202d, str);
    }

    public synchronized void start(@NonNull Context context, @NonNull String str, @Nullable BeaconConfig beaconConfig) {
        if (!this.f6201c) {
            e.a("Context", context);
            this.f6200b = context.getApplicationContext();
            e.a(TbsCoreSettings.TBS_SETTINGS_APP_KEY, str);
            this.f6202d = str;
            this.f6203e = beaconConfig;
            com.tencent.beacon.a.c.c.d().a(context);
            d.b().a(beaconConfig != null && beaconConfig.isForceEnableAtta());
            ((Application) this.f6200b).registerActivityLifecycleCallbacks(new com.tencent.beacon.b.b());
            com.tencent.beacon.a.b.a.a().a(new a());
            this.f6201c = true;
        }
    }

    public void stopReport(boolean z) {
        c.a("BeaconReport", "stop report by user.", new Object[0]);
        com.tencent.beacon.a.b.a.a().a(z);
        com.tencent.beacon.base.net.d.c().close();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        c.a(this.f6204f);
        BeaconConfig beaconConfig = this.f6203e;
        if (beaconConfig != null) {
            c.a("BeaconReport", beaconConfig.toString(), new Object[0]);
            com.tencent.beacon.base.net.c.b.a(this.f6203e.getConfigHost(), this.f6203e.getUploadHost());
            d();
            com.tencent.beacon.a.c.c.d().a(this.f6203e.isEnableQmsp());
        }
        com.tencent.beacon.base.net.d c2 = com.tencent.beacon.base.net.d.c();
        Context context = this.f6200b;
        BeaconConfig beaconConfig2 = this.f6203e;
        c2.a(context, beaconConfig2 == null ? null : beaconConfig2.getHttpAdapter());
        com.tencent.beacon.a.d.a.a().a(this.f6200b);
        com.tencent.beacon.a.c.b.f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        com.tencent.beacon.a.c.c d2 = com.tencent.beacon.a.c.c.d();
        d2.a(this.f6200b);
        d2.c(this.f6202d);
        QimeiSDK.getInstance().setAppKey(this.f6202d);
        d2.a(this.f6205g);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        ModuleName[] values = ModuleName.values();
        for (ModuleName moduleName : values) {
            try {
                BeaconModule.f6207a.put(moduleName, com.tencent.beacon.event.c.c.c(moduleName.getClassName()));
            } catch (Exception e2) {
                c.b("init Module error: " + e2.getMessage(), new Object[0]);
                c.a(e2);
            }
        }
        for (ModuleName moduleName2 : values) {
            BeaconModule beaconModule = BeaconModule.f6207a.get(moduleName2);
            if (beaconModule != null) {
                beaconModule.a(this.f6200b);
            }
        }
        QimeiSDK.getInstance().init(this.f6200b);
    }

    private void d() {
        HashMap hashMap = new HashMap();
        hashMap.put("u_c_a_e", Boolean.valueOf(this.f6203e.isAuditEnable()));
        hashMap.put("u_c_b_e", Boolean.valueOf(this.f6203e.isBidEnable()));
        hashMap.put("u_c_m_e", Boolean.valueOf(this.f6203e.isCollectMACEnable()));
        hashMap.put("u_c_i_e", Boolean.valueOf(this.f6203e.isCollectIMEIEnable()));
        hashMap.put("u_c_a_i_e", Boolean.valueOf(this.f6203e.isCollectAndroidIdEnable()));
        hashMap.put("u_c_p_i_e", Boolean.valueOf(this.f6203e.isCollectProcessInfoEnable()));
        hashMap.put("u_c_d_s", Integer.valueOf(this.f6203e.getMaxDBCount()));
        hashMap.put("u_c_p_s", Boolean.valueOf(this.f6203e.isPagePathEnable()));
        b.a().b(new com.tencent.beacon.a.a.c(8, hashMap));
        HashMap hashMap2 = new HashMap();
        hashMap2.put("s_e_e", Boolean.valueOf(this.f6203e.isEventReportEnable()));
        b.a().b(new com.tencent.beacon.a.a.c(7, hashMap2));
        HashMap hashMap3 = new HashMap();
        hashMap3.put("u_c_r_p", Long.valueOf(this.f6203e.getRealtimePollingTime()));
        hashMap3.put("u_c_n_p", Long.valueOf(this.f6203e.getNormalPollingTIme()));
        b.a().b(new com.tencent.beacon.a.a.c(11, hashMap3));
    }

    @Nullable
    public Qimei getQimei() {
        return QimeiSDK.getInstance().getQimei();
    }

    public void setAdditionalParams(String str, @NonNull Map<String, String> map) {
        HashMap hashMap = new HashMap();
        hashMap.put("i_c_ad", new HashMap(map));
        hashMap.put("i_c_ak", str);
        b.a().b(new com.tencent.beacon.a.a.c(3, hashMap));
    }

    public void setUserID(String str, String str2) {
        HashMap hashMap = new HashMap();
        hashMap.put("i_c_ak", str);
        hashMap.put("i_c_u_i", str2);
        b.a().b(new com.tencent.beacon.a.a.c(4, hashMap));
    }
}
