package com.seven.movie.user.mvp.contract;

import com.jess.arms.mvp.IModel;
import com.jess.arms.mvp.IView;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.user.bean.UserInfop;
import com.seven.movie.commonservice.wallet.bean.Sharep;
import com.seven.movie.user.mvp.model.entity.rep.EveryDayTaskp;
import com.seven.movie.user.mvp.model.entity.rep.FunctionInfoTaskp;
import com.seven.movie.user.mvp.model.entity.rep.FunctionInfop;
import io.reactivex.Observable;
import java.util.List;

/* loaded from: classes6.dex */
public interface PromotionShareContract {

    /* loaded from: classes6.dex */
    public interface Model extends IModel {
        Observable<BaseRep<List<EveryDayTaskp>>> getEveryDayTaskInfo();

        Observable<BaseRep<FunctionInfoTaskp>> getFunctionInfo();

        Observable<BaseRep<UserInfop>> getUserInfo();

        Observable<BaseRep<Sharep>> queryShareAddr(String str);
    }

    /* loaded from: classes6.dex */
    public interface View extends IView {
        void refreshData();

        void setData(List<FunctionInfop> list);

        void setPercent(int i, int i2);

        void setTaskData(List<EveryDayTaskp> list);

        void shareUrl(String str);
    }
}
