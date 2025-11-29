package com.seven.movie.player.mvp.ui.fragment;

import android.view.View;
import com.common.use.delayclick.HOnClickListener;
import com.seven.movie.common.utils.StartActivityUtils;

class BasePlayerFragment$3 extends HOnClickListener {
    final /* synthetic */ BasePlayerFragment this$0;

    BasePlayerFragment$3(BasePlayerFragment basePlayerFragment) {
        this.this$0 = basePlayerFragment;
    }

    public void onMultiClick(View view) {
        StartActivityUtils.userPromotion();
    }
}
