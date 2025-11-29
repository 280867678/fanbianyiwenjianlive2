package androidx.viewpager2.widget;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.viewpager2.widget.ViewPager2;
import java.util.Locale;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.viewpager2.widget.d */
/* loaded from: classes.dex */
public final class C0842d extends ViewPager2.AbstractC0827i {

    /* renamed from: a */
    private final LinearLayoutManager f4191a;

    /* renamed from: b */
    private ViewPager2.AbstractC0832k f4192b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C0842d(LinearLayoutManager linearLayoutManager) {
        this.f4191a = linearLayoutManager;
    }

    @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0827i
    /* renamed from: a */
    public void mo4976a(int i) {
    }

    @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0827i
    /* renamed from: b */
    public void mo4997b(int i, float f, int i2) {
        if (this.f4192b == null) {
            return;
        }
        float f2 = -f;
        for (int i3 = 0; i3 < this.f4191a.mo3956U(); i3++) {
            View mo3955T = this.f4191a.mo3955T(i3);
            if (mo3955T == null) {
                throw new IllegalStateException(String.format(Locale.US, "LayoutManager returned a null child at pos %d/%d while transforming pages", Integer.valueOf(i3), Integer.valueOf(this.f4191a.mo3956U())));
            }
            this.f4192b.mo5001a(mo3955T, (this.f4191a.mo3994o0(mo3955T) - i) + f2);
        }
    }

    @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0827i
    /* renamed from: c */
    public void mo4977c(int i) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public ViewPager2.AbstractC0832k mo5016d() {
        return this.f4192b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public void mo5017e(ViewPager2.AbstractC0832k abstractC0832k) {
        this.f4192b = abstractC0832k;
    }
}
