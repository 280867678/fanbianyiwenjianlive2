package com.seven.movie.user.mvp.contract;

import android.widget.ImageView;
import androidx.core.widget.NestedScrollView;
import com.jess.arms.mvp.IModel;
import com.seven.movie.commonres.entity.MyListBean;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.lvideo.bean.UpUserStat;
import com.seven.movie.user.mvp.model.IMyView;
import com.seven.movie.user.widget.UseSettingView;
import java.util.List;

/* loaded from: classes5.dex */
public interface MyNewContract {

    /* loaded from: classes6.dex */
    public interface Model extends IModel {
    }

    /* loaded from: classes.dex */
    public interface View extends IMyView {
        ImageView getMessageView();

        NestedScrollView getNestedScrollView();

        UseSettingView getSettingView();

        void setAvatarUrl(SessionUser sessionUser);

        void setData(List<MyListBean> list);

        void setGameData(List<MyListBean> list);

        void setHeadAlpha(float f);

        void setHeadBackgroundColor(int i);

        void setStatusBar();

        void setUpUserInfo(UpUserStat upUserStat);

        void showChatRed(int i);

        void showData();

        void showFeedBackRed(int i);

        void showGameView(boolean z);

        void showLine(boolean z);

        void showPersonalView(boolean z);

        void showPromotionIncome();

        void showTitle(boolean z);

        void showYellowStateBg(int i);

        void showYellowStateSettingView(boolean z);
    }
}
