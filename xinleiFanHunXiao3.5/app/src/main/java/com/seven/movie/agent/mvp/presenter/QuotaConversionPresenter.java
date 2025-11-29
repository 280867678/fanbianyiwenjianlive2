package com.seven.movie.agent.mvp.presenter;

import android.content.Intent;
import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.gson.internal.LinkedTreeMap;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.mvp.BasePresenter;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.agent.C3715R;
import com.seven.movie.agent.mvp.adapter.QuotaConversionAdapter;
import com.seven.movie.agent.mvp.contract.QuotaConversionContract;
import com.seven.movie.agent.mvp.model.req.MultiTypeData;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.api.ResultCode;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.commonservice.wallet.bean.QuotaConversionWalletp;
import com.seven.movie.commonservice.wallet.bean.Recyclingq;
import com.seven.movie.commonservice.wallet.service.WalletModelService;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import org.simple.eventbus.Subscriber;

@ActivityScope
/* loaded from: classes.dex */
public class QuotaConversionPresenter extends HLWBasePagePresenter<QuotaConversionContract.Model, QuotaConversionContract.View, List<QuotaConversionWalletp>> {
    public static final int BALANCE_INTO = 1;
    public static final int BALANCE_OUT = 2;
    public static final int ONE_KEY_SCORE = 3;
    QuotaConversionAdapter mQuotaConversionAdapter;
    private int platformId;
    private int type;
    private int position = 0;
    WalletModelService mWalletModelService = (WalletModelService) ARouterUtils.convertServiceForUri(RouterHub.AgentComponent.AGRENT_MODEL_SERVICE);
    PopupWindowService mPopupWindowService = (PopupWindowService) ARouterUtils.convertServiceForUri(RouterHub.DialogComponent.POPUP_WINDOW_SERVICE);

    @Inject
    public QuotaConversionPresenter(QuotaConversionContract.Model model, QuotaConversionContract.View view) {
        super(model, view);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePresenter
    public void initParameter(Intent intent) {
        super.initParameter(intent);
        this.platformId = intent.getIntExtra(ApiConstant.DATA, 0);
        IRepositoryManager iRepositoryManager = this.mRepositoryManager;
        if (iRepositoryManager != null) {
            this.mWalletModelService.initModelService(iRepositoryManager);
        }
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    protected BaseQuickAdapter providerAdapter() {
        this.mQuotaConversionAdapter = new QuotaConversionAdapter(new QuotaConversionAdapter.OnRecyClingClickListener() { // from class: com.seven.movie.agent.mvp.presenter.QuotaConversionPresenter.1
            @Override // com.seven.movie.agent.mvp.adapter.QuotaConversionAdapter.OnRecyClingClickListener
            public void onRecyclingData(int i, int i2) {
                QuotaConversionPresenter.this.transfer(2, i, 0);
            }

            @Override // com.seven.movie.agent.mvp.adapter.QuotaConversionAdapter.OnRecyClingClickListener
            public void onSwitchData(boolean z) {
                if (z || !QuotaConversionPresenter.this.isAutoTransfer()) {
                    QuotaConversionPresenter.this.setAutoTransfer(!z);
                } else {
                    ((QuotaConversionContract.View) ((BasePresenter) QuotaConversionPresenter.this).mRootView).showMessage("请先将所有游戏钱包内的余额收回");
                }
            }
        }, this.platformId);
        this.mQuotaConversionAdapter.setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() { // from class: com.seven.movie.agent.mvp.presenter.-$$Lambda$QuotaConversionPresenter$VnLh2HGXXf8onqDm86jSG2_hzoo
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
            public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                QuotaConversionPresenter.this.lambda$providerAdapter$0$QuotaConversionPresenter(baseQuickAdapter, view, i);
            }
        });
        return this.mQuotaConversionAdapter;
    }

    public /* synthetic */ void lambda$providerAdapter$0$QuotaConversionPresenter(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        QuotaConversionWalletp quotaConversionWalletp = (QuotaConversionWalletp) this.mQuotaConversionAdapter.getData().get(i).getData();
        QuotaConversionWalletp quotaConversionWalletp2 = (QuotaConversionWalletp) this.mQuotaConversionAdapter.getData().get(0).getData();
        int id = view.getId();
        if (id == C3715R.C3720id.iv_refresh) {
            syncGameWallet(quotaConversionWalletp.getPlatformId(), i);
        } else if (id == C3715R.C3720id.tv_transfer_into) {
            this.position = i;
            this.type = 1;
            startActivity(quotaConversionWalletp, 1, quotaConversionWalletp2.getBalance());
        } else if (id == C3715R.C3720id.tv_transfer_out) {
            this.position = i;
            this.type = 2;
            startActivity(quotaConversionWalletp, 2, quotaConversionWalletp2.getBalance());
        }
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    protected Observable exePageRequest() {
        return ((QuotaConversionContract.Model) this.mModel).queryGameWallet();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public List convertPageData(List<QuotaConversionWalletp> list) {
        if (list != null && list.size() > 0) {
            boolean isAutoTransfer = list.get(0).isAutoTransfer();
            for (int i = 0; i < list.size(); i++) {
                list.get(i).setAutoTransfer(isAutoTransfer ? 1 : 0);
            }
        }
        return handleData(list);
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(Intent intent) {
        super.init(intent);
    }

    public void setAutoTransfer(final boolean z) {
        ((QuotaConversionContract.View) this.mRootView).showLoading();
        ((QuotaConversionContract.Model) this.mModel).setAutoTransfer(Integer.valueOf(z ? 1 : 0)).compose(compose(this.mApplication, this.mRootView)).subscribe(new ResultHandleSubscriber(this.mApplication) { // from class: com.seven.movie.agent.mvp.presenter.QuotaConversionPresenter.2
            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onSuccessHandler(Object obj) throws Exception {
                ((QuotaConversionContract.View) ((BasePresenter) QuotaConversionPresenter.this).mRootView).dismissLoading();
                QuotaConversionPresenter.this.setQuotaConversionData(z);
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(String str) {
                ((QuotaConversionContract.View) ((BasePresenter) QuotaConversionPresenter.this).mRootView).dismissLoading();
            }
        });
    }

    public void syncGameWallet(int i, final int i2) {
        ((QuotaConversionContract.View) this.mRootView).showLoading();
        ((QuotaConversionContract.Model) this.mModel).syncGameWallet(Integer.valueOf(i)).compose(compose(this.mApplication, this.mRootView)).subscribe(new ResultHandleSubscriber<QuotaConversionWalletp>(this.mApplication) { // from class: com.seven.movie.agent.mvp.presenter.QuotaConversionPresenter.3
            public void onSuccessHandler(QuotaConversionWalletp quotaConversionWalletp) throws Exception {
                if (quotaConversionWalletp != null) {
                    ((QuotaConversionWalletp) QuotaConversionPresenter.this.mQuotaConversionAdapter.getData().get(i2).getData()).setBalance(quotaConversionWalletp.getBalance());
                    ((QuotaConversionWalletp) QuotaConversionPresenter.this.mQuotaConversionAdapter.getData().get(i2).getData()).setRefreshError(false);
                    QuotaConversionPresenter.this.mQuotaConversionAdapter.notifyItemChanged(i2);
                }
                ((QuotaConversionContract.View) ((BasePresenter) QuotaConversionPresenter.this).mRootView).dismissLoading();
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(String str) {
                ((QuotaConversionContract.View) ((BasePresenter) QuotaConversionPresenter.this).mRootView).dismissLoading();
            }
        });
    }

    public void transfer(int i, int i2, int i3) {
        Recyclingq recyclingq = new Recyclingq();
        recyclingq.setOperateType(i);
        recyclingq.setPlatformId(i2);
        recyclingq.setTradeAmount(i3);
        ((QuotaConversionContract.View) this.mRootView).showLoading();
        this.mWalletModelService.transfer(composeNoLoading(), new NetModelCallback<LinkedTreeMap<String, Double>>() { // from class: com.seven.movie.agent.mvp.presenter.QuotaConversionPresenter.4
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str, String str2) {
                NetModelCallback.CC.$default$onFail(this, str, str2);
            }

            public void onSuccess(LinkedTreeMap<String, Double> linkedTreeMap) {
                QuotaConversionPresenter.this.refreshMoney(linkedTreeMap, 3, false);
                ((QuotaConversionContract.View) ((BasePresenter) QuotaConversionPresenter.this).mRootView).dismissLoading();
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(String str) {
                ((QuotaConversionContract.View) ((BasePresenter) QuotaConversionPresenter.this).mRootView).dismissLoading();
                ((QuotaConversionContract.View) ((BasePresenter) QuotaConversionPresenter.this).mRootView).showMessage(str);
                if (!str.contains(ResultCode.FREQUENT_REQUEST)) {
                    LinkedTreeMap<String, Double> linkedTreeMap = new LinkedTreeMap<>();
                    linkedTreeMap.put("ttt", Double.valueOf(45.0d));
                    QuotaConversionPresenter.this.refreshMoney(linkedTreeMap, 3, true);
                }
            }
        }, recyclingq);
    }

    public void refreshMoney(LinkedTreeMap<String, Double> linkedTreeMap, int i, boolean z) {
        if (!(linkedTreeMap == null || linkedTreeMap.size() == 0 || this.mQuotaConversionAdapter.getData() == null || this.mQuotaConversionAdapter.getData().size() == 0)) {
            for (int i2 = 0; i2 < this.mQuotaConversionAdapter.getData().size(); i2++) {
                if (z) {
                    ((QuotaConversionWalletp) this.mQuotaConversionAdapter.getData().get(i2).getData()).setRefreshError(true);
                } else {
                    QuotaConversionWalletp quotaConversionWalletp = (QuotaConversionWalletp) this.mQuotaConversionAdapter.getData().get(i2).getData();
                    String str = quotaConversionWalletp.getPlatformId() + "";
                    if (linkedTreeMap.containsKey(str)) {
                        if (i == 2 && linkedTreeMap.get(str).doubleValue() == -2.0d) {
                            ((QuotaConversionWalletp) this.mQuotaConversionAdapter.getData().get(i2).getData()).setRefreshError(true);
                        } else if (i == 1 && linkedTreeMap.get(str).doubleValue() == -2.0d) {
                            ((QuotaConversionWalletp) this.mQuotaConversionAdapter.getData().get(i2).getData()).setRefreshError(false);
                        } else {
                            ((QuotaConversionWalletp) this.mQuotaConversionAdapter.getData().get(i2).getData()).setRefreshError(false);
                            ((QuotaConversionWalletp) this.mQuotaConversionAdapter.getData().get(i2).getData()).setBalance(linkedTreeMap.get(str).longValue());
                        }
                    } else if (i == 3 && quotaConversionWalletp.getBalance() != 0) {
                        ((QuotaConversionWalletp) this.mQuotaConversionAdapter.getData().get(i2).getData()).setRefreshError(true);
                    } else if (i == 3 && quotaConversionWalletp.getBalance() == 0) {
                        ((QuotaConversionWalletp) this.mQuotaConversionAdapter.getData().get(i2).getData()).setRefreshError(false);
                    }
                }
            }
            this.mQuotaConversionAdapter.notifyDataSetChanged();
        }
    }

    public List<MultiTypeData> handleData(List<QuotaConversionWalletp> list) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i < list.size()) {
            QuotaConversionWalletp quotaConversionWalletp = list.get(i);
            arrayList.add(i == 0 ? addBalanceData(quotaConversionWalletp) : addOtherData(quotaConversionWalletp));
            i++;
        }
        return arrayList;
    }

    public MultiTypeData addBalanceData(QuotaConversionWalletp quotaConversionWalletp) {
        MultiTypeData multiTypeData = new MultiTypeData();
        multiTypeData.setData(quotaConversionWalletp);
        multiTypeData.setPosterType(3);
        return multiTypeData;
    }

    public MultiTypeData addOtherData(QuotaConversionWalletp quotaConversionWalletp) {
        MultiTypeData multiTypeData = new MultiTypeData();
        multiTypeData.setData(quotaConversionWalletp);
        multiTypeData.setPosterType(4);
        return multiTypeData;
    }

    public void setQuotaConversionData(boolean z) {
        if (this.mQuotaConversionAdapter != null) {
            for (int i = 0; i < this.mQuotaConversionAdapter.getData().size(); i++) {
                ((QuotaConversionWalletp) this.mQuotaConversionAdapter.getData().get(i).getData()).setAutoTransfer(z ? 1 : 0);
            }
            this.mQuotaConversionAdapter.notifyDataSetChanged();
        }
    }

    public boolean isAutoTransfer() {
        int size = this.mQuotaConversionAdapter.getData().size();
        for (int i = 1; i < size; i++) {
            if (((QuotaConversionWalletp) this.mQuotaConversionAdapter.getData().get(i).getData()).getBalance() != 0) {
                return true;
            }
        }
        return false;
    }

    @Subscriber(tag = EventBusHub.QUOTA_CONVERSION_INTO)
    public void refreshDataInfo(LinkedTreeMap<String, Double> linkedTreeMap) {
        refreshMoney(linkedTreeMap, 1, false);
    }

    @Subscriber(tag = EventBusHub.QUOTA_CONVERSION_OUT)
    public void refreshDataOut(LinkedTreeMap<String, Double> linkedTreeMap) {
        refreshMoney(linkedTreeMap, 2, false);
    }

    public void startActivity(QuotaConversionWalletp quotaConversionWalletp, int i, long j) {
        this.mPopupWindowService.recyclingView(((QuotaConversionContract.View) this.mRootView).getHActivity(), i, j, quotaConversionWalletp);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    public void loadPageEnd() {
        super.loadPageEnd();
        this.mStatusViewUse.showNoNextPage(4);
    }
}
