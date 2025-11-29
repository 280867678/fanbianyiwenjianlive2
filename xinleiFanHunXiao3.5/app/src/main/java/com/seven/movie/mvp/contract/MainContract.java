package com.seven.movie.mvp.contract;

import com.jess.arms.mvp.IModel;
import com.jess.arms.mvp.IView;
import com.seven.movie.commonservice.p069ad.bean.PBootADs;
import com.seven.movie.player.mvp.p099ui.widget.player.UpPlayerVideoView;

/* loaded from: classes14.dex */
public interface MainContract {

    /* loaded from: classes14.dex */
    public interface Model extends IModel {
    }

    /* loaded from: classes.dex */
    public interface View extends IView {
        void addVideo2FullScreen(UpPlayerVideoView upPlayerVideoView);

        void backViewToListView(UpPlayerVideoView upPlayerVideoView);

        void initViewBeforeOnResume();

        void setOrientationMode(boolean z);

        void showBottomNavigation(boolean z);

        void showFloatADView(PBootADs pBootADs);

        void showFloatAd(boolean z);

        void showGameCenterVipSign(boolean z);

        void showHomeAd(boolean z);

        void showHomeAdView(PBootADs pBootADs);

        void showNewPage();

        void showPageForIndexId(int i);

        void showPageForMenuId(int i);

        void showPopNotice();

        void showRedPoint(boolean z);
    }
}
