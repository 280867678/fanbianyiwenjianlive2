package com.tencent.beacon.p034c;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.tencent.beacon.base.net.BeaconNet;
import com.tencent.beacon.base.net.NetFailure;
import com.tencent.beacon.base.net.RequestType;
import com.tencent.beacon.base.net.p031a.Callback;
import com.tencent.beacon.base.net.p031a.JceRequestEntity;
import com.tencent.beacon.base.net.p033c.Constant;
import com.tencent.beacon.module.StrategyModule;
import com.tencent.beacon.p023a.p024a.BeaconBus;
import com.tencent.beacon.p023a.p024a.BusEvent;
import com.tencent.beacon.p023a.p025b.AbsAsyncTask;
import com.tencent.beacon.p023a.p026c.AppInfo;
import com.tencent.beacon.p023a.p026c.BeaconInfo;
import com.tencent.beacon.p023a.p026c.DeviceInfo;
import com.tencent.beacon.p023a.p027d.BeaconProperties;
import com.tencent.beacon.p023a.p028e.CoreUtils;
import com.tencent.beacon.p023a.p028e.ELog;
import com.tencent.beacon.pack.CommonStrategy;
import com.tencent.beacon.pack.JceInputStream;
import com.tencent.beacon.pack.ModuleStrategy;
import com.tencent.beacon.qimei.QimeiInfo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: com.tencent.beacon.c.h */
/* loaded from: classes2.dex */
public class StrategyQueryTask implements Runnable, Callback<byte[]> {

    /* renamed from: a */
    public volatile boolean f10044a = false;

    /* renamed from: b */
    public final Context f10045b = BeaconInfo.m13006d().m13008c();

    /* renamed from: c */
    public final StrategyModule f10046c;

    /* renamed from: d */
    public boolean f10047d;

    public StrategyQueryTask(StrategyModule strategyModule) {
        this.f10046c = strategyModule;
    }

    /* renamed from: c */
    private void m12700c() {
        m12696f();
        this.f10044a = false;
    }

    /* renamed from: d */
    private void m12698d() {
        HashMap hashMap = new HashMap();
        hashMap.put("s_e_e", false);
        BeaconBus.m13071a().m13068a(new BusEvent(7, hashMap));
    }

    /* renamed from: e */
    private void m12697e() {
        ELog.m12909a("local strategyQuery finish!", new Object[0]);
        BeaconBus.m13071a().m13068a(new BusEvent(10));
    }

    /* renamed from: f */
    private void m12696f() {
        long b = this.f10046c.m12612a().m12748b() * 60000;
        AbsAsyncTask.m13063a().mo13049a(b, this);
        ELog.m12909a("[strategy] next time: %d", Long.valueOf(b));
    }

    /* renamed from: g */
    private void m12695g() {
        if (StrategyUtils.m12691b() || StrategyUtils.m12690c()) {
            ELog.m12897e("[strategy] query times or query success times arrive max, return!", new Object[0]);
            this.f10046c.m12609a(true);
            return;
        }
        DeviceInfo k = DeviceInfo.m12984k();
        BeaconNet.m12758c().m12764a(JceRequestEntity.m12854a().m12844a(RequestType.STRATEGY).m12845a(100).m12838b(101).m12842a(BeaconInfo.m13006d().m13004f()).m12837b(Constant.m12792b(false)).m12841a(Constant.m12792b(true), 8081).m12836b("A1", BeaconInfo.m13006d().m12999k()).m12836b("A2", k.m12987h()).m12836b("A4", k.m12985j()).m12836b("A6", k.m12981n()).m12836b("A7", k.m12991d()).m12836b("A23", BeaconInfo.m13006d().m13016a()).m12836b("A31", k.m12978q()).m12836b("A19", k.m12977r()).m12836b("A66", AppInfo.m13023d(this.f10045b) ? "F" : "B").m12836b("A67", AppInfo.m13025c(this.f10045b)).m12836b("A68", String.valueOf(AppInfo.m13028b(this.f10045b))).m12836b("A85", AppInfo.f9835f ? "Y" : "N").m12839a(QimeiInfo.m12534a().m12532b().getQimeiMap()).m12846a()).m12856b(this);
    }

    /* renamed from: b */
    public void m12702b() {
        byte[] bArr;
        try {
            try {
                String string = BeaconProperties.m12967a().getString("strategy_data", "");
                if (!TextUtils.isEmpty(string)) {
                    bArr = Base64.decode(string, 0);
                } else {
                    StrategyStoreBean a = StrategyUtils.m12693a(this.f10045b, 101);
                    bArr = a != null ? a.f10050c : null;
                }
                if (bArr != null) {
                    m12703a(bArr, false);
                } else {
                    ELog.m12909a("[strategy] local strategy is null!", new Object[0]);
                }
            } catch (Exception e) {
                ELog.m12908a(e);
            }
        } finally {
            m12697e();
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f10044a = true;
        if (!this.f10046c.m12612a().m12745e()) {
            m12695g();
        }
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo983a(byte[] bArr) {
        m12703a(bArr, true);
        this.f10046c.m12609a(true);
        m12700c();
    }

    /* renamed from: c */
    private void m12699c(ModuleStrategyBean dVar, DefaultStrategy bVar, ModuleStrategy moduleStrategy) {
        ArrayList<String> arrayList = moduleStrategy.sampleEvent;
        if (arrayList != null && !arrayList.isEmpty()) {
            ELog.m12909a("[strategy] mid: %d , SampleEventSet changed...", Byte.valueOf(moduleStrategy.mId));
            this.f10047d = true;
            dVar.m12723b(CoreUtils.m12928a(moduleStrategy.sampleEvent));
            bVar.m12737b(CoreUtils.m12928a(moduleStrategy.sampleEvent));
        }
    }

    @Override // com.tencent.beacon.base.net.p031a.Callback
    /* renamed from: a */
    public void mo985a(NetFailure eVar) {
        m12700c();
    }

    /* renamed from: a */
    public void m12703a(byte[] bArr, boolean z) {
        try {
            CommonStrategy commonStrategy = new CommonStrategy();
            commonStrategy.readFrom(new JceInputStream(bArr));
            ELog.m12909a("[strategy] -> common strategy: %s", commonStrategy);
            if (m12708a(commonStrategy, BeaconStrategy.m12751a()) && z) {
                BeaconProperties.m12967a().edit().putString("strategy_data", Base64.encodeToString(bArr, 0));
            }
            if (z) {
                StrategyUtils.m12689d();
            }
        } catch (Throwable th) {
            ELog.m12908a(th);
            ELog.m12904b("[strategy] error to common strategy!", new Object[0]);
        }
    }

    /* renamed from: b */
    private void m12701b(ModuleStrategyBean dVar, DefaultStrategy bVar, ModuleStrategy moduleStrategy) {
        ArrayList<String> arrayList = moduleStrategy.preventEventCode;
        if (arrayList != null && !arrayList.isEmpty()) {
            ELog.m12909a("[strategy] mid: %d , PreventEventCode changed...", Byte.valueOf(moduleStrategy.mId));
            this.f10047d = true;
            dVar.m12726a(CoreUtils.m12928a(moduleStrategy.preventEventCode));
            bVar.m12741a(CoreUtils.m12928a(moduleStrategy.preventEventCode));
        }
    }

    /* renamed from: a */
    public boolean m12708a(CommonStrategy commonStrategy, BeaconStrategy aVar) {
        if (commonStrategy == null || aVar == null) {
            return false;
        }
        String a = Constant.m12796a(commonStrategy.url);
        if (!a.equals(Constant.m12792b(true))) {
            ELog.m12909a("[strategy] url changed to: %s", commonStrategy.url);
            this.f10047d = true;
            Constant.m12790d(a);
        }
        if (commonStrategy.queryInterval != aVar.m12748b()) {
            ELog.m12909a("[strategy] QueryPeriod changed to: %d", Integer.valueOf(commonStrategy.queryInterval));
            this.f10047d = true;
            aVar.m12750a(commonStrategy.queryInterval);
        }
        if (m12706a(commonStrategy.moduleList)) {
            this.f10047d = true;
        }
        if (m12705a(commonStrategy.cloudParas, aVar)) {
            this.f10047d = true;
        }
        return this.f10047d;
    }

    /* renamed from: a */
    public boolean m12706a(ArrayList<ModuleStrategy> arrayList) {
        ModuleStrategyBean d = this.f10046c.m12612a().m12746d();
        if (arrayList == null) {
            d.m12725a(false);
            m12698d();
            return false;
        }
        DefaultStrategy b = this.f10046c.m12608b();
        Iterator<ModuleStrategy> it = arrayList.iterator();
        while (it.hasNext()) {
            ModuleStrategy next = it.next();
            if (next.mId == d.m12728a()) {
                m12709a(d, next);
                m12707a(next);
                m12710a(d, b, next);
                m12701b(d, b, next);
                m12699c(d, b, next);
            }
        }
        return this.f10047d;
    }

    /* renamed from: a */
    private void m12710a(ModuleStrategyBean dVar, DefaultStrategy bVar, ModuleStrategy moduleStrategy) {
        if (moduleStrategy.detail != null) {
            ELog.m12909a("[strategy] mid: %d , detail changed...", Byte.valueOf(moduleStrategy.mId));
            dVar.m12727a(moduleStrategy.detail);
            bVar.m12742a(moduleStrategy.detail);
            this.f10047d = true;
        }
    }

    /* renamed from: a */
    private void m12709a(ModuleStrategyBean dVar, ModuleStrategy moduleStrategy) {
        boolean z = moduleStrategy.onOff == 1;
        if (dVar.m12724b() != z) {
            ELog.m12909a("[strategy] mid: %d , isUsable changed: %b ", Byte.valueOf(moduleStrategy.mId), Boolean.valueOf(z));
            dVar.m12725a(z);
            this.f10047d = true;
        }
    }

    /* renamed from: a */
    private void m12707a(ModuleStrategy moduleStrategy) {
        String a = Constant.m12796a(moduleStrategy.url);
        if (!Constant.m12794a(true).equals(a)) {
            ELog.m12909a("[strategy] mid: %d , url changed: %s", Byte.valueOf(moduleStrategy.mId), moduleStrategy.url);
            Constant.m12793b(a);
            this.f10047d = true;
        }
    }

    /* renamed from: a */
    private boolean m12705a(Map<String, String> map, BeaconStrategy aVar) {
        if (aVar == null || map == null) {
            return false;
        }
        aVar.m12749a(map);
        return true;
    }

    /* renamed from: a */
    public boolean m12711a() {
        return this.f10044a;
    }
}
