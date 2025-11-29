package com.google.android.gms.common.internal;

import com.google.android.gms.common.api.AbstractC2727k;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.C2901z;
import com.google.android.gms.tasks.C3827l;
import java.util.concurrent.TimeUnit;

/* renamed from: com.google.android.gms.common.internal.aq */
/* loaded from: classes.dex */
final class C2812aq implements AbstractC2727k.AbstractC2728a {

    /* renamed from: a */
    private final /* synthetic */ AbstractC2727k f19450a;

    /* renamed from: b */
    private final /* synthetic */ C3827l f19451b;

    /* renamed from: c */
    private final /* synthetic */ C2901z.AbstractC2902a f19452c;

    /* renamed from: d */
    private final /* synthetic */ C2901z.AbstractC2903b f19453d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C2812aq(AbstractC2727k kVar, C3827l lVar, C2901z.AbstractC2902a aVar, C2901z.AbstractC2903b bVar) {
        this.f19450a = kVar;
        this.f19451b = lVar;
        this.f19452c = aVar;
        this.f19453d = bVar;
    }

    @Override // com.google.android.gms.common.api.AbstractC2727k.AbstractC2728a
    /* renamed from: a */
    public final void mo19032a(Status status) {
        if (status.m19865d()) {
            this.f19451b.m15564a((C3827l) this.f19452c.mo18670a(this.f19450a.mo19340a(0L, TimeUnit.MILLISECONDS)));
            return;
        }
        this.f19451b.m15565a((Exception) this.f19453d.mo18669a(status));
    }
}
