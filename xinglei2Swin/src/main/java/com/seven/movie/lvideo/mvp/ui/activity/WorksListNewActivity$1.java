package com.seven.movie.lvideo.mvp.ui.activity;

import com.seven.movie.commonres.widget.tablayout.SmartTabLayout.OnTabClickListener;

class WorksListNewActivity$1 implements OnTabClickListener {
    final /* synthetic */ WorksListNewActivity this$0;

    WorksListNewActivity$1(WorksListNewActivity worksListNewActivity) {
        this.this$0 = worksListNewActivity;
    }

    public void onTabClicked(int i) {
        WorksListNewActivity.access$002(this.this$0, i);
        this.this$0.setStatus(false, false);
    }
}
