package com.seven.movie.agent.mvp.contract;

import com.jess.arms.mvp.IModel;
import com.jess.arms.mvp.IView;
import com.seven.movie.commonservice.cache.entity.SessionNotice;
import com.seven.movie.commonservice.wallet.bean.GameCenterp;
import com.seven.movie.commonservice.wallet.bean.Gamep;
import java.util.List;

/* loaded from: classes8.dex */
public interface GameCenterNewContract {

    /* loaded from: classes9.dex */
    public interface Model extends IModel {
    }

    /* loaded from: classes9.dex */
    public interface View extends IView {
        void addHistory();

        void clearWebviewData();

        void destoryWebview();

        void hideNewLoading();

        void loadWebView(String str, String str2, int i);

        void setBottomGameHeight(int i);

        void setGameData(List<GameCenterp> list);

        void setGameDetailData(List<Gamep> list);

        void setGamep(Gamep gamep);

        void showGameError();

        void showGameSuccess();

        void showNewLoading();

        void showTopNotice(List<SessionNotice> list);
    }
}
