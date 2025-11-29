package com.seven.movie.common.hview;

import android.view.View;
import com.common.use.delayclick.HOnClickListener;

class PosterViewHelper$4 extends HOnClickListener {
    final /* synthetic */ PosterViewHelper this$0;
    final /* synthetic */ int val$videoId;

    PosterViewHelper$4(PosterViewHelper posterViewHelper, int i) {
        this.this$0 = posterViewHelper;
        this.val$videoId = i;
    }

    public void onMultiClick(View view) {
        PosterViewHelper.access$300(this.this$0, this.val$videoId);
    }
}
