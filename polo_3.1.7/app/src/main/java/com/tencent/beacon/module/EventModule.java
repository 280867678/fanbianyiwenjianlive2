package com.tencent.beacon.module;

import android.content.Context;
import android.support.annotation.NonNull;
import android.text.TextUtils;
import com.tencent.beacon.a.a.d;
import com.tencent.beacon.base.net.c.e;
import com.tencent.beacon.event.EventBean;
import com.tencent.beacon.event.b.a;
import com.tencent.beacon.event.b.b;
import com.tencent.beacon.event.b.c;
import com.tencent.beacon.event.f;
import com.tencent.beacon.event.open.BeaconEvent;
import com.tencent.beacon.event.open.EventResult;
import com.tencent.beacon.qimei.Qimei;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes2.dex */
public class EventModule implements BeaconModule, d, e.a {

    /* renamed from: a  reason: collision with root package name */
    public static final Map<String, Map<String, String>> f6208a = new ConcurrentHashMap(3);

    /* renamed from: b  reason: collision with root package name */
    public static final Map<String, String> f6209b = new ConcurrentHashMap(3);

    /* renamed from: c  reason: collision with root package name */
    public final List<c> f6210c = new ArrayList(3);

    /* renamed from: d  reason: collision with root package name */
    public AtomicInteger f6211d = new AtomicInteger(0);

    /* renamed from: e  reason: collision with root package name */
    public AtomicBoolean f6212e = new AtomicBoolean(false);

    /* renamed from: f  reason: collision with root package name */
    public boolean f6213f = true;

    /* renamed from: g  reason: collision with root package name */
    public StrategyModule f6214g;

    /* renamed from: h  reason: collision with root package name */
    public f f6215h;

    /* renamed from: i  reason: collision with root package name */
    public volatile boolean f6216i;

    private String c(String str) {
        return TextUtils.isEmpty(str) ? com.tencent.beacon.a.c.c.d().f() : str;
    }

    private void e() {
        this.f6210c.add(new b());
        this.f6210c.add(new a());
        for (int i2 = 1; i2 < this.f6210c.size(); i2++) {
            this.f6210c.get(i2 - 1).a(this.f6210c.get(i2));
        }
    }

    private void f() {
        com.tencent.beacon.a.a.b.a().a(7, this);
        if (this.f6213f) {
            this.f6215h = new com.tencent.beacon.event.b();
            this.f6215h.a();
        }
    }

    private void g() {
        com.tencent.beacon.a.a.b.a().a(3, this);
        com.tencent.beacon.a.a.b.a().a(4, this);
        com.tencent.beacon.a.a.b.a().a(6, this);
        com.tencent.beacon.a.a.b.a().a(1, this);
    }

    @Override // com.tencent.beacon.module.BeaconModule
    public void a(Context context) {
        this.f6214g = (StrategyModule) BeaconModule.f6207a.get(ModuleName.STRATEGY);
        e();
        f();
        g();
        e.a(context, this);
        this.f6216i = true;
    }

    @NonNull
    public String b(String str) {
        String str2;
        String c2 = c(str);
        return (!TextUtils.isEmpty(c2) && (str2 = f6209b.get(c2)) != null) ? str2 : "10000";
    }

    public boolean d() {
        return this.f6216i;
    }

    @Override // com.tencent.beacon.a.a.d
    public void onEvent(com.tencent.beacon.a.a.c cVar) {
        int i2 = cVar.f5902a;
        if (i2 == 1) {
            com.tencent.beacon.a.a.b.a().a(12, this);
        } else if (i2 == 12) {
            Object obj = cVar.f5903b.get("e_q_e_k");
            if (obj instanceof BeaconEvent) {
                BeaconEvent beaconEvent = (BeaconEvent) obj;
                beaconEvent.getParams().put("A93", "Y");
                com.tencent.beacon.a.e.c.a("qimei empty cache report , appKey: %s, event: %s", beaconEvent.getAppKey(), beaconEvent.getCode());
                a(beaconEvent);
            }
        } else if (i2 == 3) {
            a((String) cVar.f5903b.get("i_c_ak"), (HashMap) cVar.f5903b.get("i_c_ad"));
        } else if (i2 == 4) {
            a((String) cVar.f5903b.get("i_c_ak"), (String) cVar.f5903b.get("i_c_u_i"));
        } else if (i2 == 6) {
            Object obj2 = cVar.f5903b.get("b_e");
            if (obj2 instanceof BeaconEvent) {
                a((BeaconEvent) obj2);
            }
        } else if (i2 == 7) {
            this.f6213f = ((Boolean) cVar.f5903b.get("s_e_e")).booleanValue();
        }
    }

    public f c() {
        return this.f6215h;
    }

    @Override // com.tencent.beacon.base.net.c.e.a
    public void b() {
        this.f6215h.c();
    }

    public EventResult a(@NonNull BeaconEvent beaconEvent) {
        StrategyModule strategyModule;
        com.tencent.beacon.a.e.c.a("[EventModule]", 0, "event: %s. go in EventModule", beaconEvent.getCode());
        if (!this.f6213f) {
            com.tencent.beacon.a.e.c.a("[EventModule]", 1, "event: %s. EventModule is not enable", beaconEvent.getCode());
            return EventResult.a.a(102);
        }
        com.tencent.beacon.a.e.e.a(beaconEvent.getParams());
        StrategyModule strategyModule2 = this.f6214g;
        if (strategyModule2 != null && strategyModule2.b().a(beaconEvent.getCode())) {
            com.tencent.beacon.a.e.c.a("[EventModule]", 1, "event: %s.  is not allowed in strategy (false)", beaconEvent.getCode());
            return EventResult.a.a(100);
        } else if (!beaconEvent.isSucceed() || (strategyModule = this.f6214g) == null || strategyModule.b().b(beaconEvent.getCode())) {
            beaconEvent.setAppKey(c(beaconEvent.getAppKey()));
            EventBean b2 = this.f6210c.get(0).b(beaconEvent);
            if (b2 == null) {
                return EventResult.a.a(105);
            }
            Qimei b3 = com.tencent.beacon.qimei.a.a().b();
            if (b3 == null || b3.isEmpty()) {
                if (this.f6211d.addAndGet(1) > 64) {
                    String format = String.format("qimei empty cache count over max , appKey: %s, event: %s", beaconEvent.getAppKey(), beaconEvent.getCode());
                    com.tencent.beacon.a.e.c.a(format, new Object[0]);
                    if (this.f6212e.compareAndSet(false, true)) {
                        com.tencent.beacon.a.b.d.b().a("510", format);
                    }
                } else {
                    com.tencent.beacon.a.e.c.a("qimei empty and add to cache , appKey: %s, event: %s", beaconEvent.getAppKey(), beaconEvent.getCode());
                    BeaconEvent build = BeaconEvent.newBuilder(beaconEvent).build();
                    HashMap hashMap = new HashMap();
                    hashMap.put("e_q_e_k", build);
                    com.tencent.beacon.a.a.b.a().a(new com.tencent.beacon.a.a.c(12, hashMap));
                }
            }
            return this.f6215h.a(beaconEvent.getParams().get("A100"), b2);
        } else {
            com.tencent.beacon.a.e.c.a("[EventModule]", 1, "event: %s. is sampled by svr rate (false)", beaconEvent.getCode());
            return EventResult.a.a(101);
        }
    }

    public void a(String str, String str2) {
        f6209b.put(c(str), com.tencent.beacon.event.c.c.b(str2));
    }

    public void a(String str, Map<String, String> map) {
        if (map == null || map.isEmpty() || map.size() >= 50) {
            Object[] objArr = new Object[1];
            objArr[0] = Integer.valueOf(map == null ? 0 : map.size());
            com.tencent.beacon.a.e.c.a("setAdditionalParams error , params.size: %s", objArr);
            return;
        }
        String c2 = c(str);
        Map<String, String> map2 = f6208a.get(c2);
        if (map2 == null) {
            f6208a.put(c2, new HashMap(map));
        } else if (map2.size() + map.size() >= 50) {
            com.tencent.beacon.a.e.c.a("setAdditionalParams error , params.size: can not more than 50", new Object[0]);
        } else {
            map2.putAll(map);
            f6208a.put(c2, map2);
        }
    }

    public Map<String, String> a(String str) {
        return f6208a.get(c(str));
    }

    @Override // com.tencent.beacon.base.net.c.e.a
    public void a() {
        this.f6215h.b();
    }
}
