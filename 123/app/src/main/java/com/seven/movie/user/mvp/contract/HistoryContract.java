package com.seven.movie.user.mvp.contract;

import com.jess.arms.mvp.IModel;
import com.seven.movie.common.mvp.IPageView;
import com.seven.movie.common.view.HEditListView;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.content.bean.PVideoPage;
import io.reactivex.Observable;
import java.util.List;

/* loaded from: classes5.dex */
public interface HistoryContract {

    /* loaded from: classes6.dex */
    public interface Model extends IModel {
        Observable<BaseRep> deleteHistoryInfo(String str);

        Observable<BaseRep<List<PVideoPage>>> getHistoryInfo(BasePageReq<Integer> basePageReq);
    }

    /* loaded from: classes6.dex */
    public interface View extends IPageView {
        void setEditOperation(HEditListView.IEditOperation iEditOperation);

        void showDeleteSuccess();

        void showItemSelectState();
    }
}
