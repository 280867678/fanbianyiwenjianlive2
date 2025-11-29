package android.support.transition;

import android.graphics.drawable.Drawable;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0213ak;
import android.view.View;
import android.view.ViewOverlay;

@AbstractC0213ak(m72229a = 18)
/* renamed from: android.support.transition.ar */
/* loaded from: classes3.dex */
class C0631ar implements AbstractC0632as {

    /* renamed from: a */
    private final ViewOverlay f2671a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C0631ar(@AbstractC0208af View view) {
        this.f2671a = view.getOverlay();
    }

    @Override // android.support.transition.AbstractC0632as
    /* renamed from: a */
    public void mo70615a(@AbstractC0208af Drawable drawable) {
        this.f2671a.add(drawable);
    }

    @Override // android.support.transition.AbstractC0632as
    /* renamed from: a */
    public void mo70616a() {
        this.f2671a.clear();
    }

    @Override // android.support.transition.AbstractC0632as
    /* renamed from: b */
    public void mo70614b(@AbstractC0208af Drawable drawable) {
        this.f2671a.remove(drawable);
    }
}
