package cd;

import android.graphics.drawable.Drawable;

/* renamed from: cd.̖̗̗̙̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
class C22495 implements Drawable.Callback {

    /* renamed from: ̙̖̖̙̙̖  reason: not valid java name and contains not printable characters */
    final /* synthetic */ C22499 f68298;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C22495(C22499 r1) {
        this.f68298 = r1;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        this.f68298.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        this.f68298.scheduleSelf(runnable, j);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        this.f68298.unscheduleSelf(runnable);
    }
}
