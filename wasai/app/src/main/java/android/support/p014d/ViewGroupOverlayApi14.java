package android.support.p014d;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: android.support.d.u */
/* loaded from: classes.dex */
public class ViewGroupOverlayApi14 extends ViewOverlayApi14 implements ViewGroupOverlayImpl {
    /* JADX INFO: Access modifiers changed from: package-private */
    public ViewGroupOverlayApi14(Context context, ViewGroup viewGroup, View view) {
        super(context, viewGroup, view);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static ViewGroupOverlayApi14 m25663a(ViewGroup viewGroup) {
        return (ViewGroupOverlayApi14) ViewOverlayApi14.m25816d(viewGroup);
    }

    @Override // android.support.p014d.ViewGroupOverlayImpl
    /* renamed from: a */
    public void mo25660a(View view) {
        this.f639a.m25813a(view);
    }

    @Override // android.support.p014d.ViewGroupOverlayImpl
    /* renamed from: b */
    public void mo25659b(View view) {
        this.f639a.m25810b(view);
    }
}
