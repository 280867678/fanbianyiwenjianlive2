package com.tencent.beacon.module;

import android.content.Context;
import android.support.annotation.NonNull;
import android.text.TextUtils;
import com.tencent.beacon.base.net.p033c.NetworkStateReceiver;
import com.tencent.beacon.event.EventBean;
import com.tencent.beacon.event.EventManager;
import com.tencent.beacon.event.IEventManager;
import com.tencent.beacon.event.open.BeaconEvent;
import com.tencent.beacon.event.open.EventResult;
import com.tencent.beacon.event.p036b.DTEventHandler;
import com.tencent.beacon.event.p036b.DefEventHandler;
import com.tencent.beacon.event.p036b.EventHandler;
import com.tencent.beacon.event.p037c.EventUtils;
import com.tencent.beacon.p023a.p024a.BeaconBus;
import com.tencent.beacon.p023a.p024a.BusEvent;
import com.tencent.beacon.p023a.p024a.EventObserver;
import com.tencent.beacon.p023a.p025b.AttaReport;
import com.tencent.beacon.p023a.p026c.BeaconInfo;
import com.tencent.beacon.p023a.p028e.ELog;
import com.tencent.beacon.p023a.p028e.StrictMode;
import com.tencent.beacon.qimei.Qimei;
import com.tencent.beacon.qimei.QimeiInfo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes2.dex */
public class EventModule implements BeaconModule, EventObserver, NetworkStateReceiver.AbstractC3291a {

    /* renamed from: a */
    public static final Map<String, Map<String, String>> f10160a = new ConcurrentHashMap(3);

    /* renamed from: b */
    public static final Map<String, String> f10161b = new ConcurrentHashMap(3);

    /* renamed from: c */
    public final List<EventHandler> f10162c = new ArrayList(3);

    /* renamed from: d */
    public AtomicInteger f10163d = new AtomicInteger(0);

    /* renamed from: e */
    public AtomicBoolean f10164e = new AtomicBoolean(false);

    /* renamed from: f */
    public boolean f10165f = true;

    /* renamed from: g */
    public StrategyModule f10166g;

    /* renamed from: h */
    public IEventManager f10167h;

    /* renamed from: i */
    public volatile boolean f10168i;

    /* renamed from: c */
    private String m12617c(String str) {
        return TextUtils.isEmpty(str) ? BeaconInfo.m13006d().m13004f() : str;
    }

    /* renamed from: e */
    private void m12615e() {
        this.f10162c.add(new DefEventHandler());
        this.f10162c.add(new DTEventHandler());
        for (int i = 1; i < this.f10162c.size(); i++) {
            this.f10162c.get(i - 1).m12680a(this.f10162c.get(i));
        }
    }

    /* renamed from: f */
    private void m12614f() {
        BeaconBus.m13071a().m13069a(7, this);
        if (this.f10165f) {
            this.f10167h = new EventManager();
            this.f10167h.mo12645a();
        }
    }

    /* renamed from: g */
    private void m12613g() {
        BeaconBus.m13071a().m13069a(3, this);
        BeaconBus.m13071a().m13069a(4, this);
        BeaconBus.m13071a().m13069a(6, this);
        BeaconBus.m13071a().m13069a(1, this);
    }

    @Override // com.tencent.beacon.module.BeaconModule
    /* renamed from: a */
    public void mo12611a(Context context) {
        this.f10166g = (StrategyModule) BeaconModule.f10159a.get(ModuleName.STRATEGY);
        m12615e();
        m12614f();
        m12613g();
        NetworkStateReceiver.m12770a(context, this);
        this.f10168i = true;
    }

    @NonNull
    /* renamed from: b */
    public String m12619b(String str) {
        String str2;
        String c = m12617c(str);
        return (!TextUtils.isEmpty(c) && (str2 = f10161b.get(c)) != null) ? str2 : "10000";
    }

    /* renamed from: d */
    public boolean m12616d() {
        return this.f10168i;
    }

    @Override // com.tencent.beacon.p023a.p024a.EventObserver
    public void onEvent(BusEvent cVar) {
        int i = cVar.f9803a;
        if (i == 1) {
            BeaconBus.m13071a().m13069a(12, this);
        } else if (i == 12) {
            Object obj = cVar.f9804b.get("e_q_e_k");
            if (obj instanceof BeaconEvent) {
                BeaconEvent beaconEvent = (BeaconEvent) obj;
                beaconEvent.getParams().put("A93", "Y");
                ELog.m12909a("qimei empty cache report , appKey: %s, event: %s", beaconEvent.getAppKey(), beaconEvent.getCode());
                m12623a(beaconEvent);
            }
        } else if (i == 3) {
            m12620a((String) cVar.f9804b.get("i_c_ak"), (HashMap) cVar.f9804b.get("i_c_ad"));
        } else if (i == 4) {
            m12621a((String) cVar.f9804b.get("i_c_ak"), (String) cVar.f9804b.get("i_c_u_i"));
        } else if (i == 6) {
            Object obj2 = cVar.f9804b.get("b_e");
            if (obj2 instanceof BeaconEvent) {
                m12623a((BeaconEvent) obj2);
            }
        } else if (i == 7) {
            this.f10165f = ((Boolean) cVar.f9804b.get("s_e_e")).booleanValue();
        }
    }

    /* renamed from: c */
    public IEventManager m12618c() {
        return this.f10167h;
    }

    @Override // com.tencent.beacon.base.net.p033c.NetworkStateReceiver.AbstractC3291a
    /* renamed from: b */
    public void mo12524b() {
        this.f10167h.mo12641c();
    }

    /* renamed from: a */
    public EventResult m12623a(@NonNull BeaconEvent beaconEvent) {
        StrategyModule strategyModule;
        ELog.m12911a("[EventModule]", 0, "event: %s. go in EventModule", beaconEvent.getCode());
        if (!this.f10165f) {
            ELog.m12911a("[EventModule]", 1, "event: %s. EventModule is not enable", beaconEvent.getCode());
            return EventResult.C3305a.m12625a(102);
        }
        StrictMode.m12888a(beaconEvent.getParams());
        StrategyModule strategyModule2 = this.f10166g;
        if (strategyModule2 != null && strategyModule2.m12608b().m12743a(beaconEvent.getCode())) {
            ELog.m12911a("[EventModule]", 1, "event: %s.  is not allowed in strategy (false)", beaconEvent.getCode());
            return EventResult.C3305a.m12625a(100);
        } else if (!beaconEvent.isSucceed() || (strategyModule = this.f10166g) == null || strategyModule.m12608b().m12739b(beaconEvent.getCode())) {
            beaconEvent.setAppKey(m12617c(beaconEvent.getAppKey()));
            EventBean b = this.f10162c.get(0).m12678b(beaconEvent);
            if (b == null) {
                return EventResult.C3305a.m12625a(105);
            }
            Qimei b2 = QimeiInfo.m12534a().m12532b();
            if (b2 == null || b2.isEmpty()) {
                if (this.f10163d.addAndGet(1) > 64) {
                    String format = String.format("qimei empty cache count over max , appKey: %s, event: %s", beaconEvent.getAppKey(), beaconEvent.getCode());
                    ELog.m12909a(format, new Object[0]);
                    if (this.f10164e.compareAndSet(false, true)) {
                        AttaReport.m13056b().m13060a("510", format);
                    }
                } else {
                    ELog.m12909a("qimei empty and add to cache , appKey: %s, event: %s", beaconEvent.getAppKey(), beaconEvent.getCode());
                    BeaconEvent build = BeaconEvent.newBuilder(beaconEvent).build();
                    HashMap hashMap = new HashMap();
                    hashMap.put("e_q_e_k", build);
                    BeaconBus.m13071a().m13068a(new BusEvent(12, hashMap));
                }
            }
            return this.f10167h.mo12643a(beaconEvent.getParams().get("A100"), b);
        } else {
            ELog.m12911a("[EventModule]", 1, "event: %s. is sampled by svr rate (false)", beaconEvent.getCode());
            return EventResult.C3305a.m12625a(101);
        }
    }

    /* renamed from: a */
    public void m12621a(String str, String str2) {
        f10161b.put(m12617c(str), EventUtils.m12664b(str2));
    }

    /* renamed from: a */
    public void m12620a(String str, Map<String, String> map) {
        if (map == null || map.isEmpty() || map.size() >= 50) {
            Object[] objArr = new Object[1];
            objArr[0] = Integer.valueOf(map == null ? 0 : map.size());
            ELog.m12909a("setAdditionalParams error , params.size: %s", objArr);
            return;
        }
        String c = m12617c(str);
        Map<String, String> map2 = f10160a.get(c);
        if (map2 == null) {
            f10160a.put(c, new HashMap(map));
        } else if (map2.size() + map.size() >= 50) {
            ELog.m12909a("setAdditionalParams error , params.size: can not more than 50", new Object[0]);
        } else {
            map2.putAll(map);
            f10160a.put(c, map2);
        }
    }

    /* renamed from: a */
    public Map<String, String> m12622a(String str) {
        return f10160a.get(m12617c(str));
    }

    @Override // com.tencent.beacon.base.net.p033c.NetworkStateReceiver.AbstractC3291a
    /* renamed from: a */
    public void mo12529a() {
        this.f10167h.mo12642b();
    }
}
