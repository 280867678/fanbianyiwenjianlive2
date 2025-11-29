package com.seven.movie.commonres.widget.marquee;

import android.view.View;

public interface MarqueeProvider<T> {

    public final /* synthetic */ class -CC {
        public static View $default$providerItemView(MarqueeProvider marqueeProvider) {
            return null;
        }
    }

    View providerItemView();

    void setUpItem(T t, View view, int i);
}
