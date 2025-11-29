package com.seven.movie.player.mvp.ui.fragment;

import com.seven.movie.player.mvp.ui.fragment.CommentCtl.CommentListener;

class HPlayerFragment$4 implements CommentListener {
    final /* synthetic */ HPlayerFragment this$0;

    HPlayerFragment$4(HPlayerFragment hPlayerFragment) {
        this.this$0 = hPlayerFragment;
    }

    public void showCommentInfo(int i) {
        this.this$0.playerTabView.showCommentCount(i);
    }
}
