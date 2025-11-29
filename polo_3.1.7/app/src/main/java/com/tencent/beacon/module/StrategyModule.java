package com.tencent.beacon.module;

import android.content.Context;
import com.tencent.beacon.a.e.c;
import com.tencent.beacon.base.net.c.e;
import com.tencent.beacon.c.b;
import com.tencent.beacon.c.g;
import com.tencent.beacon.c.h;

/* loaded from: classes2.dex */
public class StrategyModule implements BeaconModule {

    /* renamed from: a  reason: collision with root package name */
    public static final Object f6217a = new Object();

    /* renamed from: e  reason: collision with root package name */
    public boolean f6221e = false;

    /* renamed from: d  reason: collision with root package name */
    public b f6220d = b.a();

    /* renamed from: b  reason: collision with root package name */
    public com.tencent.beacon.c.a f6218b = com.tencent.beacon.c.a.a();

    /* renamed from: c  reason: collision with root package name */
    public h f6219c = new h(this);

    /* loaded from: classes2.dex */
    public class a implements e.a {
        public a() {
        }

        @Override // com.tencent.beacon.base.net.c.e.a
        public void a() {
            synchronized (StrategyModule.this) {
                if (!StrategyModule.this.c() && !StrategyModule.this.f6219c.a()) {
                    StrategyModule.this.d();
                }
            }
        }

        @Override // com.tencent.beacon.base.net.c.e.a
        public void b() {
        }
    }

    public StrategyModule() {
        g.b().a(this.f6218b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void d() {
        if (!this.f6219c.a()) {
            com.tencent.beacon.a.b.a.a().a(this.f6219c);
        }
    }

    public boolean c() {
        boolean z;
        synchronized (f6217a) {
            z = this.f6221e;
        }
        return z;
    }

    @Override // com.tencent.beacon.module.BeaconModule
    public void a(Context context) {
        c.a("[module] strategy module > TRUE", new Object[0]);
        this.f6219c.b();
        d();
        e.a(context, new a());
    }

    public b b() {
        return this.f6220d;
    }

    public void a(boolean z) {
        synchronized (f6217a) {
            this.f6221e = z;
        }
    }

    public com.tencent.beacon.c.a a() {
        return this.f6218b;
    }
}
