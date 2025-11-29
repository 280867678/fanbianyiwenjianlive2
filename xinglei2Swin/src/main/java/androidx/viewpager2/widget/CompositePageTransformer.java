package androidx.viewpager2.widget;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.viewpager2.widget.ViewPager2.PageTransformer;
import java.util.ArrayList;
import java.util.List;

public final class CompositePageTransformer implements PageTransformer {
    private final List<PageTransformer> mTransformers = new ArrayList();

    public void addTransformer(@NonNull PageTransformer pageTransformer) {
        this.mTransformers.add(pageTransformer);
    }

    public void removeTransformer(@NonNull PageTransformer pageTransformer) {
        this.mTransformers.remove(pageTransformer);
    }

    public void transformPage(@NonNull View view, float f) {
        for (PageTransformer transformPage : this.mTransformers) {
            transformPage.transformPage(view, f);
        }
    }
}
