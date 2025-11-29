package com.seven.movie.pay.mvp.contract;

import com.jess.arms.mvp.IModel;
import com.jess.arms.mvp.IView;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.pay.mvp.model.entity.rep.FindAuditRecordp;
import io.reactivex.Observable;

/* loaded from: classes2.dex */
public interface WithdrawCheckContract {

    /* loaded from: classes2.dex */
    public interface Model extends IModel {
        Observable<BaseRep<String>> findAuditDescription();

        Observable<BaseRep<FindAuditRecordp>> findAuditRecord();
    }

    /* loaded from: classes2.dex */
    public interface View extends IView {
        void setGridValue(FindAuditRecordp findAuditRecordp);

        void showTitle();
    }
}
