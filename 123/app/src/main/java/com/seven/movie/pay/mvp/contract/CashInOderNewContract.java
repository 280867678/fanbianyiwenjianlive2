package com.seven.movie.pay.mvp.contract;

import com.jess.arms.mvp.IModel;
import com.jess.arms.mvp.IView;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.pay.bean.rep.AccountDetailp;
import com.seven.movie.commonservice.pay.bean.req.AccountRecordq;
import com.seven.movie.pay.mvp.model.entity.req.MultiTypePayData;
import io.reactivex.Observable;
import java.util.List;

/* loaded from: classes2.dex */
public interface CashInOderNewContract {

    /* loaded from: classes2.dex */
    public interface Model extends IModel {
        Observable<BaseRep<List<AccountDetailp>>> findExchangeRecord(BasePageReq<AccountRecordq> basePageReq);
    }

    /* loaded from: classes2.dex */
    public interface View extends IView {
        void addData(List<MultiTypePayData> list);

        void clearData();

        void finishLoadMore();

        void finishRefresh();

        int getDataSize();

        boolean isExistMonth(int i);

        void setBalance(String str);

        void setData(List<MultiTypePayData> list);

        void setEmpty();

        void setError();

        void setFilterText(String str);

        void setInfo(String str);

        void setLoading();

        void setNoMore();

        void setTime(String str);

        void setUnUseIncome(String str);
    }
}
