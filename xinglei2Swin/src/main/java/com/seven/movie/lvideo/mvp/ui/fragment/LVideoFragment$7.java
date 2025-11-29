package com.seven.movie.lvideo.mvp.ui.fragment;

import com.seven.movie.common.base.HLWBaseFragment;

class LVideoFragment$7 implements Runnable {
    final /* synthetic */ LVideoFragment this$0;

    LVideoFragment$7(LVideoFragment lVideoFragment) {
        this.this$0 = lVideoFragment;
    }

    public void run() {
        LVideoFragment lVideoFragment = this.this$0;
        if (lVideoFragment.vpLvContainer != null) {
            HLWBaseFragment hLWBaseFragment = ((LittleVideoTab) LVideoFragment.access$000(lVideoFragment).get(this.this$0.vpLvContainer.getCurrentItem())).tabFragment;
            if (hLWBaseFragment instanceof LVideoBaseFragment) {
                ((LVideoBaseFragment) hLWBaseFragment).onPageResume();
            }
        }
    }
}
