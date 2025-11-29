package com.seven.movie.pay.mvp.contract;

import com.jess.arms.mvp.IModel;
import com.seven.movie.common.mvp.IPageView;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.pay.mvp.model.entity.rep.PrivilegeIntro;
import io.reactivex.Observable;
import java.util.List;

/* loaded from: classes2.dex */
public interface PrivilegeIntroContract {

    /* loaded from: classes2.dex */
    public interface Model extends IModel {
        Observable<BaseRep<List<PrivilegeIntro>>> getVipAuthList();
    }

    /* loaded from: classes2.dex */
    public interface View extends IPageView {
    }
}
