package com.one.tomato.mvp.ui.game.presenter;

import com.one.tomato.entity.GameTypeData;
import com.one.tomato.mvp.base.okhttp.ApiDisposableObserver;
import com.one.tomato.mvp.base.okhttp.ResponseThrowable;
import com.one.tomato.mvp.base.presenter.MvpBasePresenter;
import com.one.tomato.mvp.net.ApiImplService;
import com.one.tomato.mvp.ui.game.impl.IGameContact$IGamePresenter;
import com.one.tomato.mvp.ui.game.impl.IGameContact$IGameView;
import com.one.tomato.utils.RxUtils;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GamePresenter.kt */
/* loaded from: classes3.dex */
public final class GamePresenter extends MvpBasePresenter<IGameContact$IGameView> implements IGameContact$IGamePresenter {
    @Override // com.one.tomato.mvp.base.presenter.MvpBasePresenter
    public void onCreate() {
    }

    public void requestGameTypeList(HashMap<String, Object> map) {
        Intrinsics.checkParameterIsNotNull(map, "map");
        ApiImplService.Companion.getApiImplService().requestGameCenterList(map).compose(RxUtils.bindToLifecycler(getLifecycleProvider())).compose(RxUtils.schedulersTransformer()).subscribe(new ApiDisposableObserver<ArrayList<GameTypeData>>() { // from class: com.one.tomato.mvp.ui.game.presenter.GamePresenter$requestGameTypeList$1
            public void onResult(ArrayList<GameTypeData> t) {
                IGameContact$IGameView mView;
                Intrinsics.checkParameterIsNotNull(t, "t");
                mView = GamePresenter.this.getMView();
                if (mView != null) {
                    mView.handlerGameType(t);
                }
            }

            @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
            public void onResultError(ResponseThrowable responseThrowable) {
                IGameContact$IGameView mView;
                mView = GamePresenter.this.getMView();
                if (mView != null) {
                    mView.onError(responseThrowable != null ? responseThrowable.getThrowableMessage() : null);
                }
            }
        });
    }
}
