package com.seven.movie.commonres.widget.stickyview;

import android.view.View;

/* loaded from: classes10.dex */
public class ExampleStickyView implements StickyView {
    @Override // com.seven.movie.commonres.widget.stickyview.StickyView
    public int getStickViewType() {
        return 11;
    }

    @Override // com.seven.movie.commonres.widget.stickyview.StickyView
    public boolean isStickyView(View view) {
        if (view.getTag() == null) {
            return false;
        }
        return ((Boolean) view.getTag()).booleanValue();
    }
}
