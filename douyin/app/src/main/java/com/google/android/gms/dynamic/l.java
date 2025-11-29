package com.google.android.gms.dynamic;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.google.android.gms.dynamic.a;

/* loaded from: classes.dex */
final class l implements a.AbstractC0225a {

    /* renamed from: a  reason: collision with root package name */
    private final /* synthetic */ FrameLayout f6138a;

    /* renamed from: b  reason: collision with root package name */
    private final /* synthetic */ LayoutInflater f6139b;

    /* renamed from: c  reason: collision with root package name */
    private final /* synthetic */ ViewGroup f6140c;

    /* renamed from: d  reason: collision with root package name */
    private final /* synthetic */ Bundle f6141d;
    private final /* synthetic */ a e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public l(a aVar, FrameLayout frameLayout, LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.e = aVar;
        this.f6138a = frameLayout;
        this.f6139b = layoutInflater;
        this.f6140c = viewGroup;
        this.f6141d = bundle;
    }

    @Override // com.google.android.gms.dynamic.a.AbstractC0225a
    public final void a(e eVar) {
        e eVar2;
        this.f6138a.removeAllViews();
        FrameLayout frameLayout = this.f6138a;
        eVar2 = this.e.f6124a;
        frameLayout.addView(eVar2.a(this.f6139b, this.f6140c, this.f6141d));
    }

    @Override // com.google.android.gms.dynamic.a.AbstractC0225a
    public final int getState() {
        return 2;
    }
}
