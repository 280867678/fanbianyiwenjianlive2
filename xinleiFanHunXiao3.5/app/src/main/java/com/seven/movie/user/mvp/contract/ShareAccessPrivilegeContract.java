package com.seven.movie.user.mvp.contract;

import com.jess.arms.mvp.IModel;
import com.jess.arms.mvp.IView;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.wallet.bean.Sharep;
import io.reactivex.Observable;

/* loaded from: classes6.dex */
public interface ShareAccessPrivilegeContract {

    /* loaded from: classes6.dex */
    public interface Model extends IModel {
        Observable<BaseRep<Sharep>> queryShareAddr(String str);
    }

    /* loaded from: classes6.dex */
    public interface View extends IView {
        void shareUrl(String str, int i);
    }
}
