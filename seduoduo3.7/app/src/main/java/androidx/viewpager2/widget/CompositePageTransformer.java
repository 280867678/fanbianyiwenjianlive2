package androidx.viewpager2.widget;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.viewpager2.widget.ViewPager2;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class CompositePageTransformer implements ViewPager2.PageTransformer {

    /* renamed from: a */
    public final List<ViewPager2.PageTransformer> f6460a = new ArrayList();

    @Override // androidx.viewpager2.widget.ViewPager2.PageTransformer
    /* renamed from: a */
    public void mo36120a(@NonNull View view, float f) {
        for (ViewPager2.PageTransformer pageTransformer : this.f6460a) {
            pageTransformer.mo36120a(view, f);
        }
    }
}
