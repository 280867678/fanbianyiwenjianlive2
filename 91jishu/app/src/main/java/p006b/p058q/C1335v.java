package p006b.p058q;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewGroupOverlay;

/* renamed from: b.q.v */
/* loaded from: classes.dex */
class C1335v implements AbstractC1336w {

    /* renamed from: a */
    private final ViewGroupOverlay f6306a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C1335v(ViewGroup viewGroup) {
        this.f6306a = viewGroup.getOverlay();
    }

    @Override // p006b.p058q.AbstractC1272b0
    /* renamed from: a */
    public void mo20949a(Drawable drawable) {
        this.f6306a.add(drawable);
    }

    @Override // p006b.p058q.AbstractC1272b0
    /* renamed from: b */
    public void mo20948b(Drawable drawable) {
        this.f6306a.remove(drawable);
    }

    @Override // p006b.p058q.AbstractC1336w
    /* renamed from: c */
    public void mo20956c(View view) {
        this.f6306a.add(view);
    }

    @Override // p006b.p058q.AbstractC1336w
    /* renamed from: d */
    public void mo20955d(View view) {
        this.f6306a.remove(view);
    }
}
