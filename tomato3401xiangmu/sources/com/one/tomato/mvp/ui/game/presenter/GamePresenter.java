package com.one.tomato.mvp.ui.game.presenter;

import android.support.v7.widget.RecyclerView;
import com.one.tomato.entity.db.GameTypeData;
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
    private int index = -1;
    private boolean mShouldScroll;

    @Override // com.one.tomato.mvp.base.presenter.MvpBasePresenter
    public void onCreate() {
    }

    public final boolean getMShouldScroll() {
        return this.mShouldScroll;
    }

    public final void setMShouldScroll(boolean z) {
        this.mShouldScroll = z;
    }

    public final int getIndex() {
        return this.index;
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

    public final void smoothMoveToPosition(RecyclerView mRecyclerView, int i) {
        Intrinsics.checkParameterIsNotNull(mRecyclerView, "mRecyclerView");
        this.index = i;
        int childLayoutPosition = mRecyclerView.getChildLayoutPosition(mRecyclerView.getChildAt(0));
        int childLayoutPosition2 = mRecyclerView.getChildLayoutPosition(mRecyclerView.getChildAt(mRecyclerView.getChildCount() - 1));
        if (i < childLayoutPosition) {
            mRecyclerView.smoothScrollToPosition(i);
        } else if (i <= childLayoutPosition2) {
            int i2 = i - childLayoutPosition;
            if (i2 >= 0 && i2 < mRecyclerView.getChildCount()) {
                mRecyclerView.smoothScrollBy(0, mRecyclerView.getChildAt(i2).getTop());
            }
        } else {
            mRecyclerView.smoothScrollToPosition(i);
            this.mShouldScroll = true;
        }
    }
}
