package androidx.transition;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewGroupOverlay;
import androidx.annotation.NonNull;

/* loaded from: classes.dex */
public class ViewGroupOverlayApi18 implements ViewGroupOverlayImpl {

    /* renamed from: a */
    public final ViewGroupOverlay f6151a;

    public ViewGroupOverlayApi18(@NonNull ViewGroup viewGroup) {
        this.f6151a = viewGroup.getOverlay();
    }

    @Override // androidx.transition.ViewOverlayImpl
    /* renamed from: a */
    public void mo36442a(@NonNull Drawable drawable) {
        this.f6151a.add(drawable);
    }

    @Override // androidx.transition.ViewOverlayImpl
    /* renamed from: b */
    public void mo36441b(@NonNull Drawable drawable) {
        this.f6151a.remove(drawable);
    }

    @Override // androidx.transition.ViewGroupOverlayImpl
    /* renamed from: a */
    public void mo36459a(@NonNull View view) {
        this.f6151a.add(view);
    }

    @Override // androidx.transition.ViewGroupOverlayImpl
    /* renamed from: b */
    public void mo36458b(@NonNull View view) {
        this.f6151a.remove(view);
    }
}
