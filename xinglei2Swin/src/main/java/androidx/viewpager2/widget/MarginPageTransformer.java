package androidx.viewpager2.widget;

import android.view.View;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import androidx.annotation.Px;
import androidx.core.util.Preconditions;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2.PageTransformer;

public final class MarginPageTransformer implements PageTransformer {
    private final int mMarginPx;

    public MarginPageTransformer(@Px int i) {
        Preconditions.checkArgumentNonnegative(i, "Margin must be non-negative");
        this.mMarginPx = i;
    }

    public void transformPage(@NonNull View view, float f) {
        ViewPager2 requireViewPager = requireViewPager(view);
        float f2 = ((float) this.mMarginPx) * f;
        if (requireViewPager.getOrientation() == null) {
            if (requireViewPager.isRtl() != null) {
                f2 = -f2;
            }
            view.setTranslationX(f2);
            return;
        }
        view.setTranslationY(f2);
    }

    private ViewPager2 requireViewPager(@NonNull View view) {
        view = view.getParent();
        ViewParent parent = view.getParent();
        if ((view instanceof RecyclerView) != null && (parent instanceof ViewPager2) != null) {
            return (ViewPager2) parent;
        }
        throw new IllegalStateException("Expected the page view to be managed by a ViewPager2 instance.");
    }
}
