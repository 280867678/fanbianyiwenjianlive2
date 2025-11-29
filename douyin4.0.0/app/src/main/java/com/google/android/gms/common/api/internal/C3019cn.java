package com.google.android.gms.common.api.internal;

import android.os.Looper;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.AbstractC2944i;
import com.google.android.gms.common.api.AbstractC3090k;
import com.google.android.gms.common.api.AbstractC3096m;
import com.google.android.gms.common.api.AbstractC3099p;
import com.google.android.gms.common.api.AbstractC3100q;
import com.google.android.gms.common.api.AbstractC3101r;
import com.google.android.gms.common.api.AbstractC3102s;
import com.google.android.gms.common.api.AbstractC3103t;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.C3156aa;
import java.lang.ref.WeakReference;
import javax.annotation.concurrent.GuardedBy;

/* renamed from: com.google.android.gms.common.api.internal.cn */
/* loaded from: classes.dex */
public final class C3019cn<R extends AbstractC3099p> extends AbstractC3103t<R> implements AbstractC3100q<R> {

    /* renamed from: g */
    private final WeakReference<AbstractC2944i> f21099g;

    /* renamed from: h */
    private final HandlerC3021cp f21100h;

    /* renamed from: a */
    private AbstractC3102s<? super R, ? extends AbstractC3099p> f21093a = null;

    /* renamed from: b */
    private C3019cn<? extends AbstractC3099p> f21094b = null;

    /* renamed from: c */
    private volatile AbstractC3101r<? super R> f21095c = null;

    /* renamed from: d */
    private AbstractC3090k<R> f21096d = null;

    /* renamed from: e */
    private final Object f21097e = new Object();

    /* renamed from: f */
    private Status f21098f = null;

    /* renamed from: i */
    private boolean f21101i = false;

    public C3019cn(WeakReference<AbstractC2944i> weakReference) {
        C3156aa.m21634a(weakReference, "GoogleApiClient reference must not be null");
        this.f21099g = weakReference;
        AbstractC2944i iVar = this.f21099g.get();
        this.f21100h = new HandlerC3021cp(this, iVar != null ? iVar.mo22229c() : Looper.getMainLooper());
    }

    @Override // com.google.android.gms.common.api.AbstractC3103t
    @NonNull
    /* renamed from: a */
    public final <S extends AbstractC3099p> AbstractC3103t<S> mo21900a(@NonNull AbstractC3102s<? super R, ? extends S> sVar) {
        C3019cn<? extends AbstractC3099p> cnVar;
        synchronized (this.f21097e) {
            boolean z = true;
            C3156aa.m21630a(this.f21093a == null, "Cannot call then() twice.");
            if (this.f21095c != null) {
                z = false;
            }
            C3156aa.m21630a(z, "Cannot call then() and andFinally() on the same TransformedResult.");
            this.f21093a = sVar;
            cnVar = new C3019cn<>(this.f21099g);
            this.f21094b = cnVar;
            m22204b();
        }
        return cnVar;
    }

    @Override // com.google.android.gms.common.api.AbstractC3103t
    /* renamed from: a */
    public final void mo21901a(@NonNull AbstractC3101r<? super R> rVar) {
        synchronized (this.f21097e) {
            boolean z = true;
            C3156aa.m21630a(this.f21095c == null, "Cannot call andFinally() twice.");
            if (this.f21093a != null) {
                z = false;
            }
            C3156aa.m21630a(z, "Cannot call then() and andFinally() on the same TransformedResult.");
            this.f21095c = rVar;
            m22204b();
        }
    }

    @Override // com.google.android.gms.common.api.AbstractC3100q
    /* renamed from: b */
    public final void mo21905b(R r) {
        synchronized (this.f21097e) {
            if (!r.mo18209a().m22450d()) {
                m22210a(r.mo18209a());
                m22205a(r);
            } else if (this.f21093a != null) {
                C3009cd.m22219a().submit(new RunnableC3020co(this, r));
            } else if (m22201c()) {
                this.f21095c.mo21906a((AbstractC3101r<? super R>) r);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public final void m22206a(AbstractC3090k<?> kVar) {
        synchronized (this.f21097e) {
            this.f21096d = kVar;
            m22204b();
        }
    }

    @GuardedBy("mSyncToken")
    /* renamed from: b */
    private final void m22204b() {
        if (this.f21093a != null || this.f21095c != null) {
            AbstractC2944i iVar = this.f21099g.get();
            if (!(this.f21101i || this.f21093a == null || iVar == null)) {
                iVar.mo22234a((C3019cn) this);
                this.f21101i = true;
            }
            Status status = this.f21098f;
            if (status != null) {
                m22203b(status);
                return;
            }
            AbstractC3090k<R> kVar = this.f21096d;
            if (kVar != null) {
                kVar.mo21923a(this);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m22210a(Status status) {
        synchronized (this.f21097e) {
            this.f21098f = status;
            m22203b(this.f21098f);
        }
    }

    /* renamed from: b */
    private final void m22203b(Status status) {
        synchronized (this.f21097e) {
            if (this.f21093a != null) {
                Status a = this.f21093a.m21904a(status);
                C3156aa.m21634a(a, "onFailure must not return null");
                this.f21094b.m22210a(a);
            } else if (m22201c()) {
                this.f21095c.mo21907a(status);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m22211a() {
        this.f21095c = null;
    }

    @GuardedBy("mSyncToken")
    /* renamed from: c */
    private final boolean m22201c() {
        return (this.f21095c == null || this.f21099g.get() == null) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static void m22205a(AbstractC3099p pVar) {
        if (pVar instanceof AbstractC3096m) {
            try {
                ((AbstractC3096m) pVar).mo21829f();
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
