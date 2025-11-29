package com.seven.movie.user.mvp.contract;

import com.jess.arms.mvp.IModel;
import com.jess.arms.mvp.IView;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.user.mvp.model.entity.rep.Redemptionp;
import io.reactivex.Observable;

/* loaded from: classes6.dex */
public interface RedemptionCodeContract {

    /* loaded from: classes6.dex */
    public interface Model extends IModel {
        Observable<BaseRep<Redemptionp>> setRedemptionInfo(String str);
    }

    /* loaded from: classes6.dex */
    public interface View extends IView {
        void initIsLogin();

        void setShowType(int i);

        void success(Redemptionp redemptionp);
    }
}
