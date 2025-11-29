package com.one.tomato.utils;

import com.one.tomato.entity.GameDaShengWebapp;
import com.one.tomato.mvp.base.okhttp.ApiDisposableObserver;
import com.one.tomato.mvp.base.okhttp.ResponseThrowable;
import com.one.tomato.utils.GameUtils;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GameUtils.kt */
public final class GameUtils$requestGameResponse$2 extends ApiDisposableObserver<GameDaShengWebapp> {
    final /* synthetic */ GameUtils.RequestGameResponseListener $gameTokenListener;

    GameUtils$requestGameResponse$2(GameUtils.RequestGameResponseListener requestGameResponseListener) {
        this.$gameTokenListener = requestGameResponseListener;
    }

    public void onResult(GameDaShengWebapp gameDaShengWebapp) {
        Intrinsics.checkParameterIsNotNull(gameDaShengWebapp, "gameDaShengWebapp");
        this.$gameTokenListener.requestGameDaShengWebapp(gameDaShengWebapp);
    }

    @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
    public void onResultError(ResponseThrowable responseThrowable) {
        Intrinsics.checkParameterIsNotNull(responseThrowable, "e");
        LogUtil.m2058e("点击游戏获取内容失败");
        this.$gameTokenListener.requestFail();
    }
}
