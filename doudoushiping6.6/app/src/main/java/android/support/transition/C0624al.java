package android.support.transition;

import android.graphics.drawable.Drawable;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0213ak;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewGroupOverlay;

@AbstractC0213ak(m72229a = 18)
/* renamed from: android.support.transition.al */
/* loaded from: classes3.dex */
class C0624al implements AbstractC0625am {

    /* renamed from: a */
    private final ViewGroupOverlay f2658a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C0624al(@AbstractC0208af ViewGroup viewGroup) {
        this.f2658a = viewGroup.getOverlay();
    }

    @Override // android.support.transition.AbstractC0632as
    /* renamed from: a */
    public void mo70615a(@AbstractC0208af Drawable drawable) {
        this.f2658a.add(drawable);
    }

    @Override // android.support.transition.AbstractC0632as
    /* renamed from: a */
    public void mo70616a() {
        this.f2658a.clear();
    }

    @Override // android.support.transition.AbstractC0632as
    /* renamed from: b */
    public void mo70614b(@AbstractC0208af Drawable drawable) {
        this.f2658a.remove(drawable);
    }

    @Override // android.support.transition.AbstractC0625am
    /* renamed from: a */
    public void mo70624a(@AbstractC0208af View view) {
        this.f2658a.add(view);
    }

    @Override // android.support.transition.AbstractC0625am
    /* renamed from: b */
    public void mo70623b(@AbstractC0208af View view) {
        this.f2658a.remove(view);
    }
}
