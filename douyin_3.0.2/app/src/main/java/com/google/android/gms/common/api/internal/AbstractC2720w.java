package com.google.android.gms.common.api.internal;

import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.C2554a;
import com.google.android.gms.common.api.C2554a.AbstractC2556b;
import com.google.android.gms.common.internal.C2793aa;
import com.google.android.gms.common.util.AbstractC2954d;
import com.google.android.gms.tasks.C3827l;

@KeepForSdk
/* renamed from: com.google.android.gms.common.api.internal.w */
/* loaded from: classes.dex */
public abstract class AbstractC2720w<A extends C2554a.AbstractC2556b, ResultT> {

    /* renamed from: a */
    private final Feature[] f19242a;

    /* renamed from: b */
    private final boolean f19243b;

    @KeepForSdk
    @Deprecated
    public AbstractC2720w() {
        this.f19242a = null;
        this.f19243b = false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @KeepForSdk
    /* renamed from: a */
    public abstract void mo19372a(A a, C3827l<ResultT> lVar) throws RemoteException;

    @KeepForSdk
    /* renamed from: com.google.android.gms.common.api.internal.w$a */
    /* loaded from: classes.dex */
    public static class C2721a<A extends C2554a.AbstractC2556b, ResultT> {

        /* renamed from: a */
        private AbstractC2715r<A, C3827l<ResultT>> f19244a;

        /* renamed from: b */
        private boolean f19245b;

        /* renamed from: c */
        private Feature[] f19246c;

        private C2721a() {
            this.f19245b = true;
        }

        @KeepForSdk
        @Deprecated
        /* renamed from: a */
        public C2721a<A, ResultT> m19366a(final AbstractC2954d<A, C3827l<ResultT>> dVar) {
            this.f19244a = new AbstractC2715r(dVar) { // from class: com.google.android.gms.common.api.internal.ck

                /* renamed from: a */
                private final AbstractC2954d f19065a;

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f19065a = dVar;
                }

                @Override // com.google.android.gms.common.api.internal.AbstractC2715r
                /* renamed from: a */
                public final void mo19376a(Object obj, Object obj2) {
                    this.f19065a.m18468a((C2554a.AbstractC2556b) obj, (C3827l) obj2);
                }
            };
            return this;
        }

        @KeepForSdk
        /* renamed from: a */
        public C2721a<A, ResultT> m19368a(AbstractC2715r<A, C3827l<ResultT>> rVar) {
            this.f19244a = rVar;
            return this;
        }

        @KeepForSdk
        /* renamed from: a */
        public C2721a<A, ResultT> m19364a(Feature... featureArr) {
            this.f19246c = featureArr;
            return this;
        }

        @KeepForSdk
        /* renamed from: a */
        public C2721a<A, ResultT> m19365a(boolean z) {
            this.f19245b = z;
            return this;
        }

        @KeepForSdk
        /* renamed from: a */
        public AbstractC2720w<A, ResultT> m19369a() {
            C2793aa.m19041b(this.f19244a != null, "execute parameter required");
            return new C2654cl(this, this.f19246c, this.f19245b);
        }
    }

    @KeepForSdk
    private AbstractC2720w(Feature[] featureArr, boolean z) {
        this.f19242a = featureArr;
        this.f19243b = z;
    }

    @Nullable
    /* renamed from: a */
    public final Feature[] m19373a() {
        return this.f19242a;
    }

    @KeepForSdk
    /* renamed from: b */
    public boolean m19371b() {
        return this.f19243b;
    }

    @KeepForSdk
    /* renamed from: c */
    public static <A extends C2554a.AbstractC2556b, ResultT> C2721a<A, ResultT> m19370c() {
        return new C2721a<>();
    }
}
