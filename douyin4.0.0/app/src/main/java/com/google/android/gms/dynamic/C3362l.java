package com.google.android.gms.dynamic;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.google.android.gms.dynamic.AbstractC3346a;

/* renamed from: com.google.android.gms.dynamic.l */
/* loaded from: classes.dex */
final class C3362l implements AbstractC3346a.AbstractC3347a {

    /* renamed from: a */
    private final /* synthetic */ FrameLayout f21851a;

    /* renamed from: b */
    private final /* synthetic */ LayoutInflater f21852b;

    /* renamed from: c */
    private final /* synthetic */ ViewGroup f21853c;

    /* renamed from: d */
    private final /* synthetic */ Bundle f21854d;

    /* renamed from: e */
    private final /* synthetic */ AbstractC3346a f21855e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3362l(AbstractC3346a aVar, FrameLayout frameLayout, LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f21855e = aVar;
        this.f21851a = frameLayout;
        this.f21852b = layoutInflater;
        this.f21853c = viewGroup;
        this.f21854d = bundle;
    }

    @Override // com.google.android.gms.dynamic.AbstractC3346a.AbstractC3347a
    /* renamed from: a */
    public final int mo20893a() {
        return 2;
    }

    @Override // com.google.android.gms.dynamic.AbstractC3346a.AbstractC3347a
    /* renamed from: a */
    public final void mo20892a(AbstractC3355e eVar) {
        AbstractC3355e eVar2;
        this.f21851a.removeAllViews();
        FrameLayout frameLayout = this.f21851a;
        eVar2 = this.f21855e.f21837a;
        frameLayout.addView(eVar2.m20931a(this.f21852b, this.f21853c, this.f21854d));
    }
}
