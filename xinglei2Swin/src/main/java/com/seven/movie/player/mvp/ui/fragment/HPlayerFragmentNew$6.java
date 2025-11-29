package com.seven.movie.player.mvp.ui.fragment;

import android.view.View;
import android.view.View.OnClickListener;

class HPlayerFragmentNew$6 implements OnClickListener {
    final /* synthetic */ HPlayerFragmentNew this$0;
    final /* synthetic */ int val$itemScrollX;

    HPlayerFragmentNew$6(HPlayerFragmentNew hPlayerFragmentNew, int i) {
        this.this$0 = hPlayerFragmentNew;
        this.val$itemScrollX = i;
    }

    public void onClick(View view) {
        view = this.this$0.rvGame;
        view.smoothScrollBy(-this.val$itemScrollX, (int) view.getY());
    }
}
