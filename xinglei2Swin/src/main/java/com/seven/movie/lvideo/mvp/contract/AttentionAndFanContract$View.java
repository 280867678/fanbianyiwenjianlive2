package com.seven.movie.lvideo.mvp.contract;

import com.jess.arms.mvp.IView;
import com.seven.movie.commonservice.lvideo.bean.UpUserStat;

public interface AttentionAndFanContract$View extends IView {
    void initTittle(UpUserStat upUserStat);

    void setSelect(int i);
}
