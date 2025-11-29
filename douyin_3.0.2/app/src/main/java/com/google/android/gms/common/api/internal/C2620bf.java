package com.google.android.gms.common.api.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.C2772e;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.AbstractC2736p;
import com.google.android.gms.common.api.C2554a;
import com.google.android.gms.common.api.internal.C2669d;
import com.google.android.gms.common.internal.C2865f;
import com.google.android.gms.signin.AbstractC3788e;
import com.google.android.gms.signin.C3783a;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import javax.annotation.concurrent.GuardedBy;

/* renamed from: com.google.android.gms.common.api.internal.bf */
/* loaded from: classes.dex */
public final class C2620bf implements AbstractC2633bs, AbstractC2681di {

    /* renamed from: c */
    final Map<C2554a.C2557c<?>, C2554a.AbstractC2566f> f19009c;

    /* renamed from: e */
    int f19011e;

    /* renamed from: f */
    final C2610aw f19012f;

    /* renamed from: g */
    final AbstractC2634bt f19013g;

    /* renamed from: h */
    private final Lock f19014h;

    /* renamed from: i */
    private final Condition f19015i;

    /* renamed from: j */
    private final Context f19016j;

    /* renamed from: k */
    private final C2772e f19017k;

    /* renamed from: l */
    private final HandlerC2622bh f19018l;

    /* renamed from: m */
    private final C2865f f19019m;

    /* renamed from: n */
    private final Map<C2554a<?>, Boolean> f19020n;

    /* renamed from: o */
    private final C2554a.AbstractC2555a<? extends AbstractC3788e, C3783a> f19021o;

    /* renamed from: p */
    private volatile AbstractC2619be f19022p;

    /* renamed from: d */
    final Map<C2554a.C2557c<?>, ConnectionResult> f19010d = new HashMap();

    /* renamed from: q */
    private ConnectionResult f19023q = null;

    public C2620bf(Context context, C2610aw awVar, Lock lock, Looper looper, C2772e eVar, Map<C2554a.C2557c<?>, C2554a.AbstractC2566f> map, C2865f fVar, Map<C2554a<?>, Boolean> map2, C2554a.AbstractC2555a<? extends AbstractC3788e, C3783a> aVar, ArrayList<C2680dh> arrayList, AbstractC2634bt btVar) {
        this.f19016j = context;
        this.f19014h = lock;
        this.f19017k = eVar;
        this.f19009c = map;
        this.f19019m = fVar;
        this.f19020n = map2;
        this.f19021o = aVar;
        this.f19012f = awVar;
        this.f19013g = btVar;
        ArrayList<C2680dh> arrayList2 = arrayList;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            C2680dh dhVar = arrayList2.get(i);
            i++;
            dhVar.m19569a(this);
        }
        this.f19018l = new HandlerC2622bh(this, looper);
        this.f19015i = lock.newCondition();
        this.f19022p = new C2609av(this);
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2633bs
    /* renamed from: a */
    public final boolean mo19530a(AbstractC2716s sVar) {
        return false;
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2633bs
    /* renamed from: h */
    public final void mo19513h() {
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2633bs
    @GuardedBy("mLock")
    /* renamed from: a */
    public final <A extends C2554a.AbstractC2556b, R extends AbstractC2736p, T extends C2669d.AbstractC2670a<R, A>> T mo19537a(@NonNull T t) {
        t.m19763i();
        return (T) this.f19022p.mo19663a((AbstractC2619be) t);
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2633bs
    @GuardedBy("mLock")
    /* renamed from: b */
    public final <A extends C2554a.AbstractC2556b, T extends C2669d.AbstractC2670a<? extends AbstractC2736p, A>> T mo19527b(@NonNull T t) {
        t.m19763i();
        return (T) this.f19022p.mo19661b(t);
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2633bs
    @GuardedBy("mLock")
    /* renamed from: a */
    public final void mo19541a() {
        this.f19022p.mo19660c();
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2633bs
    @GuardedBy("mLock")
    /* renamed from: b */
    public final ConnectionResult mo19528b() {
        mo19541a();
        while (mo19515g()) {
            try {
                this.f19015i.await();
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                return new ConnectionResult(15, null);
            }
        }
        if (mo19517f()) {
            return ConnectionResult.f18781w;
        }
        ConnectionResult connectionResult = this.f19023q;
        return connectionResult != null ? connectionResult : new ConnectionResult(13, null);
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2633bs
    @GuardedBy("mLock")
    /* renamed from: a */
    public final ConnectionResult mo19540a(long j, TimeUnit timeUnit) {
        mo19541a();
        long nanos = timeUnit.toNanos(j);
        while (mo19515g()) {
            if (nanos <= 0) {
                mo19524c();
                return new ConnectionResult(14, null);
            }
            try {
                nanos = this.f19015i.awaitNanos(nanos);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                return new ConnectionResult(15, null);
            }
            Thread.currentThread().interrupt();
            return new ConnectionResult(15, null);
        }
        if (mo19517f()) {
            return ConnectionResult.f18781w;
        }
        ConnectionResult connectionResult = this.f19023q;
        return connectionResult != null ? connectionResult : new ConnectionResult(13, null);
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2633bs
    @GuardedBy("mLock")
    /* renamed from: c */
    public final void mo19524c() {
        if (this.f19022p.mo19662b()) {
            this.f19010d.clear();
        }
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2633bs
    @Nullable
    @GuardedBy("mLock")
    /* renamed from: a */
    public final ConnectionResult mo19538a(@NonNull C2554a<?> aVar) {
        C2554a.C2557c<?> c = aVar.m19857c();
        if (!this.f19009c.containsKey(c)) {
            return null;
        }
        if (this.f19009c.get(c).m19847b()) {
            return ConnectionResult.f18781w;
        }
        if (this.f19010d.containsKey(c)) {
            return this.f19010d.get(c);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public final void m19654d() {
        this.f19014h.lock();
        try {
            this.f19022p = new C2598ak(this, this.f19019m, this.f19020n, this.f19017k, this.f19021o, this.f19014h, this.f19016j);
            this.f19022p.mo19667a();
            this.f19015i.signalAll();
        } finally {
            this.f19014h.unlock();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public final void m19653e() {
        this.f19014h.lock();
        try {
            this.f19012f.m19675m();
            this.f19022p = new C2595ah(this);
            this.f19022p.mo19667a();
            this.f19015i.signalAll();
        } finally {
            this.f19014h.unlock();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m19659a(ConnectionResult connectionResult) {
        this.f19014h.lock();
        try {
            this.f19023q = connectionResult;
            this.f19022p = new C2609av(this);
            this.f19022p.mo19667a();
            this.f19015i.signalAll();
        } finally {
            this.f19014h.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2633bs
    /* renamed from: f */
    public final boolean mo19517f() {
        return this.f19022p instanceof C2595ah;
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2633bs
    /* renamed from: g */
    public final boolean mo19515g() {
        return this.f19022p instanceof C2598ak;
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2633bs
    @GuardedBy("mLock")
    /* renamed from: i */
    public final void mo19511i() {
        if (mo19517f()) {
            ((C2595ah) this.f19022p).m19740d();
        }
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2681di
    /* renamed from: a */
    public final void mo19464a(@NonNull ConnectionResult connectionResult, @NonNull C2554a<?> aVar, boolean z) {
        this.f19014h.lock();
        try {
            this.f19022p.mo19664a(connectionResult, aVar, z);
        } finally {
            this.f19014h.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.AbstractC2581i.AbstractC2583b
    /* renamed from: a */
    public final void mo19466a(@Nullable Bundle bundle) {
        this.f19014h.lock();
        try {
            this.f19022p.mo19665a(bundle);
        } finally {
            this.f19014h.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.AbstractC2581i.AbstractC2583b
    /* renamed from: a */
    public final void mo19467a(int i) {
        this.f19014h.lock();
        try {
            this.f19022p.mo19666a(i);
        } finally {
            this.f19014h.unlock();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m19657a(AbstractC2621bg bgVar) {
        this.f19018l.sendMessage(this.f19018l.obtainMessage(1, bgVar));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m19656a(RuntimeException runtimeException) {
        this.f19018l.sendMessage(this.f19018l.obtainMessage(2, runtimeException));
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2633bs
    /* renamed from: a */
    public final void mo19529a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        String concat = String.valueOf(str).concat("  ");
        printWriter.append((CharSequence) str).append("mState=").println(this.f19022p);
        for (C2554a<?> aVar : this.f19020n.keySet()) {
            printWriter.append((CharSequence) str).append((CharSequence) aVar.m19856d()).println(":");
            this.f19009c.get(aVar.m19857c()).m19848a(concat, fileDescriptor, printWriter, strArr);
        }
    }
}
