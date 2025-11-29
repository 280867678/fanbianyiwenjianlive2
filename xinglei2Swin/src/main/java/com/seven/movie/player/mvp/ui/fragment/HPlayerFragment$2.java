package com.seven.movie.player.mvp.ui.fragment;

import com.seven.movie.player.mvp.ui.widget.PlayerTabView.OnSelectContent;

class HPlayerFragment$2 implements OnSelectContent {
    final /* synthetic */ HPlayerFragment this$0;

    HPlayerFragment$2(HPlayerFragment hPlayerFragment) {
        this.this$0 = hPlayerFragment;
    }

    public void selectVideo() {
        this.this$0.smartRefreshLayout.setVisibility(0);
        this.this$0.vcvCommentView.setVisibility(8);
    }

    public void selectComment(boolean z) {
        this.this$0.smartRefreshLayout.setVisibility(8);
        this.this$0.vcvCommentView.setVisibility(0);
        if (!z) {
            z = this.this$0;
            if (z.videoDetail != null) {
                z = HPlayerFragment.access$000(z);
                int id = this.this$0.videoDetail.getId();
                BasePlayerFragment basePlayerFragment = this.this$0;
                z.loadComment(id, basePlayerFragment.videoCommentId, basePlayerFragment.videoDetail.isAuthor(), this.this$0.videoDetail.getAuthorUserId());
            }
        }
    }
}
