package com.tencent.beacon.c;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.tencent.beacon.a.b.a;
import com.tencent.beacon.a.c.c;
import com.tencent.beacon.a.c.e;
import com.tencent.beacon.base.net.RequestType;
import com.tencent.beacon.base.net.a.b;
import com.tencent.beacon.base.net.a.k;
import com.tencent.beacon.base.net.d;
import com.tencent.beacon.module.StrategyModule;
import com.tencent.beacon.pack.CommonStrategy;
import com.tencent.beacon.pack.ModuleStrategy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: StrategyQueryTask.java */
/* loaded from: classes2.dex */
public class h implements Runnable, b<byte[]> {

    /* renamed from: a  reason: collision with root package name */
    public volatile boolean f6113a = false;

    /* renamed from: b  reason: collision with root package name */
    public final Context f6114b = c.d().c();

    /* renamed from: c  reason: collision with root package name */
    public final StrategyModule f6115c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f6116d;

    public h(StrategyModule strategyModule) {
        this.f6115c = strategyModule;
    }

    private void c() {
        f();
        this.f6113a = false;
    }

    private void d() {
        HashMap hashMap = new HashMap();
        hashMap.put("s_e_e", false);
        com.tencent.beacon.a.a.b.a().a(new com.tencent.beacon.a.a.c(7, hashMap));
    }

    private void e() {
        com.tencent.beacon.a.e.c.a("local strategyQuery finish!", new Object[0]);
        com.tencent.beacon.a.a.b.a().a(new com.tencent.beacon.a.a.c(10));
    }

    private void f() {
        long b2 = this.f6115c.a().b() * 60000;
        a.a().a(b2, this);
        com.tencent.beacon.a.e.c.a("[strategy] next time: %d", Long.valueOf(b2));
    }

    private void g() {
        if (j.b() || j.c()) {
            com.tencent.beacon.a.e.c.e("[strategy] query times or query success times arrive max, return!", new Object[0]);
            this.f6115c.a(true);
            return;
        }
        e k = e.k();
        d.c().a(k.a().a(RequestType.STRATEGY).a(100).b(101).a(c.d().f()).b(com.tencent.beacon.base.net.c.b.b(false)).a(com.tencent.beacon.base.net.c.b.b(true), 8081).b("A1", c.d().k()).b("A2", k.h()).b("A4", k.j()).b("A6", k.n()).b("A7", k.d()).b("A23", c.d().a()).b("A31", k.q()).b("A19", k.r()).b("A66", com.tencent.beacon.a.c.b.d(this.f6114b) ? "F" : "B").b("A67", com.tencent.beacon.a.c.b.c(this.f6114b)).b("A68", String.valueOf(com.tencent.beacon.a.c.b.b(this.f6114b))).b("A85", com.tencent.beacon.a.c.b.f5934f ? "Y" : "N").a(com.tencent.beacon.qimei.a.a().b().getQimeiMap()).a()).b(this);
    }

    public void b() {
        byte[] bArr;
        try {
            try {
                String string = com.tencent.beacon.a.d.a.a().getString("strategy_data", "");
                if (!TextUtils.isEmpty(string)) {
                    bArr = Base64.decode(string, 0);
                } else {
                    i a2 = j.a(this.f6114b, 101);
                    bArr = a2 != null ? a2.f6119c : null;
                }
                if (bArr != null) {
                    a(bArr, false);
                } else {
                    com.tencent.beacon.a.e.c.a("[strategy] local strategy is null!", new Object[0]);
                }
            } catch (Exception e2) {
                com.tencent.beacon.a.e.c.a(e2);
            }
        } finally {
            e();
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f6113a = true;
        if (!this.f6115c.a().e()) {
            g();
        }
    }

    public void a(byte[] bArr) {
        a(bArr, true);
        this.f6115c.a(true);
        c();
    }

    private void c(d dVar, b bVar, ModuleStrategy moduleStrategy) {
        ArrayList<String> arrayList = moduleStrategy.sampleEvent;
        if (arrayList != null && !arrayList.isEmpty()) {
            com.tencent.beacon.a.e.c.a("[strategy] mid: %d , SampleEventSet changed...", Byte.valueOf(moduleStrategy.mId));
            this.f6116d = true;
            dVar.b(com.tencent.beacon.a.e.b.a(moduleStrategy.sampleEvent));
            bVar.b(com.tencent.beacon.a.e.b.a(moduleStrategy.sampleEvent));
        }
    }

    @Override // com.tencent.beacon.base.net.a.b
    public void a(com.tencent.beacon.base.net.e eVar) {
        c();
    }

    public void a(byte[] bArr, boolean z) {
        try {
            CommonStrategy commonStrategy = new CommonStrategy();
            commonStrategy.readFrom(new com.tencent.beacon.pack.a(bArr));
            com.tencent.beacon.a.e.c.a("[strategy] -> common strategy: %s", commonStrategy);
            if (a(commonStrategy, a.a()) && z) {
                com.tencent.beacon.a.d.a.a().edit().putString("strategy_data", Base64.encodeToString(bArr, 0));
            }
            if (z) {
                j.d();
            }
        } catch (Throwable th) {
            com.tencent.beacon.a.e.c.a(th);
            com.tencent.beacon.a.e.c.b("[strategy] error to common strategy!", new Object[0]);
        }
    }

    private void b(d dVar, b bVar, ModuleStrategy moduleStrategy) {
        ArrayList<String> arrayList = moduleStrategy.preventEventCode;
        if (arrayList != null && !arrayList.isEmpty()) {
            com.tencent.beacon.a.e.c.a("[strategy] mid: %d , PreventEventCode changed...", Byte.valueOf(moduleStrategy.mId));
            this.f6116d = true;
            dVar.a(com.tencent.beacon.a.e.b.a(moduleStrategy.preventEventCode));
            bVar.a(com.tencent.beacon.a.e.b.a(moduleStrategy.preventEventCode));
        }
    }

    public boolean a(CommonStrategy commonStrategy, a aVar) {
        if (commonStrategy == null || aVar == null) {
            return false;
        }
        String a2 = com.tencent.beacon.base.net.c.b.a(commonStrategy.url);
        if (!a2.equals(com.tencent.beacon.base.net.c.b.b(true))) {
            com.tencent.beacon.a.e.c.a("[strategy] url changed to: %s", commonStrategy.url);
            this.f6116d = true;
            com.tencent.beacon.base.net.c.b.d(a2);
        }
        if (commonStrategy.queryInterval != aVar.b()) {
            com.tencent.beacon.a.e.c.a("[strategy] QueryPeriod changed to: %d", Integer.valueOf(commonStrategy.queryInterval));
            this.f6116d = true;
            aVar.a(commonStrategy.queryInterval);
        }
        if (a(commonStrategy.moduleList)) {
            this.f6116d = true;
        }
        if (a(commonStrategy.cloudParas, aVar)) {
            this.f6116d = true;
        }
        return this.f6116d;
    }

    public boolean a(ArrayList<ModuleStrategy> arrayList) {
        d d2 = this.f6115c.a().d();
        if (arrayList == null) {
            d2.a(false);
            d();
            return false;
        }
        b b2 = this.f6115c.b();
        Iterator<ModuleStrategy> it = arrayList.iterator();
        while (it.hasNext()) {
            ModuleStrategy next = it.next();
            if (next.mId == d2.a()) {
                a(d2, next);
                a(next);
                a(d2, b2, next);
                b(d2, b2, next);
                c(d2, b2, next);
            }
        }
        return this.f6116d;
    }

    private void a(d dVar, b bVar, ModuleStrategy moduleStrategy) {
        if (moduleStrategy.detail != null) {
            com.tencent.beacon.a.e.c.a("[strategy] mid: %d , detail changed...", Byte.valueOf(moduleStrategy.mId));
            dVar.a(moduleStrategy.detail);
            bVar.a(moduleStrategy.detail);
            this.f6116d = true;
        }
    }

    private void a(d dVar, ModuleStrategy moduleStrategy) {
        boolean z = moduleStrategy.onOff == 1;
        if (dVar.b() != z) {
            com.tencent.beacon.a.e.c.a("[strategy] mid: %d , isUsable changed: %b ", Byte.valueOf(moduleStrategy.mId), Boolean.valueOf(z));
            dVar.a(z);
            this.f6116d = true;
        }
    }

    private void a(ModuleStrategy moduleStrategy) {
        String a2 = com.tencent.beacon.base.net.c.b.a(moduleStrategy.url);
        if (!com.tencent.beacon.base.net.c.b.a(true).equals(a2)) {
            com.tencent.beacon.a.e.c.a("[strategy] mid: %d , url changed: %s", Byte.valueOf(moduleStrategy.mId), moduleStrategy.url);
            com.tencent.beacon.base.net.c.b.b(a2);
            this.f6116d = true;
        }
    }

    private boolean a(Map<String, String> map, a aVar) {
        if (aVar == null || map == null) {
            return false;
        }
        aVar.a(map);
        return true;
    }

    public boolean a() {
        return this.f6113a;
    }
}
