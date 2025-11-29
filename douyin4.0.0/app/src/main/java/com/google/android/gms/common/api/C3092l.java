package com.google.android.gms.common.api;

import android.os.Looper;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.common.api.internal.C3073n;
import com.google.android.gms.common.api.internal.C3082v;
import com.google.android.gms.common.internal.C3156aa;

@KeepForSdk
/* renamed from: com.google.android.gms.common.api.l */
/* loaded from: classes.dex */
public final class C3092l {
    @KeepForSdk
    /* renamed from: a */
    public static AbstractC3090k<Status> m21916a(Status status) {
        C3156aa.m21634a(status, "Result must not be null");
        C3082v vVar = new C3082v(Looper.getMainLooper());
        vVar.m22353b((C3082v) status);
        return vVar;
    }

    /* renamed from: com.google.android.gms.common.api.l$c */
    /* loaded from: classes.dex */
    private static final class C3095c<R extends AbstractC3099p> extends BasePendingResult<R> {
        public C3095c(AbstractC2944i iVar) {
            super(iVar);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.common.api.internal.BasePendingResult
        /* renamed from: b */
        public final R mo21609b(Status status) {
            throw new UnsupportedOperationException("Creating failed results is not supported");
        }
    }

    /* renamed from: com.google.android.gms.common.api.l$a */
    /* loaded from: classes.dex */
    private static final class C3093a<R extends AbstractC3099p> extends BasePendingResult<R> {

        /* renamed from: b */
        private final R f21282b;

        public C3093a(R r) {
            super(Looper.getMainLooper());
            this.f21282b = r;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.common.api.internal.BasePendingResult
        /* renamed from: b */
        public final R mo21609b(Status status) {
            if (status.m22447g() == this.f21282b.mo18209a().m22447g()) {
                return this.f21282b;
            }
            throw new UnsupportedOperationException("Creating failed results is not supported");
        }
    }

    /* renamed from: com.google.android.gms.common.api.l$b */
    /* loaded from: classes.dex */
    private static final class C3094b<R extends AbstractC3099p> extends BasePendingResult<R> {

        /* renamed from: b */
        private final R f21283b;

        public C3094b(AbstractC2944i iVar, R r) {
            super(iVar);
            this.f21283b = r;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.common.api.internal.BasePendingResult
        /* renamed from: b */
        public final R mo21609b(Status status) {
            return this.f21283b;
        }
    }

    @KeepForSdk
    /* renamed from: a */
    public static AbstractC3090k<Status> m21915a(Status status, AbstractC2944i iVar) {
        C3156aa.m21634a(status, "Result must not be null");
        C3082v vVar = new C3082v(iVar);
        vVar.m22353b((C3082v) status);
        return vVar;
    }

    @KeepForSdk
    /* renamed from: a */
    public static <R extends AbstractC3099p> AbstractC3090k<R> m21913a(R r, AbstractC2944i iVar) {
        C3156aa.m21634a(r, "Result must not be null");
        C3156aa.m21626b(!r.mo18209a().m22450d(), "Status code must not be SUCCESS");
        C3094b bVar = new C3094b(iVar, r);
        bVar.m22353b((C3094b) r);
        return bVar;
    }

    @KeepForSdk
    /* renamed from: a */
    public static <R extends AbstractC3099p> AbstractC3089j<R> m21914a(R r) {
        C3156aa.m21634a(r, "Result must not be null");
        C3095c cVar = new C3095c(null);
        cVar.m22353b((C3095c) r);
        return new C3073n(cVar);
    }

    @KeepForSdk
    /* renamed from: b */
    public static <R extends AbstractC3099p> AbstractC3089j<R> m21911b(R r, AbstractC2944i iVar) {
        C3156aa.m21634a(r, "Result must not be null");
        C3095c cVar = new C3095c(iVar);
        cVar.m22353b((C3095c) r);
        return new C3073n(cVar);
    }

    /* renamed from: a */
    public static AbstractC3090k<Status> m21917a() {
        C3082v vVar = new C3082v(Looper.getMainLooper());
        vVar.mo21926a();
        return vVar;
    }

    /* renamed from: b */
    public static <R extends AbstractC3099p> AbstractC3090k<R> m21912b(R r) {
        C3156aa.m21634a(r, "Result must not be null");
        C3156aa.m21626b(r.mo18209a().m22447g() == 16, "Status code must be CommonStatusCodes.CANCELED");
        C3093a aVar = new C3093a(r);
        aVar.mo21926a();
        return aVar;
    }

    @KeepForSdk
    private C3092l() {
    }
}
