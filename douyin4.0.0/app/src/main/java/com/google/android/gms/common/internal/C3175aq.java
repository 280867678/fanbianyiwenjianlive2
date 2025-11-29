package com.google.android.gms.common.internal;

import com.google.android.gms.common.api.AbstractC3090k;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.C3264z;
import com.google.android.gms.tasks.C4190l;
import java.util.concurrent.TimeUnit;

/* renamed from: com.google.android.gms.common.internal.aq */
/* loaded from: classes.dex */
final class C3175aq implements AbstractC3090k.AbstractC3091a {

    /* renamed from: a */
    private final /* synthetic */ AbstractC3090k f21476a;

    /* renamed from: b */
    private final /* synthetic */ C4190l f21477b;

    /* renamed from: c */
    private final /* synthetic */ C3264z.AbstractC3265a f21478c;

    /* renamed from: d */
    private final /* synthetic */ C3264z.AbstractC3266b f21479d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3175aq(AbstractC3090k kVar, C4190l lVar, C3264z.AbstractC3265a aVar, C3264z.AbstractC3266b bVar) {
        this.f21476a = kVar;
        this.f21477b = lVar;
        this.f21478c = aVar;
        this.f21479d = bVar;
    }

    @Override // com.google.android.gms.common.api.AbstractC3090k.AbstractC3091a
    /* renamed from: a */
    public final void mo21617a(Status status) {
        if (status.m22450d()) {
            this.f21477b.m18149a((C4190l) this.f21478c.mo21255a(this.f21476a.mo21925a(0L, TimeUnit.MILLISECONDS)));
            return;
        }
        this.f21477b.m18150a((Exception) this.f21479d.mo21254a(status));
    }
}
