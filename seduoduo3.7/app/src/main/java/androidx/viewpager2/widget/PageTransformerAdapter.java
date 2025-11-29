package androidx.viewpager2.widget;

import android.view.View;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.viewpager2.widget.ViewPager2;
import java.util.Locale;

/* loaded from: classes.dex */
public final class PageTransformerAdapter extends ViewPager2.OnPageChangeCallback {

    /* renamed from: a */
    public final LinearLayoutManager f6465a;

    /* renamed from: b */
    public ViewPager2.PageTransformer f6466b;

    public PageTransformerAdapter(LinearLayoutManager linearLayoutManager) {
        this.f6465a = linearLayoutManager;
    }

    /* renamed from: a */
    public ViewPager2.PageTransformer m36181a() {
        return this.f6466b;
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    /* renamed from: a */
    public void mo14720a(int i) {
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    /* renamed from: b */
    public void mo9832b(int i) {
    }

    /* renamed from: a */
    public void m36180a(@Nullable ViewPager2.PageTransformer pageTransformer) {
        this.f6466b = pageTransformer;
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    /* renamed from: a */
    public void mo14719a(int i, float f, int i2) {
        if (this.f6466b != null) {
            float f2 = -f;
            for (int i3 = 0; i3 < this.f6465a.m37324e(); i3++) {
                View d = this.f6465a.m37330d(i3);
                if (d != null) {
                    this.f6466b.mo36120a(d, (this.f6465a.m37306l(d) - i) + f2);
                } else {
                    throw new IllegalStateException(String.format(Locale.US, "LayoutManager returned a null child at pos %d/%d while transforming pages", Integer.valueOf(i3), Integer.valueOf(this.f6465a.m37324e())));
                }
            }
        }
    }
}
