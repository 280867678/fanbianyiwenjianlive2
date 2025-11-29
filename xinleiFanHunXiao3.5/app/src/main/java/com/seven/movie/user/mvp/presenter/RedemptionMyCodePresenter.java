package com.seven.movie.user.mvp.presenter;

import android.os.Bundle;
import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.commonres.utils.CopyUtils;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.user.C5753R;
import com.seven.movie.user.mvp.adapter.RedemptionMyCodeAdapter;
import com.seven.movie.user.mvp.contract.RedemptionMyCodeContract;
import com.seven.movie.user.mvp.model.entity.rep.RedemptionMyCodep;
import io.reactivex.Observable;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import javax.inject.Inject;
import org.simple.eventbus.Subscriber;

@FragmentScope
/* loaded from: classes.dex */
public class RedemptionMyCodePresenter extends HLWBasePagePresenter<RedemptionMyCodeContract.Model, RedemptionMyCodeContract.View, List<RedemptionMyCodep>> {
    private RedemptionMyCodeAdapter redemptionMyCodeAdapter;

    @Inject
    public RedemptionMyCodePresenter(RedemptionMyCodeContract.Model model, RedemptionMyCodeContract.View view) {
        super(model, view);
        this.mPageEngine.newBuilder().setPageSize(10).setDefaultPage(1).builder();
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    protected BaseQuickAdapter providerAdapter() {
        this.redemptionMyCodeAdapter = new RedemptionMyCodeAdapter(C5753R.C5760layout.item_redemption_my_code);
        return this.redemptionMyCodeAdapter;
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    protected Observable<BaseRep<List<RedemptionMyCodep>>> exePageRequest() {
        return ((RedemptionMyCodeContract.Model) this.mModel).queryUserAgentCodes(this.mPageEngine.getmPage());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public List<RedemptionMyCodep> convertPageData(List<RedemptionMyCodep> list) {
        Collections.sort(list, new Comparator<RedemptionMyCodep>() { // from class: com.seven.movie.user.mvp.presenter.RedemptionMyCodePresenter.1
            public int compare(RedemptionMyCodep redemptionMyCodep, RedemptionMyCodep redemptionMyCodep2) {
                return redemptionMyCodep.getExchange() - redemptionMyCodep2.getExchange();
            }
        });
        return list;
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(Bundle bundle) {
        super.init(bundle);
        initListener();
    }

    public void initListener() {
        this.redemptionMyCodeAdapter.setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() { // from class: com.seven.movie.user.mvp.presenter.-$$Lambda$RedemptionMyCodePresenter$V7mNOSz-zMfWcPk7ZucMyxaSR4o
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
            public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                RedemptionMyCodePresenter.this.lambda$initListener$0$RedemptionMyCodePresenter(baseQuickAdapter, view, i);
            }
        });
    }

    public /* synthetic */ void lambda$initListener$0$RedemptionMyCodePresenter(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        RedemptionMyCodep redemptionMyCodep = this.redemptionMyCodeAdapter.getData().get(i);
        if (view.getId() == C5753R.C5758id.tv_copy) {
            CopyUtils.copyText(this.mApplication, redemptionMyCodep.getCode());
        }
    }

    @Subscriber(tag = EventBusHub.REFRESH_USERINFO)
    public void refreshCode(int i) {
        if (5 == i) {
            onRefresh();
        }
    }
}
