package com.seven.movie.game.mvp.presenter;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseQuickAdapter$OnItemClickListener;
import com.chad.library.adapter.base.BaseViewHolder;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.common.NetModelCallback.-CC;
import com.seven.movie.commonservice.wallet.bean.GameLoginp;
import com.seven.movie.commonservice.wallet.bean.Gamep;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u000128\u0010\u0002\u001a4\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00060\u0006 \u0005*\u000f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u0003¨\u0006\u00010\u0003¨\u0006\u00012\u000e\u0010\u0007\u001a\n \u0005*\u0004\u0018\u00010\b0\b2\u0006\u0010\t\u001a\u00020\nH\n¢\u0006\u0002\b\u000b"}, d2 = {"<anonymous>", "", "<anonymous parameter 0>", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "", "kotlin.jvm.PlatformType", "Lcom/chad/library/adapter/base/BaseViewHolder;", "<anonymous parameter 1>", "Landroid/view/View;", "position", "", "onItemClick"}, k = 3, mv = {1, 4, 0})
final class GameCenterSecondBigPicListPresenter$providerAdapter$1 implements BaseQuickAdapter$OnItemClickListener {
    final /* synthetic */ GameCenterSecondBigPicListPresenter this$0;

    GameCenterSecondBigPicListPresenter$providerAdapter$1(GameCenterSecondBigPicListPresenter gameCenterSecondBigPicListPresenter) {
        this.this$0 = gameCenterSecondBigPicListPresenter;
    }

    public final void onItemClick(BaseQuickAdapter<Object, BaseViewHolder> baseQuickAdapter, View view, int i) {
        baseQuickAdapter = this.this$0;
        baseQuickAdapter.gamep = (Gamep) GameCenterSecondBigPicListPresenter.access$getGameCenterBigPicAdapter$p(baseQuickAdapter).getData().get(i);
        baseQuickAdapter = this.this$0.gameBizService;
        view = this.this$0.composeNoLoading();
        Intrinsics.checkNotNullExpressionValue(view, "composeNoLoading<GameLoginp>()");
        i = new NetModelCallback<GameLoginp>() {
            public /* synthetic */ void onError(Throwable th) {
                -CC.$default$onError(this, th);
            }

            public void onFail(@Nullable String str) {
            }

            public void onSuccess(@Nullable GameLoginp gameLoginp) {
                this.this$0.isLoginGame = true;
            }
        };
        Gamep access$getGamep$p = this.this$0.gamep;
        if (access$getGamep$p == null) {
            access$getGamep$p = new Gamep();
        }
        baseQuickAdapter.gameLogin(view, i, access$getGamep$p);
    }
}
