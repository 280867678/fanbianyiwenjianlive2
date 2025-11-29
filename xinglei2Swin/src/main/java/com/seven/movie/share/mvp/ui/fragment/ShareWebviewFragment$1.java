package com.seven.movie.share.mvp.ui.fragment;

import android.view.View;
import com.common.use.delayclick.HOnClickListener;
import com.seven.movie.share.mvp.presenter.ShareWebviewPresenter;

class ShareWebviewFragment$1 extends HOnClickListener {
    final /* synthetic */ ShareWebviewFragment this$0;

    ShareWebviewFragment$1(ShareWebviewFragment shareWebviewFragment, int i) {
        this.this$0 = shareWebviewFragment;
        super(i);
    }

    public void onMultiClick(View view) {
        ((ShareWebviewPresenter) ShareWebviewFragment.access$000(this.this$0)).queryShareAddr(this.this$0.getWebviewUrl());
    }
}
