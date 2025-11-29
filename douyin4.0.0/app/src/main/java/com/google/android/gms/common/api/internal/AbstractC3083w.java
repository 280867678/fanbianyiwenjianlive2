package com.google.android.gms.common.api.internal;

import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.C2917a;
import com.google.android.gms.common.api.C2917a.AbstractC2919b;
import com.google.android.gms.common.internal.C3156aa;
import com.google.android.gms.common.util.AbstractC3317d;
import com.google.android.gms.tasks.C4190l;

@KeepForSdk
/* renamed from: com.google.android.gms.common.api.internal.w */
/* loaded from: classes.dex */
public abstract class AbstractC3083w<A extends C2917a.AbstractC2919b, ResultT> {

    /* renamed from: a */
    private final Feature[] f21268a;

    /* renamed from: b */
    private final boolean f21269b;

    @KeepForSdk
    @Deprecated
    public AbstractC3083w() {
        this.f21268a = null;
        this.f21269b = false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @KeepForSdk
    /* renamed from: a */
    public abstract void mo21957a(A a, C4190l<ResultT> lVar) throws RemoteException;

    @KeepForSdk
    /* renamed from: com.google.android.gms.common.api.internal.w$a */
    /* loaded from: classes.dex */
    public static class C3084a<A extends C2917a.AbstractC2919b, ResultT> {

        /* renamed from: a */
        private AbstractC3078r<A, C4190l<ResultT>> f21270a;

        /* renamed from: b */
        private boolean f21271b;

        /* renamed from: c */
        private Feature[] f21272c;

        private C3084a() {
            this.f21271b = true;
        }

        @KeepForSdk
        @Deprecated
        /* renamed from: a */
        public C3084a<A, ResultT> m21951a(final AbstractC3317d<A, C4190l<ResultT>> dVar) {
            this.f21270a = new AbstractC3078r(dVar) { // from class: com.google.android.gms.common.api.internal.ck

                /* renamed from: a */
                private final AbstractC3317d f21091a;

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f21091a = dVar;
                }

                @Override // com.google.android.gms.common.api.internal.AbstractC3078r
                /* renamed from: a */
                public final void mo21961a(Object obj, Object obj2) {
                    this.f21091a.m21053a((C2917a.AbstractC2919b) obj, (C4190l) obj2);
                }
            };
            return this;
        }

        @KeepForSdk
        /* renamed from: a */
        public C3084a<A, ResultT> m21953a(AbstractC3078r<A, C4190l<ResultT>> rVar) {
            this.f21270a = rVar;
            return this;
        }

        @KeepForSdk
        /* renamed from: a */
        public C3084a<A, ResultT> m21949a(Feature... featureArr) {
            this.f21272c = featureArr;
            return this;
        }

        @KeepForSdk
        /* renamed from: a */
        public C3084a<A, ResultT> m21950a(boolean z) {
            this.f21271b = z;
            return this;
        }

        @KeepForSdk
        /* renamed from: a */
        public AbstractC3083w<A, ResultT> m21954a() {
            C3156aa.m21626b(this.f21270a != null, "execute parameter required");
            return new C3017cl(this, this.f21272c, this.f21271b);
        }
    }

    @KeepForSdk
    private AbstractC3083w(Feature[] featureArr, boolean z) {
        this.f21268a = featureArr;
        this.f21269b = z;
    }

    @Nullable
    /* renamed from: a */
    public final Feature[] m21958a() {
        return this.f21268a;
    }

    @KeepForSdk
    /* renamed from: b */
    public boolean m21956b() {
        return this.f21269b;
    }

    @KeepForSdk
    /* renamed from: c */
    public static <A extends C2917a.AbstractC2919b, ResultT> C3084a<A, ResultT> m21955c() {
        return new C3084a<>();
    }
}
