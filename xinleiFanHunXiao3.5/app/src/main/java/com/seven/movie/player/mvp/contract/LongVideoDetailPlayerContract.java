package com.seven.movie.player.mvp.contract;

import com.jess.arms.mvp.IModel;
import com.jess.arms.mvp.IView;

/* loaded from: classes3.dex */
public interface LongVideoDetailPlayerContract {

    /* loaded from: classes3.dex */
    public interface Model extends IModel {
    }

    /* loaded from: classes3.dex */
    public interface View extends IView {
        void playInfo(String str);

        void playVideo(String str, int i, String str2, int i2);
    }
}
