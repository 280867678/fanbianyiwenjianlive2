package com.tencent.beacon.module;

import android.content.Context;
import com.tencent.beacon.base.net.p033c.NetworkStateReceiver;
import com.tencent.beacon.p023a.p025b.AbsAsyncTask;
import com.tencent.beacon.p023a.p028e.ELog;
import com.tencent.beacon.p034c.BeaconStrategy;
import com.tencent.beacon.p034c.DefaultStrategy;
import com.tencent.beacon.p034c.StrategyHolder;
import com.tencent.beacon.p034c.StrategyQueryTask;

/* loaded from: classes2.dex */
public class StrategyModule implements BeaconModule {

    /* renamed from: a */
    public static final Object f10169a = new Object();

    /* renamed from: e */
    public boolean f10173e = false;

    /* renamed from: d */
    public DefaultStrategy f10172d = DefaultStrategy.m12744a();

    /* renamed from: b */
    public BeaconStrategy f10170b = BeaconStrategy.m12751a();

    /* renamed from: c */
    public StrategyQueryTask f10171c = new StrategyQueryTask(this);

    /* renamed from: com.tencent.beacon.module.StrategyModule$a */
    /* loaded from: classes2.dex */
    public class C3306a implements NetworkStateReceiver.AbstractC3291a {
        public C3306a() {
        }

        @Override // com.tencent.beacon.base.net.p033c.NetworkStateReceiver.AbstractC3291a
        /* renamed from: a */
        public void mo12529a() {
            synchronized (StrategyModule.this) {
                if (!StrategyModule.this.m12606c() && !StrategyModule.this.f10171c.m12711a()) {
                    StrategyModule.this.m12605d();
                }
            }
        }

        @Override // com.tencent.beacon.base.net.p033c.NetworkStateReceiver.AbstractC3291a
        /* renamed from: b */
        public void mo12524b() {
        }
    }

    public StrategyModule() {
        StrategyHolder.m12715b().m12719a(this.f10170b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public synchronized void m12605d() {
        if (!this.f10171c.m12711a()) {
            AbsAsyncTask.m13063a().mo13048a(this.f10171c);
        }
    }

    /* renamed from: c */
    public boolean m12606c() {
        boolean z;
        synchronized (f10169a) {
            z = this.f10173e;
        }
        return z;
    }

    @Override // com.tencent.beacon.module.BeaconModule
    /* renamed from: a */
    public void mo12611a(Context context) {
        ELog.m12909a("[module] strategy module > TRUE", new Object[0]);
        this.f10171c.m12702b();
        m12605d();
        NetworkStateReceiver.m12770a(context, new C3306a());
    }

    /* renamed from: b */
    public DefaultStrategy m12608b() {
        return this.f10172d;
    }

    /* renamed from: a */
    public void m12609a(boolean z) {
        synchronized (f10169a) {
            this.f10173e = z;
        }
    }

    /* renamed from: a */
    public BeaconStrategy m12612a() {
        return this.f10170b;
    }
}
