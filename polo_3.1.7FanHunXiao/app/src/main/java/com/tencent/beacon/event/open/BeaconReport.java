package com.tencent.beacon.event.open;

import android.app.Application;
import android.content.Context;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.tencent.beacon.base.net.BeaconNet;
import com.tencent.beacon.base.net.p033c.Constant;
import com.tencent.beacon.core.info.BeaconPubParams;
import com.tencent.beacon.event.open.EventResult;
import com.tencent.beacon.event.p037c.EventUtils;
import com.tencent.beacon.module.BeaconModule;
import com.tencent.beacon.module.EventModule;
import com.tencent.beacon.module.ModuleName;
import com.tencent.beacon.p023a.p024a.BeaconBus;
import com.tencent.beacon.p023a.p024a.BusEvent;
import com.tencent.beacon.p023a.p025b.AbsAsyncTask;
import com.tencent.beacon.p023a.p025b.AttaReport;
import com.tencent.beacon.p023a.p026c.AppInfo;
import com.tencent.beacon.p023a.p026c.BeaconInfo;
import com.tencent.beacon.p023a.p026c.DeviceInfo;
import com.tencent.beacon.p023a.p027d.BeaconProperties;
import com.tencent.beacon.p023a.p028e.ELog;
import com.tencent.beacon.p023a.p028e.StrictMode;
import com.tencent.beacon.p029b.SimpleLifecycleCallbacks;
import com.tencent.beacon.qimei.IAsyncQimeiListener;
import com.tencent.beacon.qimei.Qimei;
import com.tencent.beacon.qimei.QimeiSDK;
import com.tencent.smtt.export.external.TbsCoreSettings;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public final class BeaconReport {

    /* renamed from: a */
    public static volatile BeaconReport f10151a;

    /* renamed from: b */
    public Context f10152b;

    /* renamed from: c */
    public boolean f10153c;

    /* renamed from: d */
    public String f10154d;

    /* renamed from: e */
    public BeaconConfig f10155e;

    /* renamed from: f */
    public boolean f10156f;

    /* renamed from: g */
    public String f10157g;

    /* renamed from: com.tencent.beacon.event.open.BeaconReport$a */
    /* loaded from: classes2.dex */
    public class RunnableC3304a implements Runnable {
        public RunnableC3304a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                BeaconReport.this.m12632b();
                BeaconReport.this.m12634a();
                BeaconReport.this.m12630c();
                StrictMode.m12891a(BeaconReport.this.f10152b);
                ELog.m12910a("BeaconReport", "App: %s start success!", BeaconReport.this.f10154d);
            } catch (Throwable th) {
                AttaReport b = AttaReport.m13056b();
                b.m13059a(ConstantUtils.QM_TASK_STATUS_201, "sdk init error! msg:" + th.getMessage(), th);
                ELog.m12904b("BeaconReport init error: " + th.getMessage(), new Object[0]);
                ELog.m12908a(th);
            }
        }
    }

    public static BeaconReport getInstance() {
        if (f10151a == null) {
            synchronized (BeaconReport.class) {
                if (f10151a == null) {
                    f10151a = new BeaconReport();
                }
            }
        }
        return f10151a;
    }

    public BeaconPubParams getCommonParams(Context context) {
        if (context == null) {
            return null;
        }
        return BeaconPubParams.getPubParams(context);
    }

    public String getOAID() {
        return DeviceInfo.m12984k().m12976s();
    }

    public void getQimei(IAsyncQimeiListener iAsyncQimeiListener) {
        QimeiSDK.getInstance().getQimei(iAsyncQimeiListener);
    }

    public String getSDKVersion() {
        return "4.1.13";
    }

    public EventResult report(BeaconEvent beaconEvent) {
        if (TextUtils.isEmpty(beaconEvent.getCode())) {
            return EventResult.C3305a.m12625a(106);
        }
        BeaconEvent build = BeaconEvent.newBuilder(beaconEvent).build();
        EventModule eventModule = (EventModule) BeaconInfo.m13006d().m13013a(ModuleName.EVENT);
        if (eventModule != null && eventModule.m12616d()) {
            return eventModule.m12623a(build);
        }
        HashMap hashMap = new HashMap();
        hashMap.put("b_e", build);
        BeaconBus.m13071a().m13068a(new BusEvent(6, hashMap));
        return new EventResult(0, -1L, "Beacon SDK not init beaconEvent add to cache!");
    }

    public void resumeReport() {
        ELog.m12910a("BeaconReport", "resume report by user.", new Object[0]);
        AbsAsyncTask.m13063a().mo13046b();
        BeaconNet.m12758c().m12756e();
    }

    public void setAdditionalParams(@NonNull Map<String, String> map) {
        setAdditionalParams(this.f10154d, map);
    }

    public void setAppVersion(String str) {
        if (!TextUtils.isEmpty(str)) {
            AppInfo.f9830a = str;
        }
    }

    public void setChannelID(String str) {
        this.f10157g = str;
        BeaconInfo.m13006d().m13012a(str);
    }

    public void setCollectAndroidID(boolean z) {
        HashMap hashMap = new HashMap();
        hashMap.put("u_c_a_i_e", Boolean.valueOf(z));
        BeaconBus.m13071a().m13066b(new BusEvent(8, hashMap));
    }

    public void setCollectImei(boolean z) {
        HashMap hashMap = new HashMap();
        hashMap.put("u_c_i_e", Boolean.valueOf(z));
        BeaconBus.m13071a().m13066b(new BusEvent(8, hashMap));
    }

    public void setCollectMac(boolean z) {
        HashMap hashMap = new HashMap();
        hashMap.put("u_c_m_e", Boolean.valueOf(z));
        BeaconBus.m13071a().m13066b(new BusEvent(8, hashMap));
    }

    public void setCollectProcessInfo(boolean z) {
        HashMap hashMap = new HashMap();
        hashMap.put("u_c_p_i_e", Boolean.valueOf(z));
        BeaconBus.m13071a().m13066b(new BusEvent(8, hashMap));
    }

    public void setLogAble(boolean z) {
        this.f10156f = z;
        ELog.m12907a(z);
    }

    @Deprecated
    public void setOAID(String str) {
    }

    public void setOmgID(String str) {
        QimeiSDK.getInstance().setOmgId(str);
    }

    public void setQQ(String str) {
        AppInfo.m13030a(str);
    }

    public void setStrictMode(boolean z) {
        StrictMode.f9891a.set(z);
    }

    public void setUserID(String str) {
        setUserID(this.f10154d, str);
    }

    public synchronized void start(@NonNull Context context, @NonNull String str, @Nullable BeaconConfig beaconConfig) {
        if (!this.f10153c) {
            StrictMode.m12889a("Context", context);
            this.f10152b = context.getApplicationContext();
            StrictMode.m12889a(TbsCoreSettings.TBS_SETTINGS_APP_KEY, str);
            this.f10154d = str;
            this.f10155e = beaconConfig;
            BeaconInfo.m13006d().m13014a(context);
            AttaReport.m13056b().m13057a(beaconConfig != null && beaconConfig.isForceEnableAtta());
            ((Application) this.f10152b).registerActivityLifecycleCallbacks(new SimpleLifecycleCallbacks());
            AbsAsyncTask.m13063a().mo13048a(new RunnableC3304a());
            this.f10153c = true;
        }
    }

    public void stopReport(boolean z) {
        ELog.m12910a("BeaconReport", "stop report by user.", new Object[0]);
        AbsAsyncTask.m13063a().mo13047a(z);
        BeaconNet.m12758c().close();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m12634a() {
        ELog.m12907a(this.f10156f);
        BeaconConfig beaconConfig = this.f10155e;
        if (beaconConfig != null) {
            ELog.m12910a("BeaconReport", beaconConfig.toString(), new Object[0]);
            Constant.m12795a(this.f10155e.getConfigHost(), this.f10155e.getUploadHost());
            m12628d();
            BeaconInfo.m13006d().m13011a(this.f10155e.isEnableQmsp());
        }
        BeaconNet c = BeaconNet.m12758c();
        Context context = this.f10152b;
        BeaconConfig beaconConfig2 = this.f10155e;
        c.m12767a(context, beaconConfig2 == null ? null : beaconConfig2.getHttpAdapter());
        BeaconProperties.m12967a().m12966a(this.f10152b);
        AppInfo.m13020f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m12632b() {
        BeaconInfo d = BeaconInfo.m13006d();
        d.m13014a(this.f10152b);
        d.m13007c(this.f10154d);
        QimeiSDK.getInstance().setAppKey(this.f10154d);
        d.m13012a(this.f10157g);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m12630c() {
        ModuleName[] values = ModuleName.values();
        for (ModuleName moduleName : values) {
            try {
                BeaconModule.f10159a.put(moduleName, EventUtils.m12663c(moduleName.getClassName()));
            } catch (Exception e) {
                ELog.m12904b("init Module error: " + e.getMessage(), new Object[0]);
                ELog.m12908a(e);
            }
        }
        for (ModuleName moduleName2 : values) {
            BeaconModule beaconModule = BeaconModule.f10159a.get(moduleName2);
            if (beaconModule != null) {
                beaconModule.mo12611a(this.f10152b);
            }
        }
        QimeiSDK.getInstance().init(this.f10152b);
    }

    /* renamed from: d */
    private void m12628d() {
        HashMap hashMap = new HashMap();
        hashMap.put("u_c_a_e", Boolean.valueOf(this.f10155e.isAuditEnable()));
        hashMap.put("u_c_b_e", Boolean.valueOf(this.f10155e.isBidEnable()));
        hashMap.put("u_c_m_e", Boolean.valueOf(this.f10155e.isCollectMACEnable()));
        hashMap.put("u_c_i_e", Boolean.valueOf(this.f10155e.isCollectIMEIEnable()));
        hashMap.put("u_c_a_i_e", Boolean.valueOf(this.f10155e.isCollectAndroidIdEnable()));
        hashMap.put("u_c_p_i_e", Boolean.valueOf(this.f10155e.isCollectProcessInfoEnable()));
        hashMap.put("u_c_d_s", Integer.valueOf(this.f10155e.getMaxDBCount()));
        hashMap.put("u_c_p_s", Boolean.valueOf(this.f10155e.isPagePathEnable()));
        BeaconBus.m13071a().m13066b(new BusEvent(8, hashMap));
        HashMap hashMap2 = new HashMap();
        hashMap2.put("s_e_e", Boolean.valueOf(this.f10155e.isEventReportEnable()));
        BeaconBus.m13071a().m13066b(new BusEvent(7, hashMap2));
        HashMap hashMap3 = new HashMap();
        hashMap3.put("u_c_r_p", Long.valueOf(this.f10155e.getRealtimePollingTime()));
        hashMap3.put("u_c_n_p", Long.valueOf(this.f10155e.getNormalPollingTIme()));
        BeaconBus.m13071a().m13066b(new BusEvent(11, hashMap3));
    }

    @Nullable
    public Qimei getQimei() {
        return QimeiSDK.getInstance().getQimei();
    }

    public void setAdditionalParams(String str, @NonNull Map<String, String> map) {
        HashMap hashMap = new HashMap();
        hashMap.put("i_c_ad", new HashMap(map));
        hashMap.put("i_c_ak", str);
        BeaconBus.m13071a().m13066b(new BusEvent(3, hashMap));
    }

    public void setUserID(String str, String str2) {
        HashMap hashMap = new HashMap();
        hashMap.put("i_c_ak", str);
        hashMap.put("i_c_u_i", str2);
        BeaconBus.m13071a().m13066b(new BusEvent(4, hashMap));
    }
}
