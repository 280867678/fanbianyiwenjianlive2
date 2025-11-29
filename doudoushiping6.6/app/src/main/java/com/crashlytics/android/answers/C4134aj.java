package com.crashlytics.android.answers;

import android.content.Context;
import io.fabric.sdk.android.services.common.AbstractC17622j;
import io.fabric.sdk.android.services.p462b.AbstractC17582d;
import io.fabric.sdk.android.services.p462b.AbstractC17591g;
import io.fabric.sdk.android.services.settings.C17698b;
import java.io.IOException;
import java.util.UUID;

/* renamed from: com.crashlytics.android.answers.aj */
/* loaded from: classes2.dex */
class C4134aj extends AbstractC17582d<SessionEvent> {

    /* renamed from: k */
    private static final String f12058k = "sa";

    /* renamed from: l */
    private static final String f12059l = ".tap";

    /* renamed from: m */
    private C17698b f12060m;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C4134aj(Context context, C4139ao aoVar, AbstractC17622j jVar, AbstractC17591g gVar) throws IOException {
        super(context, aoVar, jVar, gVar, 100);
    }

    @Override // io.fabric.sdk.android.services.p462b.AbstractC17582d
    /* renamed from: a */
    protected String mo17980a() {
        UUID randomUUID = UUID.randomUUID();
        return f12058k + AbstractC17582d.f55805a + randomUUID.toString() + AbstractC17582d.f55805a + this.f55811g.mo17756a() + f12059l;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // io.fabric.sdk.android.services.p462b.AbstractC17582d
    /* renamed from: b */
    public int mo17974b() {
        C17698b bVar = this.f12060m;
        return bVar == null ? super.mo17974b() : bVar.f56176e;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // io.fabric.sdk.android.services.p462b.AbstractC17582d
    /* renamed from: c */
    public int mo17972c() {
        C17698b bVar = this.f12060m;
        return bVar == null ? super.mo17972c() : bVar.f56174c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m56843a(C17698b bVar) {
        this.f12060m = bVar;
    }
}
