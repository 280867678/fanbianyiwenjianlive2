package com.google.android.gms.common.api.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.C3135e;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.AbstractC3099p;
import com.google.android.gms.common.api.C2917a;
import com.google.android.gms.common.api.internal.C3032d;
import com.google.android.gms.common.internal.C3228f;
import com.google.android.gms.signin.AbstractC4151e;
import com.google.android.gms.signin.C4146a;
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
public final class C2983bf implements AbstractC2996bs, AbstractC3044di {

    /* renamed from: c */
    final Map<C2917a.C2920c<?>, C2917a.AbstractC2929f> f21035c;

    /* renamed from: e */
    int f21037e;

    /* renamed from: f */
    final C2973aw f21038f;

    /* renamed from: g */
    final AbstractC2997bt f21039g;

    /* renamed from: h */
    private final Lock f21040h;

    /* renamed from: i */
    private final Condition f21041i;

    /* renamed from: j */
    private final Context f21042j;

    /* renamed from: k */
    private final C3135e f21043k;

    /* renamed from: l */
    private final HandlerC2985bh f21044l;

    /* renamed from: m */
    private final C3228f f21045m;

    /* renamed from: n */
    private final Map<C2917a<?>, Boolean> f21046n;

    /* renamed from: o */
    private final C2917a.AbstractC2918a<? extends AbstractC4151e, C4146a> f21047o;

    /* renamed from: p */
    private volatile AbstractC2982be f21048p;

    /* renamed from: d */
    final Map<C2917a.C2920c<?>, ConnectionResult> f21036d = new HashMap();

    /* renamed from: q */
    private ConnectionResult f21049q = null;

    public C2983bf(Context context, C2973aw awVar, Lock lock, Looper looper, C3135e eVar, Map<C2917a.C2920c<?>, C2917a.AbstractC2929f> map, C3228f fVar, Map<C2917a<?>, Boolean> map2, C2917a.AbstractC2918a<? extends AbstractC4151e, C4146a> aVar, ArrayList<C3043dh> arrayList, AbstractC2997bt btVar) {
        this.f21042j = context;
        this.f21040h = lock;
        this.f21043k = eVar;
        this.f21035c = map;
        this.f21045m = fVar;
        this.f21046n = map2;
        this.f21047o = aVar;
        this.f21038f = awVar;
        this.f21039g = btVar;
        ArrayList<C3043dh> arrayList2 = arrayList;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            C3043dh dhVar = arrayList2.get(i);
            i++;
            dhVar.m22154a(this);
        }
        this.f21044l = new HandlerC2985bh(this, looper);
        this.f21041i = lock.newCondition();
        this.f21048p = new C2972av(this);
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2996bs
    /* renamed from: a */
    public final boolean mo22115a(AbstractC3079s sVar) {
        return false;
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2996bs
    /* renamed from: h */
    public final void mo22098h() {
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2996bs
    @GuardedBy("mLock")
    /* renamed from: a */
    public final <A extends C2917a.AbstractC2919b, R extends AbstractC3099p, T extends C3032d.AbstractC3033a<R, A>> T mo22122a(@NonNull T t) {
        t.m22348i();
        return (T) this.f21048p.mo22248a((AbstractC2982be) t);
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2996bs
    @GuardedBy("mLock")
    /* renamed from: b */
    public final <A extends C2917a.AbstractC2919b, T extends C3032d.AbstractC3033a<? extends AbstractC3099p, A>> T mo22112b(@NonNull T t) {
        t.m22348i();
        return (T) this.f21048p.mo22246b(t);
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2996bs
    @GuardedBy("mLock")
    /* renamed from: a */
    public final void mo22126a() {
        this.f21048p.mo22245c();
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2996bs
    @GuardedBy("mLock")
    /* renamed from: b */
    public final ConnectionResult mo22113b() {
        mo22126a();
        while (mo22100g()) {
            try {
                this.f21041i.await();
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                return new ConnectionResult(15, null);
            }
        }
        if (mo22102f()) {
            return ConnectionResult.f20807w;
        }
        ConnectionResult connectionResult = this.f21049q;
        return connectionResult != null ? connectionResult : new ConnectionResult(13, null);
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2996bs
    @GuardedBy("mLock")
    /* renamed from: a */
    public final ConnectionResult mo22125a(long j, TimeUnit timeUnit) {
        mo22126a();
        long nanos = timeUnit.toNanos(j);
        while (mo22100g()) {
            if (nanos <= 0) {
                mo22109c();
                return new ConnectionResult(14, null);
            }
            try {
                nanos = this.f21041i.awaitNanos(nanos);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                return new ConnectionResult(15, null);
            }
            Thread.currentThread().interrupt();
            return new ConnectionResult(15, null);
        }
        if (mo22102f()) {
            return ConnectionResult.f20807w;
        }
        ConnectionResult connectionResult = this.f21049q;
        return connectionResult != null ? connectionResult : new ConnectionResult(13, null);
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2996bs
    @GuardedBy("mLock")
    /* renamed from: c */
    public final void mo22109c() {
        if (this.f21048p.mo22247b()) {
            this.f21036d.clear();
        }
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2996bs
    @Nullable
    @GuardedBy("mLock")
    /* renamed from: a */
    public final ConnectionResult mo22123a(@NonNull C2917a<?> aVar) {
        C2917a.C2920c<?> c = aVar.m22442c();
        if (!this.f21035c.containsKey(c)) {
            return null;
        }
        if (this.f21035c.get(c).m22432b()) {
            return ConnectionResult.f20807w;
        }
        if (this.f21036d.containsKey(c)) {
            return this.f21036d.get(c);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public final void m22239d() {
        this.f21040h.lock();
        try {
            this.f21048p = new C2961ak(this, this.f21045m, this.f21046n, this.f21043k, this.f21047o, this.f21040h, this.f21042j);
            this.f21048p.mo22252a();
            this.f21041i.signalAll();
        } finally {
            this.f21040h.unlock();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public final void m22238e() {
        this.f21040h.lock();
        try {
            this.f21038f.m22260m();
            this.f21048p = new C2958ah(this);
            this.f21048p.mo22252a();
            this.f21041i.signalAll();
        } finally {
            this.f21040h.unlock();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m22244a(ConnectionResult connectionResult) {
        this.f21040h.lock();
        try {
            this.f21049q = connectionResult;
            this.f21048p = new C2972av(this);
            this.f21048p.mo22252a();
            this.f21041i.signalAll();
        } finally {
            this.f21040h.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2996bs
    /* renamed from: f */
    public final boolean mo22102f() {
        return this.f21048p instanceof C2958ah;
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2996bs
    /* renamed from: g */
    public final boolean mo22100g() {
        return this.f21048p instanceof C2961ak;
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2996bs
    @GuardedBy("mLock")
    /* renamed from: i */
    public final void mo22096i() {
        if (mo22102f()) {
            ((C2958ah) this.f21048p).m22325d();
        }
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC3044di
    /* renamed from: a */
    public final void mo22049a(@NonNull ConnectionResult connectionResult, @NonNull C2917a<?> aVar, boolean z) {
        this.f21040h.lock();
        try {
            this.f21048p.mo22249a(connectionResult, aVar, z);
        } finally {
            this.f21040h.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.AbstractC2944i.AbstractC2946b
    /* renamed from: a */
    public final void mo22051a(@Nullable Bundle bundle) {
        this.f21040h.lock();
        try {
            this.f21048p.mo22250a(bundle);
        } finally {
            this.f21040h.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.AbstractC2944i.AbstractC2946b
    /* renamed from: a */
    public final void mo22052a(int i) {
        this.f21040h.lock();
        try {
            this.f21048p.mo22251a(i);
        } finally {
            this.f21040h.unlock();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m22242a(AbstractC2984bg bgVar) {
        this.f21044l.sendMessage(this.f21044l.obtainMessage(1, bgVar));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m22241a(RuntimeException runtimeException) {
        this.f21044l.sendMessage(this.f21044l.obtainMessage(2, runtimeException));
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2996bs
    /* renamed from: a */
    public final void mo22114a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        String concat = String.valueOf(str).concat("  ");
        printWriter.append((CharSequence) str).append("mState=").println(this.f21048p);
        for (C2917a<?> aVar : this.f21046n.keySet()) {
            printWriter.append((CharSequence) str).append((CharSequence) aVar.m22441d()).println(":");
            this.f21035c.get(aVar.m22442c()).m22433a(concat, fileDescriptor, printWriter, strArr);
        }
    }
}
