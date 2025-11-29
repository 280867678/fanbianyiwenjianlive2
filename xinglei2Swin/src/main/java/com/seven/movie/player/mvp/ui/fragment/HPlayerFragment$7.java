package com.seven.movie.player.mvp.ui.fragment;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseQuickAdapter$OnItemClickListener;
import com.seven.movie.player.presenter.HPlayerNewPresenter;

class HPlayerFragment$7 implements BaseQuickAdapter$OnItemClickListener {
    final /* synthetic */ HPlayerFragment this$0;

    HPlayerFragment$7(HPlayerFragment hPlayerFragment) {
        this.this$0 = hPlayerFragment;
    }

    public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        baseQuickAdapter = this.this$0;
        baseQuickAdapter.previewDialog.show(i, ((HPlayerNewPresenter) HPlayerFragment.access$600(baseQuickAdapter)).isCanPlay());
    }
}
