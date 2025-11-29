package com.seven.movie.player.mvp.ui.widget.player;

import android.view.View;
import com.common.use.delayclick.HOnClickListener;

class HVideoViewNew$3 extends HOnClickListener {
    final /* synthetic */ HVideoViewNew this$0;

    HVideoViewNew$3(HVideoViewNew hVideoViewNew) {
        this.this$0 = hVideoViewNew;
    }

    public void onMultiClick(View view) {
        this.this$0.jumpVip(view);
    }
}
