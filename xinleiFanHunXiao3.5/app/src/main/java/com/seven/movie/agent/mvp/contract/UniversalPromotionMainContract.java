package com.seven.movie.agent.mvp.contract;

import com.jess.arms.mvp.IModel;
import com.jess.arms.mvp.IView;
import com.seven.movie.agent.mvp.model.req.MultiTypeData;
import java.util.List;

/* loaded from: classes9.dex */
public interface UniversalPromotionMainContract {

    /* loaded from: classes9.dex */
    public interface Model extends IModel {
    }

    /* loaded from: classes.dex */
    public interface View extends IView {
        void onLeftOnclickEvent();

        void setAgentDoc();

        void setDayMoney(String str);

        void setGameDatas(List<MultiTypeData> list);

        void setMarquee(List<String> list);

        void setTotalMoney(String str);

        void setTotalNum(int i);

        void showBackBtn(boolean z);

        void showMarqueeView(boolean z);
    }
}
