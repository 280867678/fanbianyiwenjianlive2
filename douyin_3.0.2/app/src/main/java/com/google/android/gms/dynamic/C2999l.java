package com.google.android.gms.dynamic;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.google.android.gms.dynamic.AbstractC2983a;

/* renamed from: com.google.android.gms.dynamic.l */
/* loaded from: classes.dex */
final class C2999l implements AbstractC2983a.AbstractC2984a {

    /* renamed from: a */
    private final /* synthetic */ FrameLayout f19825a;

    /* renamed from: b */
    private final /* synthetic */ LayoutInflater f19826b;

    /* renamed from: c */
    private final /* synthetic */ ViewGroup f19827c;

    /* renamed from: d */
    private final /* synthetic */ Bundle f19828d;

    /* renamed from: e */
    private final /* synthetic */ AbstractC2983a f19829e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C2999l(AbstractC2983a aVar, FrameLayout frameLayout, LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f19829e = aVar;
        this.f19825a = frameLayout;
        this.f19826b = layoutInflater;
        this.f19827c = viewGroup;
        this.f19828d = bundle;
    }

    @Override // com.google.android.gms.dynamic.AbstractC2983a.AbstractC2984a
    /* renamed from: a */
    public final int mo18308a() {
        return 2;
    }

    @Override // com.google.android.gms.dynamic.AbstractC2983a.AbstractC2984a
    /* renamed from: a */
    public final void mo18307a(AbstractC2992e eVar) {
        AbstractC2992e eVar2;
        this.f19825a.removeAllViews();
        FrameLayout frameLayout = this.f19825a;
        eVar2 = this.f19829e.f19811a;
        frameLayout.addView(eVar2.m18346a(this.f19826b, this.f19827c, this.f19828d));
    }
}
