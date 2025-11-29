package androidx.transition;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;

/* loaded from: classes.dex */
public class ViewGroupOverlayApi14 extends ViewOverlayApi14 implements ViewGroupOverlayImpl {
    public ViewGroupOverlayApi14(Context context, ViewGroup viewGroup, View view) {
        super(context, viewGroup, view);
    }

    /* renamed from: a */
    public static ViewGroupOverlayApi14 m36460a(ViewGroup viewGroup) {
        return (ViewGroupOverlayApi14) ViewOverlayApi14.m36451c(viewGroup);
    }

    @Override // androidx.transition.ViewGroupOverlayImpl
    /* renamed from: b */
    public void mo36458b(@NonNull View view) {
        this.f6160a.m36443b(view);
    }

    @Override // androidx.transition.ViewGroupOverlayImpl
    /* renamed from: a */
    public void mo36459a(@NonNull View view) {
        this.f6160a.m36447a(view);
    }
}
