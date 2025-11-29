package com.seven.movie.game.mvp.presenter;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseQuickAdapter$OnItemChildClickListener;
import com.chad.library.adapter.base.BaseViewHolder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u000128\u0010\u0002\u001a4\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00060\u0006 \u0005*\u000f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u0003¨\u0006\u00010\u0003¨\u0006\u00012\u000e\u0010\u0007\u001a\n \u0005*\u0004\u0018\u00010\b0\b2\u0006\u0010\t\u001a\u00020\nH\n¢\u0006\u0002\b\u000b"}, d2 = {"<anonymous>", "", "baseQuickAdapter", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "", "kotlin.jvm.PlatformType", "Lcom/chad/library/adapter/base/BaseViewHolder;", "view", "Landroid/view/View;", "i", "", "onItemChildClick"}, k = 3, mv = {1, 4, 0})
final class GameCenterSecondSmallPicListPresenter$providerAdapter$1 implements BaseQuickAdapter$OnItemChildClickListener {
    final /* synthetic */ GameCenterSecondSmallPicListPresenter this$0;

    GameCenterSecondSmallPicListPresenter$providerAdapter$1(GameCenterSecondSmallPicListPresenter gameCenterSecondSmallPicListPresenter) {
        this.this$0 = gameCenterSecondSmallPicListPresenter;
    }

    public final void onItemChildClick(BaseQuickAdapter<Object, BaseViewHolder> baseQuickAdapter, View view, int i) {
        GameCenterSecondSmallPicListPresenter gameCenterSecondSmallPicListPresenter = this.this$0;
        Intrinsics.checkNotNullExpressionValue(baseQuickAdapter, "baseQuickAdapter");
        Intrinsics.checkNotNullExpressionValue(view, "view");
        GameCenterSecondSmallPicListPresenter.access$onClickView(gameCenterSecondSmallPicListPresenter, baseQuickAdapter, view, i);
    }
}
