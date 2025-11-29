package com.seven.movie.player.mvp.ui.fragment;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.OnScrollListener;

class HPlayerFragmentNew$4 extends OnScrollListener {
    final /* synthetic */ HPlayerFragmentNew this$0;

    HPlayerFragmentNew$4(HPlayerFragmentNew hPlayerFragmentNew) {
        this.this$0 = hPlayerFragmentNew;
    }

    public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int i) {
        super.onScrollStateChanged(recyclerView, i);
    }

    public void onScrolled(@NonNull RecyclerView recyclerView, int i, int i2) {
        super.onScrolled(recyclerView, i, i2);
        if ((this.this$0.rvGame.getLayoutManager() instanceof LinearLayoutManager) != 0 && HPlayerFragmentNew.access$000(this.this$0).getData().size() >= HPlayerFragmentNew.access$100(this.this$0)) {
            if (recyclerView.canScrollHorizontally(-1) == 0) {
                this.this$0.rlGameMore.setVisibility(0);
                this.this$0.rlGamePre.setVisibility(8);
            } else if (recyclerView.canScrollHorizontally(1) == null) {
                this.this$0.rlGameMore.setVisibility(8);
                this.this$0.rlGamePre.setVisibility(0);
            } else {
                this.this$0.rlGameMore.setVisibility(0);
                this.this$0.rlGamePre.setVisibility(0);
            }
        }
    }
}
