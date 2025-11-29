package com.seven.movie.mvp.ui.activity;

import android.view.View;
import com.common.use.delayclick.HOnClickListener;

class MainActivity$1 extends HOnClickListener {
    final /* synthetic */ MainActivity this$0;

    MainActivity$1(MainActivity mainActivity) {
        this.this$0 = mainActivity;
    }

    public void onMultiClick(View view) {
        this.this$0.showHomeAd(false);
        MainActivity.access$002(this.this$0, false);
    }
}
