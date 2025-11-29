package com.seven.movie.agent.mvp.ui.fragment;

import android.view.View;
import android.view.View.OnClickListener;
import com.seven.movie.agent.mvp.presenter.MyCashPresenter;

class MyCashFragment$4 implements OnClickListener {
    final /* synthetic */ MyCashFragment this$0;

    MyCashFragment$4(MyCashFragment myCashFragment) {
        this.this$0 = myCashFragment;
    }

    public void onClick(View view) {
        ((MyCashPresenter) MyCashFragment.access$200(this.this$0)).getPromotionOTCToken();
    }
}
