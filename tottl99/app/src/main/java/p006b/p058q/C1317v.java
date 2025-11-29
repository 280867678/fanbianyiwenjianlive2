package p006b.p058q;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewGroupOverlay;

/* renamed from: b.q.v */
/* loaded from: classes.dex */
class C1317v implements AbstractC1318w {

    /* renamed from: a */
    private final ViewGroupOverlay f6300a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C1317v(ViewGroup viewGroup) {
        this.f6300a = viewGroup.getOverlay();
    }

    @Override // p006b.p058q.AbstractC1254b0
    /* renamed from: a */
    public void mo6368a(Drawable drawable) {
        this.f6300a.add(drawable);
    }

    @Override // p006b.p058q.AbstractC1254b0
    /* renamed from: b */
    public void mo6369b(Drawable drawable) {
        this.f6300a.remove(drawable);
    }

    @Override // p006b.p058q.AbstractC1318w
    /* renamed from: c */
    public void mo6508c(View view) {
        this.f6300a.add(view);
    }

    @Override // p006b.p058q.AbstractC1318w
    /* renamed from: d */
    public void mo6509d(View view) {
        this.f6300a.remove(view);
    }
}
