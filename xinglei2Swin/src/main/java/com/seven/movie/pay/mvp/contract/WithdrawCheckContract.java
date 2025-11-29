package com.seven.movie.pay.mvp.contract;

import com.jess.arms.mvp.IModel;
import com.jess.arms.mvp.IView;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.pay.mvp.model.entity.rep.FindAuditRecordp;
import io.reactivex.Observable;

public interface WithdrawCheckContract {

    public interface Model extends IModel {
        Observable<BaseRep<String>> findAuditDescription();

        Observable<BaseRep<FindAuditRecordp>> findAuditRecord();
    }

    public interface View extends IView {
        void setGridValue(FindAuditRecordp findAuditRecordp);

        void showTitle();
    }
}
