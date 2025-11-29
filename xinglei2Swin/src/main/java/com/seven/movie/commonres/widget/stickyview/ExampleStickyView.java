package com.seven.movie.commonres.widget.stickyview;

import android.view.View;

public class ExampleStickyView implements StickyView {
    public int getStickViewType() {
        return 11;
    }

    public boolean isStickyView(View view) {
        if (view.getTag() == null) {
            return null;
        }
        return ((Boolean) view.getTag()).booleanValue();
    }
}
