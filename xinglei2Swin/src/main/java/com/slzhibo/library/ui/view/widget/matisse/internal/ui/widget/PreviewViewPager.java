package com.slzhibo.library.ui.view.widget.matisse.internal.ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.viewpager.widget.ViewPager;
import com.slzhibo.library.ui.view.widget.imagezoom.ImageViewTouch;

public class PreviewViewPager extends ViewPager {
    public PreviewViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    protected boolean canScroll(View view, boolean z, int i, int i2, int i3) {
        if (!(view instanceof ImageViewTouch)) {
            return super.canScroll(view, z, i, i2, i3);
        }
        if (!((ImageViewTouch) view).canScroll(i)) {
            if (super.canScroll(view, z, i, i2, i3) == null) {
                view = null;
                return view;
            }
        }
        view = true;
        return view;
    }
}
