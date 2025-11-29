package com.seven.movie.user.mvp.contract;

import com.jess.arms.mvp.IModel;
import com.jess.arms.mvp.IView;
import com.seven.movie.commonservice.api.BaseRep;
import io.reactivex.Observable;

/* loaded from: classes6.dex */
public interface ModifyNickNameContract {

    /* loaded from: classes6.dex */
    public interface Model extends IModel {
        Observable<BaseRep> setUserNickname(String str);
    }

    /* loaded from: classes6.dex */
    public interface View extends IView {
        void modifyNicknameSuccess(String str);
    }
}
