package com.google.android.gms.common.api.internal;

import android.os.Looper;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.AbstractC2581i;
import com.google.android.gms.common.api.AbstractC2727k;
import com.google.android.gms.common.api.AbstractC2733m;
import com.google.android.gms.common.api.AbstractC2736p;
import com.google.android.gms.common.api.AbstractC2737q;
import com.google.android.gms.common.api.AbstractC2738r;
import com.google.android.gms.common.api.AbstractC2739s;
import com.google.android.gms.common.api.AbstractC2740t;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.C2793aa;
import java.lang.ref.WeakReference;
import javax.annotation.concurrent.GuardedBy;

/* renamed from: com.google.android.gms.common.api.internal.cn */
/* loaded from: classes.dex */
public final class C2656cn<R extends AbstractC2736p> extends AbstractC2740t<R> implements AbstractC2737q<R> {

    /* renamed from: g */
    private final WeakReference<AbstractC2581i> f19073g;

    /* renamed from: h */
    private final HandlerC2658cp f19074h;

    /* renamed from: a */
    private AbstractC2739s<? super R, ? extends AbstractC2736p> f19067a = null;

    /* renamed from: b */
    private C2656cn<? extends AbstractC2736p> f19068b = null;

    /* renamed from: c */
    private volatile AbstractC2738r<? super R> f19069c = null;

    /* renamed from: d */
    private AbstractC2727k<R> f19070d = null;

    /* renamed from: e */
    private final Object f19071e = new Object();

    /* renamed from: f */
    private Status f19072f = null;

    /* renamed from: i */
    private boolean f19075i = false;

    public C2656cn(WeakReference<AbstractC2581i> weakReference) {
        C2793aa.m19049a(weakReference, "GoogleApiClient reference must not be null");
        this.f19073g = weakReference;
        AbstractC2581i iVar = this.f19073g.get();
        this.f19074h = new HandlerC2658cp(this, iVar != null ? iVar.mo19644c() : Looper.getMainLooper());
    }

    @Override // com.google.android.gms.common.api.AbstractC2740t
    @NonNull
    /* renamed from: a */
    public final <S extends AbstractC2736p> AbstractC2740t<S> mo19315a(@NonNull AbstractC2739s<? super R, ? extends S> sVar) {
        C2656cn<? extends AbstractC2736p> cnVar;
        synchronized (this.f19071e) {
            boolean z = true;
            C2793aa.m19045a(this.f19067a == null, "Cannot call then() twice.");
            if (this.f19069c != null) {
                z = false;
            }
            C2793aa.m19045a(z, "Cannot call then() and andFinally() on the same TransformedResult.");
            this.f19067a = sVar;
            cnVar = new C2656cn<>(this.f19073g);
            this.f19068b = cnVar;
            m19619b();
        }
        return cnVar;
    }

    @Override // com.google.android.gms.common.api.AbstractC2740t
    /* renamed from: a */
    public final void mo19316a(@NonNull AbstractC2738r<? super R> rVar) {
        synchronized (this.f19071e) {
            boolean z = true;
            C2793aa.m19045a(this.f19069c == null, "Cannot call andFinally() twice.");
            if (this.f19067a != null) {
                z = false;
            }
            C2793aa.m19045a(z, "Cannot call then() and andFinally() on the same TransformedResult.");
            this.f19069c = rVar;
            m19619b();
        }
    }

    @Override // com.google.android.gms.common.api.AbstractC2737q
    /* renamed from: b */
    public final void mo19320b(R r) {
        synchronized (this.f19071e) {
            if (!r.mo15624a().m19865d()) {
                m19625a(r.mo15624a());
                m19620a(r);
            } else if (this.f19067a != null) {
                C2646cd.m19634a().submit(new RunnableC2657co(this, r));
            } else if (m19616c()) {
                this.f19069c.mo19321a((AbstractC2738r<? super R>) r);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public final void m19621a(AbstractC2727k<?> kVar) {
        synchronized (this.f19071e) {
            this.f19070d = kVar;
            m19619b();
        }
    }

    @GuardedBy("mSyncToken")
    /* renamed from: b */
    private final void m19619b() {
        if (this.f19067a != null || this.f19069c != null) {
            AbstractC2581i iVar = this.f19073g.get();
            if (!(this.f19075i || this.f19067a == null || iVar == null)) {
                iVar.mo19649a((C2656cn) this);
                this.f19075i = true;
            }
            Status status = this.f19072f;
            if (status != null) {
                m19618b(status);
                return;
            }
            AbstractC2727k<R> kVar = this.f19070d;
            if (kVar != null) {
                kVar.mo19338a(this);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m19625a(Status status) {
        synchronized (this.f19071e) {
            this.f19072f = status;
            m19618b(this.f19072f);
        }
    }

    /* renamed from: b */
    private final void m19618b(Status status) {
        synchronized (this.f19071e) {
            if (this.f19067a != null) {
                Status a = this.f19067a.m19319a(status);
                C2793aa.m19049a(a, "onFailure must not return null");
                this.f19068b.m19625a(a);
            } else if (m19616c()) {
                this.f19069c.mo19322a(status);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m19626a() {
        this.f19069c = null;
    }

    @GuardedBy("mSyncToken")
    /* renamed from: c */
    private final boolean m19616c() {
        return (this.f19069c == null || this.f19073g.get() == null) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static void m19620a(AbstractC2736p pVar) {
        if (pVar instanceof AbstractC2733m) {
            try {
                ((AbstractC2733m) pVar).mo19244f();
            } catch (RuntimeException e) {
                String valueOf = String.valueOf(pVar);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 18);
                sb.append("Unable to release ");
                sb.append(valueOf);
                Log.w("TransformedResultImpl", sb.toString(), e);
            }
        }
    }
}
