package com.kwad.components.ad.reward.i;

import android.content.Context;

/* loaded from: classes6.dex */
public class a implements b {

    /* renamed from: a  reason: collision with root package name */
    private Context f1958a;

    /* renamed from: b  reason: collision with root package name */
    private com.kwad.components.ad.reward.l f1959b;

    public a(Context context, com.kwad.components.ad.reward.l lVar) {
        this.f1959b = lVar;
        this.f1958a = context;
    }

    @Override // com.kwad.components.ad.reward.i.b
    public final void d() {
        this.f1959b.a(this.f1958a, 1, 1);
    }

    @Override // com.kwad.components.ad.reward.i.b
    public void e() {
        this.f1959b.a(this.f1958a, 13, 2);
    }

    @Override // com.kwad.components.ad.reward.i.b
    public void g() {
        this.f1959b.a(this.f1958a, 117, 2);
    }
}
