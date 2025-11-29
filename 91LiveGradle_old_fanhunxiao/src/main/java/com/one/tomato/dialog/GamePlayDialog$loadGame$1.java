package com.one.tomato.dialog;

import android.webkit.WebView;
import com.one.tomato.R$id;
import com.one.tomato.entity.GameBingBingToken;
import com.one.tomato.entity.GameDaShengH5;
import com.one.tomato.entity.GameDaShengWebapp;
import com.one.tomato.entity.p079db.SubGamesBean;
import com.one.tomato.utils.DBUtil;
import com.one.tomato.utils.GameUtils;
import com.one.tomato.utils.LogUtil;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GamePlayDialog.kt */
public final class GamePlayDialog$loadGame$1 implements GameUtils.RequestGameResponseListener {
    final /* synthetic */ SubGamesBean $gamesBean;
    final /* synthetic */ GamePlayDialog this$0;

    @Override // com.one.tomato.utils.GameUtils.RequestGameResponseListener
    public void requestFail() {
    }

    @Override // com.one.tomato.utils.GameUtils.RequestGameResponseListener
    public void requestGameDaShengWebapp(GameDaShengWebapp gameDaShengWebapp) {
        Intrinsics.checkParameterIsNotNull(gameDaShengWebapp, "gameDaShengWebapp");
    }

    GamePlayDialog$loadGame$1(GamePlayDialog gamePlayDialog, SubGamesBean subGamesBean) {
        this.this$0 = gamePlayDialog;
        this.$gamesBean = subGamesBean;
    }

    @Override // com.one.tomato.utils.GameUtils.RequestGameResponseListener
    public void requestGameBingBingToken(GameBingBingToken gameBingBingToken) {
        Intrinsics.checkParameterIsNotNull(gameBingBingToken, "gameBingBingToken");
        GamePlayDialog.access$setCurGameBean$p(this.this$0, this.$gamesBean);
        String str = this.$gamesBean.getAdLink() + "/?" + "game_id=" + this.$gamesBean.getAdGameId() + "&appid=" + gameBingBingToken.gameChannel + "&platform=" + gameBingBingToken.platformId + "&account=" + String.valueOf(DBUtil.getMemberId()) + "&token=" + gameBingBingToken.token + "&tourist=0";
        LogUtil.m2060i("bingbing游戏Dialog,打开游戏的url：" + str);
        WebView webView = (WebView) this.this$0.findViewById(R$id.web_view);
        if (webView != null) {
            webView.loadUrl(str);
        }
    }

    @Override // com.one.tomato.utils.GameUtils.RequestGameResponseListener
    public void requestGameDaShengH5(GameDaShengH5 gameDaShengH5) {
        Intrinsics.checkParameterIsNotNull(gameDaShengH5, "gameDaShengH5");
        String str = gameDaShengH5.url;
        LogUtil.m2060i("dasheng游戏Dialog,打开游戏的url：" + str);
        WebView webView = (WebView) this.this$0.findViewById(R$id.web_view);
        if (webView != null) {
            webView.loadUrl(str);
        }
    }
}
