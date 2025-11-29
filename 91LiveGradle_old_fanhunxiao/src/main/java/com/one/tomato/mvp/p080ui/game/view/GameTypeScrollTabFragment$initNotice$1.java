package com.one.tomato.mvp.p080ui.game.view;

import com.one.tomato.entity.p079db.GameRegisterUserBean;
import com.one.tomato.mvp.base.okhttp.ApiDisposableObserver;
import com.one.tomato.mvp.base.okhttp.ResponseThrowable;
import com.one.tomato.utils.DBUtil;
import com.one.tomato.utils.LogUtil;
import java.util.ArrayList;

/* renamed from: com.one.tomato.mvp.ui.game.view.GameTypeScrollTabFragment$initNotice$1 */
/* compiled from: GameTypeScrollTabFragment.kt */
public final class GameTypeScrollTabFragment$initNotice$1 extends ApiDisposableObserver<GameRegisterUserBean> {
    final /* synthetic */ GameRegisterUserBean $gameRegisterBean;
    final /* synthetic */ GameTypeScrollTabFragment this$0;

    GameTypeScrollTabFragment$initNotice$1(GameTypeScrollTabFragment gameTypeScrollTabFragment, GameRegisterUserBean gameRegisterUserBean) {
        this.this$0 = gameTypeScrollTabFragment;
        this.$gameRegisterBean = gameRegisterUserBean;
    }

    public void onResult(GameRegisterUserBean gameRegisterUserBean) {
        if (gameRegisterUserBean != null) {
            ArrayList<String> memberNames = gameRegisterUserBean.getMemberNames();
            boolean z = false;
            if (!(memberNames == null || memberNames.isEmpty())) {
                GameTypeScrollTabFragment.access$getGameRegisterUserBean$p(this.this$0).addAll(memberNames);
                GameRegisterUserBean gameRegisterUserBean2 = this.$gameRegisterBean;
                ArrayList<String> memberNames2 = gameRegisterUserBean2 != null ? gameRegisterUserBean2.getMemberNames() : null;
                if (memberNames2 == null || memberNames2.isEmpty()) {
                    z = true;
                }
                if (z) {
                    GameTypeScrollTabFragment.access$startScrollNotice(this.this$0);
                }
                DBUtil.saveGameRegisterBean(gameRegisterUserBean);
            }
        }
    }

    @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
    public void onResultError(ResponseThrowable responseThrowable) {
        LogUtil.m2056d(":");
    }
}
