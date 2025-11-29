package com.seven.movie.user.mvp.presenter;

import android.os.Bundle;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.user.C5753R;
import com.seven.movie.user.mvp.adapter.RedemptionCodeAdapter;
import com.seven.movie.user.mvp.contract.RedemptionRecordContract;
import com.seven.movie.user.mvp.model.entity.rep.RedemptionCodep;
import com.seven.movie.user.mvp.model.entity.req.RedemptionCodeListq;
import io.reactivex.Observable;
import java.util.List;
import javax.inject.Inject;

@FragmentScope
/* loaded from: classes6.dex */
public class RedemptionRecordPresenter extends HLWBasePagePresenter<RedemptionRecordContract.Model, RedemptionRecordContract.View, RedemptionCodep> {
    @Inject
    public RedemptionRecordPresenter(RedemptionRecordContract.Model model, RedemptionRecordContract.View view) {
        super(model, view);
        this.mPageEngine.newBuilder().setPageSize(10).setDefaultPage(1).builder();
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(Bundle bundle) {
        super.init(bundle);
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    protected BaseQuickAdapter providerAdapter() {
        return new RedemptionCodeAdapter(C5753R.C5760layout.item_redemption);
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    protected Observable<BaseRep<List<RedemptionCodep>>> exePageRequest() {
        RedemptionCodeListq redemptionCodeListq = new RedemptionCodeListq();
        redemptionCodeListq.setState(1);
        redemptionCodeListq.setTimeout(1);
        this.mPageEngine.setParam(redemptionCodeListq);
        return ((RedemptionRecordContract.Model) this.mModel).getRedemptionListInfo(this.mPageEngine.getmPage());
    }
}
