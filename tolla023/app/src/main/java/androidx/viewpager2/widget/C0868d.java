package androidx.viewpager2.widget;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.viewpager2.widget.ViewPager2;
import java.util.Locale;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.viewpager2.widget.d */
/* loaded from: classes.dex */
public final class C0868d extends ViewPager2.AbstractC0853i {

    /* renamed from: a */
    private final LinearLayoutManager f4182a;

    /* renamed from: b */
    private ViewPager2.AbstractC0858k f4183b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C0868d(LinearLayoutManager linearLayoutManager) {
        this.f4182a = linearLayoutManager;
    }

    @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0853i
    /* renamed from: a */
    public void mo23809a(int i) {
    }

    @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0853i
    /* renamed from: b */
    public void mo23808b(int i, float f, int i2) {
        if (this.f4183b == null) {
            return;
        }
        float f2 = -f;
        for (int i3 = 0; i3 < this.f4182a.m24672U(); i3++) {
            View m24673T = this.f4182a.m24673T(i3);
            if (m24673T == null) {
                throw new IllegalStateException(String.format(Locale.US, "LayoutManager returned a null child at pos %d/%d while transforming pages", Integer.valueOf(i3), Integer.valueOf(this.f4182a.m24672U())));
            }
            this.f4183b.m23823a(m24673T, (this.f4182a.m24639o0(m24673T) - i) + f2);
        }
    }

    @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0853i
    /* renamed from: c */
    public void mo23807c(int i) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public ViewPager2.AbstractC0858k m23806d() {
        return this.f4183b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public void m23805e(ViewPager2.AbstractC0858k abstractC0858k) {
        this.f4183b = abstractC0858k;
    }
}
