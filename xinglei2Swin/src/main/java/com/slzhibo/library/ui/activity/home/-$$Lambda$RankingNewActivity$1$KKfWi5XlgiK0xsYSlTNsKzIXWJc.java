package com.slzhibo.library.ui.activity.home;

import android.view.View;
import android.view.View.OnClickListener;
import androidx.viewpager.widget.ViewPager;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$RankingNewActivity$1$KKfWi5XlgiK0xsYSlTNsKzIXWJc implements OnClickListener {
    private final /* synthetic */ ViewPager f$0;
    private final /* synthetic */ int f$1;

    public /* synthetic */ -$$Lambda$RankingNewActivity$1$KKfWi5XlgiK0xsYSlTNsKzIXWJc(ViewPager viewPager, int i) {
        this.f$0 = viewPager;
        this.f$1 = i;
    }

    public final void onClick(View view) {
        this.f$0.setCurrentItem(this.f$1, null);
    }
}
