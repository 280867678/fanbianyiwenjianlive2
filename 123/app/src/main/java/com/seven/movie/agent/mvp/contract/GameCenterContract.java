package com.seven.movie.agent.mvp.contract;

import com.jess.arms.mvp.IModel;
import com.jess.arms.mvp.IView;
import com.seven.movie.commonservice.wallet.bean.GameCenterp;
import java.util.List;

/* loaded from: classes8.dex */
public interface GameCenterContract {

    /* loaded from: classes9.dex */
    public interface Model extends IModel {
    }

    /* loaded from: classes9.dex */
    public interface View extends IView {
        void setCenterData(List<GameCenterp> list);

        void setTitleData(List<GameCenterp> list);
    }
}
