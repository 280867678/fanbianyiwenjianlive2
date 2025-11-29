package p006b.p058q;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewGroupOverlay;

/* renamed from: b.q.v */
/* loaded from: classes.dex */
class C1343v implements AbstractC1344w {

    /* renamed from: a */
    private final ViewGroupOverlay f6293a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C1343v(ViewGroup viewGroup) {
        this.f6293a = viewGroup.getOverlay();
    }

    @Override // p006b.p058q.AbstractC1280b0
    /* renamed from: a */
    public void mo21994a(Drawable drawable) {
        this.f6293a.add(drawable);
    }

    @Override // p006b.p058q.AbstractC1280b0
    /* renamed from: b */
    public void mo21993b(Drawable drawable) {
        this.f6293a.remove(drawable);
    }

    @Override // p006b.p058q.AbstractC1344w
    /* renamed from: c */
    public void mo22001c(View view) {
        this.f6293a.add(view);
    }

    @Override // p006b.p058q.AbstractC1344w
    /* renamed from: d */
    public void mo22000d(View view) {
        this.f6293a.remove(view);
    }
}
