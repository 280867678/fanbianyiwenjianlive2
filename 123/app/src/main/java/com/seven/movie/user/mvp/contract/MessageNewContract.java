package com.seven.movie.user.mvp.contract;

import com.jess.arms.mvp.IModel;
import com.jess.arms.mvp.IView;

/* loaded from: classes5.dex */
public interface MessageNewContract {

    /* loaded from: classes6.dex */
    public interface Model extends IModel {
    }

    /* loaded from: classes6.dex */
    public interface View extends IView {
        void feedBackRequest();

        void showFeedBackMessagePoint(boolean z);

        void showSystemMessagePoint(boolean z);

        void showUserMessagePoint(boolean z);

        void systemMessageRequest();

        void updateRightTitle(String str);
    }
}
