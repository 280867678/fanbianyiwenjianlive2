package com.google.android.gms.common.api.internal;

import android.os.RemoteException;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.a.b;
import com.google.android.gms.common.api.internal.q;
import com.google.android.gms.common.internal.a0;
import com.google.android.gms.common.util.d;
import com.google.android.gms.tasks.l;

@KeepForSdk
/* loaded from: classes.dex */
public class q<A extends a.b, L> {

    /* renamed from: a  reason: collision with root package name */
    public final p<A, L> f5869a;

    /* renamed from: b  reason: collision with root package name */
    public final y<A, L> f5870b;

    @KeepForSdk
    /* loaded from: classes.dex */
    public static class a<A extends a.b, L> {

        /* renamed from: a  reason: collision with root package name */
        private r<A, l<Void>> f5871a;

        /* renamed from: b  reason: collision with root package name */
        private r<A, l<Boolean>> f5872b;

        /* renamed from: c  reason: collision with root package name */
        private l<L> f5873c;

        /* renamed from: d  reason: collision with root package name */
        private Feature[] f5874d;
        private boolean e;

        private a() {
            this.e = true;
        }

        @KeepForSdk
        @Deprecated
        public a<A, L> a(final d<A, l<Void>> dVar) {
            this.f5871a = new r(dVar) { // from class: com.google.android.gms.common.api.internal.y1

                /* renamed from: a  reason: collision with root package name */
                private final d f5911a;

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f5911a = dVar;
                }

                @Override // com.google.android.gms.common.api.internal.r
                public final void a(Object obj, Object obj2) {
                    this.f5911a.a((a.b) obj, (l) obj2);
                }
            };
            return this;
        }

        @KeepForSdk
        @Deprecated
        public a<A, L> b(d<A, l<Boolean>> dVar) {
            this.f5871a = new r(this) { // from class: com.google.android.gms.common.api.internal.z1

                /* renamed from: a  reason: collision with root package name */
                private final q.a f5915a;

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f5915a = this;
                }

                @Override // com.google.android.gms.common.api.internal.r
                public final void a(Object obj, Object obj2) {
                    this.f5915a.a((a.b) obj, (l) obj2);
                }
            };
            return this;
        }

        @KeepForSdk
        public a<A, L> a(r<A, l<Void>> rVar) {
            this.f5871a = rVar;
            return this;
        }

        @KeepForSdk
        public a<A, L> b(r<A, l<Boolean>> rVar) {
            this.f5872b = rVar;
            return this;
        }

        @KeepForSdk
        public a<A, L> a(l<L> lVar) {
            this.f5873c = lVar;
            return this;
        }

        @KeepForSdk
        public a<A, L> a(Feature[] featureArr) {
            this.f5874d = featureArr;
            return this;
        }

        @KeepForSdk
        public a<A, L> a(boolean z) {
            this.e = z;
            return this;
        }

        @KeepForSdk
        public q<A, L> a() {
            boolean z = true;
            a0.a(this.f5871a != null, "Must set register function");
            a0.a(this.f5872b != null, "Must set unregister function");
            if (this.f5873c == null) {
                z = false;
            }
            a0.a(z, "Must set holder");
            return new q<>(new b2(this, this.f5873c, this.f5874d, this.e), new c2(this, this.f5873c.b()));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void a(a.b bVar, l lVar) throws RemoteException {
            this.f5871a.a(bVar, lVar);
        }
    }

    private q(p<A, L> pVar, y<A, L> yVar) {
        this.f5869a = pVar;
        this.f5870b = yVar;
    }

    @KeepForSdk
    public static <A extends a.b, L> a<A, L> a() {
        return new a<>();
    }
}
