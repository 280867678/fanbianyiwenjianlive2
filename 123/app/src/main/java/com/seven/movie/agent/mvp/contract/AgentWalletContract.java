package com.seven.movie.agent.mvp.contract;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.jess.arms.mvp.IModel;
import com.jess.arms.mvp.IView;
import com.seven.movie.agent.mvp.model.rep.PromotionRecordp;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import io.reactivex.Observable;
import java.util.List;

/* loaded from: classes8.dex */
public interface AgentWalletContract {

    /* loaded from: classes9.dex */
    public interface Model extends IModel {
        Observable<BaseRep<List<PromotionRecordp>>> getRecordInfo(BasePageReq basePageReq);
    }

    /* loaded from: classes9.dex */
    public interface View extends IView {
        void hideIncomeDetail();

        void showAgentLevelPerson(String str, String str2, String str3, String str4, String str5);

        void showAgentMoney(String str, String str2, String str3, String str4);

        void showDownloadPerson(BaseQuickAdapter baseQuickAdapter);

        void showIncomeDetail();
    }
}
