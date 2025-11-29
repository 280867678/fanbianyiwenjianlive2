package com.google.android.gms.common.api.internal;

import android.os.RemoteException;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.C2917a;
import com.google.android.gms.common.api.C2917a.AbstractC2919b;
import com.google.android.gms.common.api.internal.C3076q;
import com.google.android.gms.common.internal.C3156aa;
import com.google.android.gms.common.util.AbstractC3317d;
import com.google.android.gms.tasks.C4190l;

@KeepForSdk
/* renamed from: com.google.android.gms.common.api.internal.q */
/* loaded from: classes.dex */
public class C3076q<A extends C2917a.AbstractC2919b, L> {

    /* renamed from: a */
    public final AbstractC3075p<A, L> f21260a;

    /* renamed from: b */
    public final AbstractC3086y<A, L> f21261b;

    private C3076q(AbstractC3075p<A, L> pVar, AbstractC3086y<A, L> yVar) {
        this.f21260a = pVar;
        this.f21261b = yVar;
    }

    @KeepForSdk
    /* renamed from: com.google.android.gms.common.api.internal.q$a */
    /* loaded from: classes.dex */
    public static class C3077a<A extends C2917a.AbstractC2919b, L> {

        /* renamed from: a */
        private AbstractC3078r<A, C4190l<Void>> f21262a;

        /* renamed from: b */
        private AbstractC3078r<A, C4190l<Boolean>> f21263b;

        /* renamed from: c */
        private C3068l<L> f21264c;

        /* renamed from: d */
        private Feature[] f21265d;

        /* renamed from: e */
        private boolean f21266e;

        private C3077a() {
            this.f21266e = true;
        }

        @KeepForSdk
        @Deprecated
        /* renamed from: a */
        public C3077a<A, L> m21967a(final AbstractC3317d<A, C4190l<Void>> dVar) {
            this.f21262a = new AbstractC3078r(dVar) { // from class: com.google.android.gms.common.api.internal.by

                /* renamed from: a */
                private final AbstractC3317d f21069a;

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f21069a = dVar;
                }

                @Override // com.google.android.gms.common.api.internal.AbstractC3078r
                /* renamed from: a */
                public final void mo21961a(Object obj, Object obj2) {
                    this.f21069a.m21053a((C2917a.AbstractC2919b) obj, (C4190l) obj2);
                }
            };
            return this;
        }

        @KeepForSdk
        @Deprecated
        /* renamed from: b */
        public C3077a<A, L> m21962b(AbstractC3317d<A, C4190l<Boolean>> dVar) {
            this.f21262a = new AbstractC3078r(this) { // from class: com.google.android.gms.common.api.internal.bz

                /* renamed from: a */
                private final C3076q.C3077a f21070a;

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f21070a = this;
                }

                @Override // com.google.android.gms.common.api.internal.AbstractC3078r
                /* renamed from: a */
                public final void mo21961a(Object obj, Object obj2) {
                    this.f21070a.m21971a((C2917a.AbstractC2919b) obj, (C4190l) obj2);
                }
            };
            return this;
        }

        @KeepForSdk
        /* renamed from: a */
        public C3077a<A, L> m21968a(AbstractC3078r<A, C4190l<Void>> rVar) {
            this.f21262a = rVar;
            return this;
        }

        @KeepForSdk
        /* renamed from: b */
        public C3077a<A, L> m21963b(AbstractC3078r<A, C4190l<Boolean>> rVar) {
            this.f21263b = rVar;
            return this;
        }

        @KeepForSdk
        /* renamed from: a */
        public C3077a<A, L> m21970a(C3068l<L> lVar) {
            this.f21264c = lVar;
            return this;
        }

        @KeepForSdk
        /* renamed from: a */
        public C3077a<A, L> m21965a(Feature[] featureArr) {
            this.f21265d = featureArr;
            return this;
        }

        @KeepForSdk
        /* renamed from: a */
        public C3077a<A, L> m21966a(boolean z) {
            this.f21266e = z;
            return this;
        }

        @KeepForSdk
        /* renamed from: a */
        public C3076q<A, L> m21972a() {
            boolean z = true;
            C3156aa.m21626b(this.f21262a != null, "Must set register function");
            C3156aa.m21626b(this.f21263b != null, "Must set unregister function");
            if (this.f21264c == null) {
                z = false;
            }
            C3156aa.m21626b(z, "Must set holder");
            return new C3076q<>(new C3007cb(this, this.f21264c, this.f21265d, this.f21266e), new C3008cc(this, this.f21264c.m21985c()));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public final /* synthetic */ void m21971a(C2917a.AbstractC2919b bVar, C4190l lVar) throws RemoteException {
            this.f21262a.mo21961a(bVar, lVar);
        }
    }

    @KeepForSdk
    /* renamed from: a */
    public static <A extends C2917a.AbstractC2919b, L> C3077a<A, L> m21973a() {
        return new C3077a<>();
    }
}
