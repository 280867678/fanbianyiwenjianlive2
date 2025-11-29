package androidx.transition;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.transition.aa */
/* loaded from: classes.dex */
public class ViewGroupOverlayApi14 extends ViewOverlayApi14 implements ViewGroupOverlayImpl {
    /* JADX INFO: Access modifiers changed from: package-private */
    public ViewGroupOverlayApi14(Context context, ViewGroup viewGroup, View view) {
        super(context, viewGroup, view);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static ViewGroupOverlayApi14 m35524a(ViewGroup viewGroup) {
        return (ViewGroupOverlayApi14) ViewOverlayApi14.m35512d(viewGroup);
    }

    @Override // androidx.transition.ViewGroupOverlayImpl
    /* renamed from: a */
    public void mo35523a(@NonNull View view) {
        this.f8741a.m35508a(view);
    }

    @Override // androidx.transition.ViewGroupOverlayImpl
    /* renamed from: b */
    public void mo35522b(@NonNull View view) {
        this.f8741a.m35503b(view);
    }
}
