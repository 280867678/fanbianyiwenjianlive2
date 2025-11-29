package com.slzhibo.library.ui.activity.mylive;

import android.view.View;
import android.view.View.OnClickListener;
import androidx.viewpager.widget.ViewPager;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$WearCenterActivity$1$KO-9FTSJ6Ipxcm_5daqTqwmPQ0w implements OnClickListener {
    private final /* synthetic */ ViewPager f$0;
    private final /* synthetic */ int f$1;

    public /* synthetic */ -$$Lambda$WearCenterActivity$1$KO-9FTSJ6Ipxcm_5daqTqwmPQ0w(ViewPager viewPager, int i) {
        this.f$0 = viewPager;
        this.f$1 = i;
    }

    public final void onClick(View view) {
        this.f$0.setCurrentItem(this.f$1, null);
    }
}
