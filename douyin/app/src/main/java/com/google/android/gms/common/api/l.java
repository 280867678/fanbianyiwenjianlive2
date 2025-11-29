package com.google.android.gms.common.api;

import android.os.Looper;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.common.api.internal.n;
import com.google.android.gms.common.api.internal.v;
import com.google.android.gms.common.internal.a0;

@KeepForSdk
/* loaded from: classes.dex */
public final class l {

    /* loaded from: classes.dex */
    private static final class a<R extends p> extends BasePendingResult<R> {
        private final R q;

        public a(R r) {
            super(Looper.getMainLooper());
            this.q = r;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.common.api.internal.BasePendingResult
        public final R b(Status status) {
            if (status.Y() == this.q.U().Y()) {
                return this.q;
            }
            throw new UnsupportedOperationException("Creating failed results is not supported");
        }
    }

    /* loaded from: classes.dex */
    private static final class b<R extends p> extends BasePendingResult<R> {
        private final R q;

        public b(i iVar, R r) {
            super(iVar);
            this.q = r;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.common.api.internal.BasePendingResult
        public final R b(Status status) {
            return this.q;
        }
    }

    /* loaded from: classes.dex */
    private static final class c<R extends p> extends BasePendingResult<R> {
        public c(i iVar) {
            super(iVar);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.common.api.internal.BasePendingResult
        public final R b(Status status) {
            throw new UnsupportedOperationException("Creating failed results is not supported");
        }
    }

    @KeepForSdk
    private l() {
    }

    @KeepForSdk
    public static k<Status> a(Status status) {
        a0.a(status, "Result must not be null");
        v vVar = new v(Looper.getMainLooper());
        vVar.a((v) status);
        return vVar;
    }

    @KeepForSdk
    public static <R extends p> j<R> b(R r) {
        a0.a(r, "Result must not be null");
        c cVar = new c(null);
        cVar.a((c) r);
        return new n(cVar);
    }

    @KeepForSdk
    public static k<Status> a(Status status, i iVar) {
        a0.a(status, "Result must not be null");
        v vVar = new v(iVar);
        vVar.a((v) status);
        return vVar;
    }

    @KeepForSdk
    public static <R extends p> j<R> b(R r, i iVar) {
        a0.a(r, "Result must not be null");
        c cVar = new c(iVar);
        cVar.a((c) r);
        return new n(cVar);
    }

    @KeepForSdk
    public static <R extends p> k<R> a(R r, i iVar) {
        a0.a(r, "Result must not be null");
        a0.a(!r.U().d0(), "Status code must not be SUCCESS");
        b bVar = new b(iVar, r);
        bVar.a((b) r);
        return bVar;
    }

    public static k<Status> a() {
        v vVar = new v(Looper.getMainLooper());
        vVar.b();
        return vVar;
    }

    public static <R extends p> k<R> a(R r) {
        a0.a(r, "Result must not be null");
        a0.a(r.U().Y() == 16, "Status code must be CommonStatusCodes.CANCELED");
        a aVar = new a(r);
        aVar.b();
        return aVar;
    }
}
