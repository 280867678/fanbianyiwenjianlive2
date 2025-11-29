package com.one.tomato.mvp.ui.game.presenter;

import com.one.tomato.entity.GameSpreadDetail;
import com.one.tomato.mvp.base.okhttp.ApiDisposableObserver;
import com.one.tomato.mvp.base.okhttp.ResponseThrowable;
import com.one.tomato.mvp.base.presenter.MvpBasePresenter;
import com.one.tomato.mvp.net.ApiImplService;
import com.one.tomato.mvp.ui.game.impl.IGameSpreadContact$IGameSpreadPresenter;
import com.one.tomato.mvp.ui.game.impl.IGameSpreadContact$IGameSpreadView;
import com.one.tomato.utils.RxUtils;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GameSpreadPresenter.kt */
/* loaded from: classes3.dex */
public final class GameSpreadPresenter extends MvpBasePresenter<IGameSpreadContact$IGameSpreadView> implements IGameSpreadContact$IGameSpreadPresenter {
    @Override // com.one.tomato.mvp.base.presenter.MvpBasePresenter
    public void onCreate() {
    }

    public void requestCashDetail(int i) {
        ApiImplService.Companion.getApiImplService().requestGameSpreadDetail(i).compose(RxUtils.schedulersTransformer()).subscribe(new ApiDisposableObserver<GameSpreadDetail>() { // from class: com.one.tomato.mvp.ui.game.presenter.GameSpreadPresenter$requestCashDetail$1
            public void onResult(GameSpreadDetail t) {
                IGameSpreadContact$IGameSpreadView mView;
                Intrinsics.checkParameterIsNotNull(t, "t");
                mView = GameSpreadPresenter.this.getMView();
                if (mView != null) {
                    mView.handleCashDetail(t);
                }
            }

            @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
            public void onResultError(ResponseThrowable responseThrowable) {
                IGameSpreadContact$IGameSpreadView mView;
                mView = GameSpreadPresenter.this.getMView();
                if (mView != null) {
                    mView.onError(responseThrowable != null ? responseThrowable.getThrowableMessage() : null);
                }
            }
        });
    }
}
