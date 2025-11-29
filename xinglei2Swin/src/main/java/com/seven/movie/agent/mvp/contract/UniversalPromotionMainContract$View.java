package com.seven.movie.agent.mvp.contract;

import com.jess.arms.mvp.IView;
import com.seven.movie.agent.mvp.model.req.MultiTypeData;
import java.util.List;

public interface UniversalPromotionMainContract$View extends IView {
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
