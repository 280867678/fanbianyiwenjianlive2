package com.google.android.gms.common.api.internal;

import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.a.b;
import com.google.android.gms.common.internal.a0;
import com.google.android.gms.common.util.d;
import com.google.android.gms.tasks.l;

@KeepForSdk
/* loaded from: classes.dex */
public abstract class w<A extends a.b, ResultT> {

    /* renamed from: a  reason: collision with root package name */
    private final Feature[] f5895a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f5896b;

    @KeepForSdk
    /* loaded from: classes.dex */
    public static class a<A extends a.b, ResultT> {

        /* renamed from: a  reason: collision with root package name */
        private r<A, l<ResultT>> f5897a;

        /* renamed from: b  reason: collision with root package name */
        private boolean f5898b;

        /* renamed from: c  reason: collision with root package name */
        private Feature[] f5899c;

        private a() {
            this.f5898b = true;
        }

        @KeepForSdk
        @Deprecated
        public a<A, ResultT> a(final d<A, l<ResultT>> dVar) {
            this.f5897a = new r(dVar) { // from class: com.google.android.gms.common.api.internal.k2

                /* renamed from: a  reason: collision with root package name */
                private final d f5840a;

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f5840a = dVar;
                }

                @Override // com.google.android.gms.common.api.internal.r
                public final void a(Object obj, Object obj2) {
                    this.f5840a.a((a.b) obj, (l) obj2);
                }
            };
            return this;
        }

        @KeepForSdk
        public a<A, ResultT> a(r<A, l<ResultT>> rVar) {
            this.f5897a = rVar;
            return this;
        }

        @KeepForSdk
        public a<A, ResultT> a(Feature... featureArr) {
            this.f5899c = featureArr;
            return this;
        }

        @KeepForSdk
        public a<A, ResultT> a(boolean z) {
            this.f5898b = z;
            return this;
        }

        @KeepForSdk
        public w<A, ResultT> a() {
            a0.a(this.f5897a != null, "execute parameter required");
            return new l2(this, this.f5899c, this.f5898b);
        }
    }

    @KeepForSdk
    @Deprecated
    public w() {
        this.f5895a = null;
        this.f5896b = false;
    }

    @KeepForSdk
    public static <A extends a.b, ResultT> a<A, ResultT> c() {
        return new a<>();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @KeepForSdk
    public abstract void a(A a2, l<ResultT> lVar) throws RemoteException;

    @KeepForSdk
    public boolean a() {
        return this.f5896b;
    }

    @Nullable
    public final Feature[] b() {
        return this.f5895a;
    }

    @KeepForSdk
    private w(Feature[] featureArr, boolean z) {
        this.f5895a = featureArr;
        this.f5896b = z;
    }
}
