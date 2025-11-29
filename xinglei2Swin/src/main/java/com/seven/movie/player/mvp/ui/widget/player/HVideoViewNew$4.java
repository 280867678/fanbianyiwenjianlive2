package com.seven.movie.player.mvp.ui.widget.player;

import android.view.View;
import com.common.use.delayclick.HOnClickListener;
import com.seven.movie.common.utils.StartActivityUtils;

class HVideoViewNew$4 extends HOnClickListener {
    final /* synthetic */ HVideoViewNew this$0;

    HVideoViewNew$4(HVideoViewNew hVideoViewNew) {
        this.this$0 = hVideoViewNew;
    }

    public void onMultiClick(View view) {
        StartActivityUtils.userPromotion();
    }
}
