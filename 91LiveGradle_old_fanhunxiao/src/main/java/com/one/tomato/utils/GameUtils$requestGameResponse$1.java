package com.one.tomato.utils;

import com.one.tomato.entity.GameBingBingToken;
import com.one.tomato.mvp.base.okhttp.ApiDisposableObserver;
import com.one.tomato.mvp.base.okhttp.ResponseThrowable;
import com.one.tomato.utils.GameUtils;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GameUtils.kt */
public final class GameUtils$requestGameResponse$1 extends ApiDisposableObserver<GameBingBingToken> {
    final /* synthetic */ GameUtils.RequestGameResponseListener $gameTokenListener;

    GameUtils$requestGameResponse$1(GameUtils.RequestGameResponseListener requestGameResponseListener) {
        this.$gameTokenListener = requestGameResponseListener;
    }

    public void onResult(GameBingBingToken gameBingBingToken) {
        Intrinsics.checkParameterIsNotNull(gameBingBingToken, "gameBingBingToken");
        this.$gameTokenListener.requestGameBingBingToken(gameBingBingToken);
    }

    @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
    public void onResultError(ResponseThrowable responseThrowable) {
        Intrinsics.checkParameterIsNotNull(responseThrowable, "e");
        LogUtil.m2058e("点击游戏获取内容失败");
        this.$gameTokenListener.requestFail();
    }
}
