package com.seven.movie.commonres.widget.marquee;

import android.view.View;

/* loaded from: classes10.dex */
public interface MarqueeProvider<T> {

    /* renamed from: com.seven.movie.commonres.widget.marquee.MarqueeProvider$-CC  reason: invalid class name */
    /* loaded from: classes10.dex */
    public final /* synthetic */ class CC {
        public static View $default$providerItemView(MarqueeProvider marqueeProvider) {
            return null;
        }
    }

    View providerItemView();

    void setUpItem(T t, View view, int i);
}
