package com.seven.movie.user.mvp.contract;

import android.app.Activity;
import com.jess.arms.mvp.IModel;
import com.jess.arms.mvp.IView;
import com.seven.movie.commonres.entity.Loginp;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.user.bean.UserInfop;
import io.reactivex.Observable;

/* loaded from: classes5.dex */
public interface ClearCacheContract {

    /* loaded from: classes6.dex */
    public interface Model extends IModel {
        Observable<BaseRep<Loginp>> getLogout();

        Observable<BaseRep<UserInfop>> getUserInfo();
    }

    /* loaded from: classes6.dex */
    public interface View extends IView {
        void closeApp();

        Activity getActivity();

        void initSettingRed();

        void setForceUpdate(boolean z);

        void setIdentifySwitch(boolean z);

        void setLineText(String str);

        void setQualityText(String str);

        void setResolutionText(String str);

        void setUserAutoClear(boolean z);

        void setUserBuyTips(boolean z);

        void setUserBuyTipsClick();

        void setUserSettingCacheText(String str);

        void setWifiWatch(boolean z);

        void setYellowStateSwitch(boolean z);

        void showRedPoint(boolean z);

        void showSubmitBtn(boolean z);
    }
}
