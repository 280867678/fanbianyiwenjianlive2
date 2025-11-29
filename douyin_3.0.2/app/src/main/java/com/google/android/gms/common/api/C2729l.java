package com.google.android.gms.common.api;

import android.os.Looper;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.common.api.internal.C2710n;
import com.google.android.gms.common.api.internal.C2719v;
import com.google.android.gms.common.internal.C2793aa;

@KeepForSdk
/* renamed from: com.google.android.gms.common.api.l */
/* loaded from: classes.dex */
public final class C2729l {
    @KeepForSdk
    /* renamed from: a */
    public static AbstractC2727k<Status> m19331a(Status status) {
        C2793aa.m19049a(status, "Result must not be null");
        C2719v vVar = new C2719v(Looper.getMainLooper());
        vVar.m19768b((C2719v) status);
        return vVar;
    }

    /* renamed from: com.google.android.gms.common.api.l$c */
    /* loaded from: classes.dex */
    private static final class C2732c<R extends AbstractC2736p> extends BasePendingResult<R> {
        public C2732c(AbstractC2581i iVar) {
            super(iVar);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.common.api.internal.BasePendingResult
        /* renamed from: b */
        public final R mo19024b(Status status) {
            throw new UnsupportedOperationException("Creating failed results is not supported");
        }
    }

    /* renamed from: com.google.android.gms.common.api.l$a */
    /* loaded from: classes.dex */
    private static final class C2730a<R extends AbstractC2736p> extends BasePendingResult<R> {

        /* renamed from: b */
        private final R f19256b;

        public C2730a(R r) {
            super(Looper.getMainLooper());
            this.f19256b = r;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.common.api.internal.BasePendingResult
        /* renamed from: b */
        public final R mo19024b(Status status) {
            if (status.m19862g() == this.f19256b.mo15624a().m19862g()) {
                return this.f19256b;
            }
            throw new UnsupportedOperationException("Creating failed results is not supported");
        }
    }

    /* renamed from: com.google.android.gms.common.api.l$b */
    /* loaded from: classes.dex */
    private static final class C2731b<R extends AbstractC2736p> extends BasePendingResult<R> {

        /* renamed from: b */
        private final R f19257b;

        public C2731b(AbstractC2581i iVar, R r) {
            super(iVar);
            this.f19257b = r;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.common.api.internal.BasePendingResult
        /* renamed from: b */
        public final R mo19024b(Status status) {
            return this.f19257b;
        }
    }

    @KeepForSdk
    /* renamed from: a */
    public static AbstractC2727k<Status> m19330a(Status status, AbstractC2581i iVar) {
        C2793aa.m19049a(status, "Result must not be null");
        C2719v vVar = new C2719v(iVar);
        vVar.m19768b((C2719v) status);
        return vVar;
    }

    @KeepForSdk
    /* renamed from: a */
    public static <R extends AbstractC2736p> AbstractC2727k<R> m19328a(R r, AbstractC2581i iVar) {
        C2793aa.m19049a(r, "Result must not be null");
        C2793aa.m19041b(!r.mo15624a().m19865d(), "Status code must not be SUCCESS");
        C2731b bVar = new C2731b(iVar, r);
        bVar.m19768b((C2731b) r);
        return bVar;
    }

    @KeepForSdk
    /* renamed from: a */
    public static <R extends AbstractC2736p> AbstractC2726j<R> m19329a(R r) {
        C2793aa.m19049a(r, "Result must not be null");
        C2732c cVar = new C2732c(null);
        cVar.m19768b((C2732c) r);
        return new C2710n(cVar);
    }

    @KeepForSdk
    /* renamed from: b */
    public static <R extends AbstractC2736p> AbstractC2726j<R> m19326b(R r, AbstractC2581i iVar) {
        C2793aa.m19049a(r, "Result must not be null");
        C2732c cVar = new C2732c(iVar);
        cVar.m19768b((C2732c) r);
        return new C2710n(cVar);
    }

    /* renamed from: a */
    public static AbstractC2727k<Status> m19332a() {
        C2719v vVar = new C2719v(Looper.getMainLooper());
        vVar.mo19341a();
        return vVar;
    }

    /* renamed from: b */
    public static <R extends AbstractC2736p> AbstractC2727k<R> m19327b(R r) {
        C2793aa.m19049a(r, "Result must not be null");
        C2793aa.m19041b(r.mo15624a().m19862g() == 16, "Status code must be CommonStatusCodes.CANCELED");
        C2730a aVar = new C2730a(r);
        aVar.mo19341a();
        return aVar;
    }

    @KeepForSdk
    private C2729l() {
    }
}
