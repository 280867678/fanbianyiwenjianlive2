package com.seven.movie.player.mvp.contract;

import com.jess.arms.mvp.IModel;
import com.jess.arms.mvp.IView;

public interface LongVideoDetailPlayerContract {

    public interface Model extends IModel {
    }

    public interface View extends IView {
        void playInfo(String str);

        void playVideo(String str, int i, String str2, int i2);
    }
}
