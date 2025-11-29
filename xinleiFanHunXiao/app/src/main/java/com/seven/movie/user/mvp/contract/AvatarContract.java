package com.seven.movie.user.mvp.contract;

import com.jess.arms.mvp.IModel;
import com.seven.movie.common.mvp.IPageView;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.user.bean.Avatarp;
import io.reactivex.Observable;
import java.util.List;

/* loaded from: classes5.dex */
public interface AvatarContract {

    /* loaded from: classes6.dex */
    public interface Model extends IModel {
        Observable<BaseRep<List<Avatarp>>> queryUserAvatar();

        Observable<BaseRep> setUserAvatar(Object obj);
    }

    /* loaded from: classes6.dex */
    public interface View extends IPageView {
        void setData();

        void setRightEnable(boolean z);
    }
}
