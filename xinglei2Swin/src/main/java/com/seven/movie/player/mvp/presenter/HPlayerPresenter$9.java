package com.seven.movie.player.mvp.presenter;

import android.view.View;
import android.view.View.OnClickListener;
import com.seven.movie.common.utils.StartActivityUtils;

class HPlayerPresenter$9 implements OnClickListener {
    final /* synthetic */ HPlayerPresenter this$0;

    HPlayerPresenter$9(HPlayerPresenter hPlayerPresenter) {
        this.this$0 = hPlayerPresenter;
    }

    public void onClick(View view) {
        StartActivityUtils.userPromotion();
    }
}
