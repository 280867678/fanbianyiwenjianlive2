package com.seven.movie.user.mvp.presenter;

import android.os.Bundle;
import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.commonres.utils.CopyUtils;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.user.R;
import com.seven.movie.user.mvp.adapter.RedemptionMyCodeAdapter;
import com.seven.movie.user.mvp.contract.RedemptionMyCodeContract$Model;
import com.seven.movie.user.mvp.contract.RedemptionMyCodeContract$View;
import com.seven.movie.user.mvp.model.entity.rep.RedemptionMyCodep;
import io.reactivex.Observable;
import java.util.Collections;
import java.util.List;
import javax.inject.Inject;
import org.simple.eventbus.Subscriber;

@FragmentScope
public class RedemptionMyCodePresenter extends HLWBasePagePresenter<RedemptionMyCodeContract$Model, RedemptionMyCodeContract$View, List<RedemptionMyCodep>> {
    private RedemptionMyCodeAdapter redemptionMyCodeAdapter;

    @Inject
    public RedemptionMyCodePresenter(RedemptionMyCodeContract$Model redemptionMyCodeContract$Model, RedemptionMyCodeContract$View redemptionMyCodeContract$View) {
        super(redemptionMyCodeContract$Model, redemptionMyCodeContract$View);
        this.mPageEngine.newBuilder().setPageSize(10).setDefaultPage(1).builder();
    }

    protected BaseQuickAdapter providerAdapter() {
        this.redemptionMyCodeAdapter = new RedemptionMyCodeAdapter(R.layout.item_redemption_my_code);
        return this.redemptionMyCodeAdapter;
    }

    protected Observable<BaseRep<List<RedemptionMyCodep>>> exePageRequest() {
        return ((RedemptionMyCodeContract$Model) this.mModel).queryUserAgentCodes(this.mPageEngine.getmPage());
    }

    protected List<RedemptionMyCodep> convertPageData(List<RedemptionMyCodep> list) {
        Collections.sort(list, new RedemptionMyCodePresenter$1(this));
        return list;
    }

    public void init(Bundle bundle) {
        super.init(bundle);
        initListener();
    }

    public void initListener() {
        this.redemptionMyCodeAdapter.setOnItemChildClickListener(new -$$Lambda$RedemptionMyCodePresenter$V7mNOSz-zMfWcPk7ZucMyxaSR4o(this));
    }

    public /* synthetic */ void lambda$initListener$0$RedemptionMyCodePresenter(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        RedemptionMyCodep redemptionMyCodep = (RedemptionMyCodep) this.redemptionMyCodeAdapter.getData().get(i);
        if (view.getId() == R.id.tv_copy) {
            CopyUtils.copyText(this.mApplication, redemptionMyCodep.getCode());
        }
    }

    @Subscriber(tag = "refresh_userInfo")
    public void refreshCode(int i) {
        if (5 == i) {
            onRefresh();
        }
    }
}
