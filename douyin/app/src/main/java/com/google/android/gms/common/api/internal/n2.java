package com.google.android.gms.common.api.internal;

import android.os.Looper;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.i;
import com.google.android.gms.common.api.k;
import com.google.android.gms.common.api.m;
import com.google.android.gms.common.api.p;
import com.google.android.gms.common.api.q;
import com.google.android.gms.common.api.r;
import com.google.android.gms.common.api.s;
import com.google.android.gms.common.api.t;
import com.google.android.gms.common.internal.a0;
import java.lang.ref.WeakReference;
import javax.annotation.concurrent.GuardedBy;

/* loaded from: classes.dex */
public final class n2<R extends p> extends t<R> implements q<R> {
    private final WeakReference<i> g;
    private final p2 h;

    /* renamed from: a  reason: collision with root package name */
    private s<? super R, ? extends p> f5856a = null;

    /* renamed from: b  reason: collision with root package name */
    private n2<? extends p> f5857b = null;

    /* renamed from: c  reason: collision with root package name */
    private volatile r<? super R> f5858c = null;

    /* renamed from: d  reason: collision with root package name */
    private k<R> f5859d = null;
    private final Object e = new Object();
    private Status f = null;
    private boolean i = false;

    public n2(WeakReference<i> weakReference) {
        a0.a(weakReference, "GoogleApiClient reference must not be null");
        this.g = weakReference;
        i iVar = this.g.get();
        this.h = new p2(this, iVar != null ? iVar.f() : Looper.getMainLooper());
    }

    @GuardedBy("mSyncToken")
    private final void b() {
        if (this.f5856a != null || this.f5858c != null) {
            i iVar = this.g.get();
            if (!(this.i || this.f5856a == null || iVar == null)) {
                iVar.a((n2) this);
                this.i = true;
            }
            Status status = this.f;
            if (status != null) {
                b(status);
                return;
            }
            k<R> kVar = this.f5859d;
            if (kVar != null) {
                kVar.a(this);
            }
        }
    }

    @GuardedBy("mSyncToken")
    private final boolean c() {
        return (this.f5858c == null || this.g.get() == null) ? false : true;
    }

    @Override // com.google.android.gms.common.api.t
    @NonNull
    public final <S extends p> t<S> a(@NonNull s<? super R, ? extends S> sVar) {
        n2<? extends p> n2Var;
        synchronized (this.e) {
            boolean z = true;
            a0.b(this.f5856a == null, "Cannot call then() twice.");
            if (this.f5858c != null) {
                z = false;
            }
            a0.b(z, "Cannot call then() and andFinally() on the same TransformedResult.");
            this.f5856a = sVar;
            n2Var = new n2<>(this.g);
            this.f5857b = n2Var;
            b();
        }
        return n2Var;
    }

    private final void b(Status status) {
        synchronized (this.e) {
            if (this.f5856a != null) {
                Status b2 = this.f5856a.b(status);
                a0.a(b2, "onFailure must not return null");
                this.f5857b.a(b2);
            } else if (c()) {
                this.f5858c.a(status);
            }
        }
    }

    @Override // com.google.android.gms.common.api.t
    public final void a(@NonNull r<? super R> rVar) {
        synchronized (this.e) {
            boolean z = true;
            a0.b(this.f5858c == null, "Cannot call andFinally() twice.");
            if (this.f5856a != null) {
                z = false;
            }
            a0.b(z, "Cannot call then() and andFinally() on the same TransformedResult.");
            this.f5858c = rVar;
            b();
        }
    }

    @Override // com.google.android.gms.common.api.q
    public final void a(R r) {
        synchronized (this.e) {
            if (!r.U().d0()) {
                a(r.U());
                b(r);
            } else if (this.f5856a != null) {
                d2.a().submit(new o2(this, r));
            } else if (c()) {
                this.f5858c.b(r);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(p pVar) {
        if (pVar instanceof m) {
            try {
                ((m) pVar).release();
            } catch (RuntimeException e) {
                String valueOf = String.valueOf(pVar);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 18);
                sb.append("Unable to release ");
                sb.append(valueOf);
                Log.w("TransformedResultImpl", sb.toString(), e);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(k<?> kVar) {
        synchronized (this.e) {
            this.f5859d = kVar;
            b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(Status status) {
        synchronized (this.e) {
            this.f = status;
            b(this.f);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a() {
        this.f5858c = null;
    }
}
