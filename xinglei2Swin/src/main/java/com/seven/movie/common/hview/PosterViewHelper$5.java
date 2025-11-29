package com.seven.movie.common.hview;

import android.view.View;
import com.common.use.delayclick.HOnClickListener;

class PosterViewHelper$5 extends HOnClickListener {
    final /* synthetic */ PosterViewHelper this$0;
    final /* synthetic */ int val$videoId;

    PosterViewHelper$5(PosterViewHelper posterViewHelper, int i) {
        this.this$0 = posterViewHelper;
        this.val$videoId = i;
    }

    public void onMultiClick(View view) {
        PosterViewHelper.access$300(this.this$0, this.val$videoId);
    }
}
