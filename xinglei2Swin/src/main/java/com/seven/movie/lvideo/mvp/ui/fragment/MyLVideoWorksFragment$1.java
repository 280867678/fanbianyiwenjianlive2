package com.seven.movie.lvideo.mvp.ui.fragment;

import androidx.viewpager.widget.ViewPager.OnPageChangeListener;
import com.seven.movie.commonsdk.core.EventBusHub;
import org.simple.eventbus.EventBus;

class MyLVideoWorksFragment$1 implements OnPageChangeListener {
    final /* synthetic */ MyLVideoWorksFragment this$0;

    public void onPageScrollStateChanged(int i) {
    }

    public void onPageScrolled(int i, float f, int i2) {
    }

    MyLVideoWorksFragment$1(MyLVideoWorksFragment myLVideoWorksFragment) {
        this.this$0 = myLVideoWorksFragment;
    }

    public void onPageSelected(int i) {
        MyLVideoWorksFragment myLVideoWorksFragment = this.this$0;
        myLVideoWorksFragment.position = i;
        myLVideoWorksFragment.setStatus(false, false);
        EventBus.getDefault().post(Boolean.valueOf(true), EventBusHub.UPLOAD_EDIT);
    }
}
