package com.one.tomato.mvp.p080ui.game.presenter;

import com.one.tomato.entity.GameTypeData;
import com.one.tomato.mvp.base.okhttp.ApiDisposableObserver;
import com.one.tomato.mvp.base.okhttp.ResponseThrowable;
import com.one.tomato.mvp.p080ui.game.impl.IGameContact$IGameView;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.one.tomato.mvp.ui.game.presenter.GamePresenter$requestGameTypeList$1 */
/* compiled from: GamePresenter.kt */
public final class GamePresenter$requestGameTypeList$1 extends ApiDisposableObserver<ArrayList<GameTypeData>> {
    final /* synthetic */ GamePresenter this$0;

    /* JADX WARN: Incorrect args count in method signature: ()V */
    GamePresenter$requestGameTypeList$1(GamePresenter gamePresenter) {
        this.this$0 = gamePresenter;
    }

    public void onResult(ArrayList<GameTypeData> arrayList) {
        Intrinsics.checkParameterIsNotNull(arrayList, "t");
        IGameContact$IGameView access$getMView$p = GamePresenter.access$getMView$p(this.this$0);
        if (access$getMView$p != null) {
            access$getMView$p.handlerGameType(arrayList);
        }
    }

    @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
    public void onResultError(ResponseThrowable responseThrowable) {
        IGameContact$IGameView access$getMView$p = GamePresenter.access$getMView$p(this.this$0);
        if (access$getMView$p != null) {
            access$getMView$p.onError(responseThrowable != null ? responseThrowable.getThrowableMessage() : null);
        }
    }
}
