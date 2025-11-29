package com.one.tomato.utils;

import com.one.tomato.entity.GameDaShengH5;
import com.one.tomato.mvp.base.okhttp.ApiDisposableObserver;
import com.one.tomato.mvp.base.okhttp.ResponseThrowable;
import com.one.tomato.utils.GameUtils;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GameUtils.kt */
public final class GameUtils$requestGameResponse$3 extends ApiDisposableObserver<GameDaShengH5> {
    final /* synthetic */ GameUtils.RequestGameResponseListener $gameTokenListener;

    GameUtils$requestGameResponse$3(GameUtils.RequestGameResponseListener requestGameResponseListener) {
        this.$gameTokenListener = requestGameResponseListener;
    }

    public void onResult(GameDaShengH5 gameDaShengH5) {
        Intrinsics.checkParameterIsNotNull(gameDaShengH5, "gameDaShengH5");
        this.$gameTokenListener.requestGameDaShengH5(gameDaShengH5);
    }

    @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
    public void onResultError(ResponseThrowable responseThrowable) {
        Intrinsics.checkParameterIsNotNull(responseThrowable, "e");
        LogUtil.m2058e("点击游戏获取内容失败");
        this.$gameTokenListener.requestFail();
    }
}
