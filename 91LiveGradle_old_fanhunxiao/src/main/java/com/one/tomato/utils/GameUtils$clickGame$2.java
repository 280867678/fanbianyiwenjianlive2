package com.one.tomato.utils;

import android.content.Context;
import android.text.TextUtils;
import com.one.tomato.dialog.LoadingDialog;
import com.one.tomato.entity.GameBGLoginBean;
import com.one.tomato.entity.RechargeExGame;
import com.one.tomato.entity.p079db.SubGamesBean;
import com.one.tomato.mvp.base.okhttp.ApiDisposableObserver;
import com.one.tomato.mvp.base.okhttp.ResponseThrowable;
import com.one.tomato.mvp.p080ui.game.view.GameWebActivity;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GameUtils.kt */
public final class GameUtils$clickGame$2 extends ApiDisposableObserver<GameBGLoginBean> {
    final /* synthetic */ Context $context;
    final /* synthetic */ SubGamesBean $gamesBean;

    GameUtils$clickGame$2(Context context, SubGamesBean subGamesBean) {
        this.$context = context;
        this.$gamesBean = subGamesBean;
    }

    public void onResult(GameBGLoginBean gameBGLoginBean) {
        GameUtils gameUtils = GameUtils.INSTANCE;
        LoadingDialog loadingDialog = GameUtils.loadingDialog;
        if (loadingDialog != null) {
            loadingDialog.dismiss();
        }
        if (!TextUtils.isEmpty(gameBGLoginBean != null ? gameBGLoginBean.getUrl() : null)) {
            GameWebActivity.Companion companion = GameWebActivity.Companion;
            Context context = this.$context;
            RechargeExGame rechargeExGame = new RechargeExGame(this.$gamesBean.getAdBrandId(), this.$gamesBean.getAdBrandName(), 0.0d);
            String url = gameBGLoginBean != null ? gameBGLoginBean.getUrl() : null;
            if (url != null) {
                boolean z = true;
                if (this.$gamesBean.getAdGameDirection() != 1) {
                    z = false;
                }
                companion.startActivity(context, rechargeExGame, url, z);
                return;
            }
            Intrinsics.throwNpe();
            throw null;
        }
    }

    @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
    public void onResultError(ResponseThrowable responseThrowable) {
        GameUtils gameUtils = GameUtils.INSTANCE;
        LoadingDialog loadingDialog = GameUtils.loadingDialog;
        if (loadingDialog != null) {
            loadingDialog.dismiss();
        }
    }
}
