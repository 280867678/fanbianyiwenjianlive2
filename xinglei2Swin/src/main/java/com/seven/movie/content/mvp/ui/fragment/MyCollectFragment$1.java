package com.seven.movie.content.mvp.ui.fragment;

import androidx.viewpager.widget.ViewPager.OnPageChangeListener;
import com.seven.movie.commonservice.cache.session.SessionManager;

class MyCollectFragment$1 implements OnPageChangeListener {
    final /* synthetic */ MyCollectFragment this$0;

    public void onPageScrollStateChanged(int i) {
    }

    public void onPageScrolled(int i, float f, int i2) {
    }

    MyCollectFragment$1(MyCollectFragment myCollectFragment) {
        this.this$0 = myCollectFragment;
    }

    public void onPageSelected(int i) {
        MyCollectFragment.access$002(this.this$0, i);
        MyCollectFragment.access$100(this.this$0).setCollectType(i);
        SessionManager.getDefault().setSessionSysConfig(MyCollectFragment.access$100(this.this$0));
        if (MyCollectFragment.access$000(this.this$0) != 0) {
            if (MyCollectFragment.access$000(this.this$0) != 2) {
                this.this$0.setStatus(false);
                return;
            }
        }
        MyCollectFragment.access$200(this.this$0).updateRightTxt("");
    }
}
