package com.seven.movie.actress.mvp.contract;

import com.jess.arms.mvp.IView;
import com.seven.movie.commonservice.actress.bean.PActress;

public interface ActressInfoContract$View extends IView {
    void cancelCollect();

    void collected();

    void showAVIntro(PActress pActress);
}
