package com.seven.movie.home.mvp.contract;

import com.jess.arms.mvp.IView;
import com.seven.movie.commondata.entity.rep.PlateColumn;
import com.seven.movie.commonservice.cache.entity.SessionNotice;
import java.util.List;

public interface HomeContract$View extends IView {
    void initTabView(List<PlateColumn> list);

    void resetFragment(List<PlateColumn> list);

    void setCurrentItem(int i);

    void showColumn(int i);

    void showGameModel(boolean z);

    void showNewData(boolean z);

    void showSecondPage();

    void showTopNotice(List<SessionNotice> list);
}
