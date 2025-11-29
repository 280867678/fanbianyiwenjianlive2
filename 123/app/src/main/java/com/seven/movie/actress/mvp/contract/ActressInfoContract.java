package com.seven.movie.actress.mvp.contract;

import com.jess.arms.mvp.IModel;
import com.jess.arms.mvp.IView;
import com.seven.movie.commonservice.actress.bean.PActress;

/* loaded from: classes7.dex */
public interface ActressInfoContract {

    /* loaded from: classes8.dex */
    public interface Model extends IModel {
    }

    /* loaded from: classes8.dex */
    public interface View extends IView {
        void cancelCollect();

        void collected();

        void showAVIntro(PActress pActress);
    }
}
