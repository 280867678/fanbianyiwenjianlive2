package com.seven.movie.user.mvp.contract;

import com.jess.arms.mvp.IModel;
import com.jess.arms.mvp.IView;

/* loaded from: classes6.dex */
public interface MessageContract {

    /* loaded from: classes6.dex */
    public interface Model extends IModel {
    }

    /* loaded from: classes6.dex */
    public interface View extends IView {
        void showAmoiveRedPoint(boolean z);

        void showCommentRedPoint(int i);

        void showFansRedPoint(boolean z);

        void showFeedbackRedPoint(boolean z);

        void showLikeRedPoint(boolean z);

        void showRewardRedPoint(boolean z);

        void showSysRedPoint(boolean z);

        void showUserReaPoint(boolean z);
    }
}
