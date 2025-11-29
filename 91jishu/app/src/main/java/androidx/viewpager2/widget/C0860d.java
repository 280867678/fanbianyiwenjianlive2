package androidx.viewpager2.widget;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.viewpager2.widget.ViewPager2;
import java.util.Locale;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.viewpager2.widget.d */
/* loaded from: classes.dex */
public final class C0860d extends ViewPager2.AbstractC0845i {

    /* renamed from: a */
    private final LinearLayoutManager f4197a;

    /* renamed from: b */
    private ViewPager2.AbstractC0850k f4198b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C0860d(LinearLayoutManager linearLayoutManager) {
        this.f4197a = linearLayoutManager;
    }

    @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0845i
    /* renamed from: a */
    public void mo22764a(int i) {
    }

    @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0845i
    /* renamed from: b */
    public void mo22763b(int i, float f, int i2) {
        if (this.f4198b == null) {
            return;
        }
        float f2 = -f;
        for (int i3 = 0; i3 < this.f4197a.m23638U(); i3++) {
            View m23639T = this.f4197a.m23639T(i3);
            if (m23639T == null) {
                throw new IllegalStateException(String.format(Locale.US, "LayoutManager returned a null child at pos %d/%d while transforming pages", Integer.valueOf(i3), Integer.valueOf(this.f4197a.m23638U())));
            }
            this.f4198b.m22778a(m23639T, (this.f4197a.m23605o0(m23639T) - i) + f2);
        }
    }

    @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0845i
    /* renamed from: c */
    public void mo22762c(int i) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public ViewPager2.AbstractC0850k m22761d() {
        return this.f4198b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public void m22760e(ViewPager2.AbstractC0850k abstractC0850k) {
        this.f4198b = abstractC0850k;
    }
}
