package com.google.android.gms.common.api.internal;

import android.os.RemoteException;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.C2554a;
import com.google.android.gms.common.api.C2554a.AbstractC2556b;
import com.google.android.gms.common.api.internal.C2713q;
import com.google.android.gms.common.internal.C2793aa;
import com.google.android.gms.common.util.AbstractC2954d;
import com.google.android.gms.tasks.C3827l;

@KeepForSdk
/* renamed from: com.google.android.gms.common.api.internal.q */
/* loaded from: classes.dex */
public class C2713q<A extends C2554a.AbstractC2556b, L> {

    /* renamed from: a */
    public final AbstractC2712p<A, L> f19234a;

    /* renamed from: b */
    public final AbstractC2723y<A, L> f19235b;

    private C2713q(AbstractC2712p<A, L> pVar, AbstractC2723y<A, L> yVar) {
        this.f19234a = pVar;
        this.f19235b = yVar;
    }

    @KeepForSdk
    /* renamed from: com.google.android.gms.common.api.internal.q$a */
    /* loaded from: classes.dex */
    public static class C2714a<A extends C2554a.AbstractC2556b, L> {

        /* renamed from: a */
        private AbstractC2715r<A, C3827l<Void>> f19236a;

        /* renamed from: b */
        private AbstractC2715r<A, C3827l<Boolean>> f19237b;

        /* renamed from: c */
        private C2705l<L> f19238c;

        /* renamed from: d */
        private Feature[] f19239d;

        /* renamed from: e */
        private boolean f19240e;

        private C2714a() {
            this.f19240e = true;
        }

        @KeepForSdk
        @Deprecated
        /* renamed from: a */
        public C2714a<A, L> m19382a(final AbstractC2954d<A, C3827l<Void>> dVar) {
            this.f19236a = new AbstractC2715r(dVar) { // from class: com.google.android.gms.common.api.internal.by

                /* renamed from: a */
                private final AbstractC2954d f19043a;

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f19043a = dVar;
                }

                @Override // com.google.android.gms.common.api.internal.AbstractC2715r
                /* renamed from: a */
                public final void mo19376a(Object obj, Object obj2) {
                    this.f19043a.m18468a((C2554a.AbstractC2556b) obj, (C3827l) obj2);
                }
            };
            return this;
        }

        @KeepForSdk
        @Deprecated
        /* renamed from: b */
        public C2714a<A, L> m19377b(AbstractC2954d<A, C3827l<Boolean>> dVar) {
            this.f19236a = new AbstractC2715r(this) { // from class: com.google.android.gms.common.api.internal.bz

                /* renamed from: a */
                private final C2713q.C2714a f19044a;

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f19044a = this;
                }

                @Override // com.google.android.gms.common.api.internal.AbstractC2715r
                /* renamed from: a */
                public final void mo19376a(Object obj, Object obj2) {
                    this.f19044a.m19386a((C2554a.AbstractC2556b) obj, (C3827l) obj2);
                }
            };
            return this;
        }

        @KeepForSdk
        /* renamed from: a */
        public C2714a<A, L> m19383a(AbstractC2715r<A, C3827l<Void>> rVar) {
            this.f19236a = rVar;
            return this;
        }

        @KeepForSdk
        /* renamed from: b */
        public C2714a<A, L> m19378b(AbstractC2715r<A, C3827l<Boolean>> rVar) {
            this.f19237b = rVar;
            return this;
        }

        @KeepForSdk
        /* renamed from: a */
        public C2714a<A, L> m19385a(C2705l<L> lVar) {
            this.f19238c = lVar;
            return this;
        }

        @KeepForSdk
        /* renamed from: a */
        public C2714a<A, L> m19380a(Feature[] featureArr) {
            this.f19239d = featureArr;
            return this;
        }

        @KeepForSdk
        /* renamed from: a */
        public C2714a<A, L> m19381a(boolean z) {
            this.f19240e = z;
            return this;
        }

        @KeepForSdk
        /* renamed from: a */
        public C2713q<A, L> m19387a() {
            boolean z = true;
            C2793aa.m19041b(this.f19236a != null, "Must set register function");
            C2793aa.m19041b(this.f19237b != null, "Must set unregister function");
            if (this.f19238c == null) {
                z = false;
            }
            C2793aa.m19041b(z, "Must set holder");
            return new C2713q<>(new C2644cb(this, this.f19238c, this.f19239d, this.f19240e), new C2645cc(this, this.f19238c.m19400c()));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public final /* synthetic */ void m19386a(C2554a.AbstractC2556b bVar, C3827l lVar) throws RemoteException {
            this.f19236a.mo19376a(bVar, lVar);
        }
    }

    @KeepForSdk
    /* renamed from: a */
    public static <A extends C2554a.AbstractC2556b, L> C2714a<A, L> m19388a() {
        return new C2714a<>();
    }
}
