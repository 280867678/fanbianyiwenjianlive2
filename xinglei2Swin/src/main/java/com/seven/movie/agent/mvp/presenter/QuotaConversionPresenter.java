package com.seven.movie.agent.mvp.presenter;

import android.content.Intent;
import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.gson.internal.LinkedTreeMap;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.agent.R;
import com.seven.movie.agent.mvp.adapter.QuotaConversionAdapter;
import com.seven.movie.agent.mvp.contract.QuotaConversionContract$Model;
import com.seven.movie.agent.mvp.contract.QuotaConversionContract$View;
import com.seven.movie.agent.mvp.model.req.MultiTypeData;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.commonsdk.core.RouterHub.AgentComponent;
import com.seven.movie.commonsdk.core.RouterHub.DialogComponent;
import com.seven.movie.commonservice.api.ApiConstant;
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
public class QuotaConversionPresenter extends HLWBasePagePresenter<QuotaConversionContract$Model, QuotaConversionContract$View, List<QuotaConversionWalletp>> {
    public static final int BALANCE_INTO = 1;
    public static final int BALANCE_OUT = 2;
    public static final int ONE_KEY_SCORE = 3;
    PopupWindowService mPopupWindowService = ((PopupWindowService) ARouterUtils.convertServiceForUri(DialogComponent.POPUP_WINDOW_SERVICE));
    QuotaConversionAdapter mQuotaConversionAdapter;
    WalletModelService mWalletModelService = ((WalletModelService) ARouterUtils.convertServiceForUri(AgentComponent.AGRENT_MODEL_SERVICE));
    private int platformId;
    private int position = null;
    private int type;

    @Inject
    public QuotaConversionPresenter(QuotaConversionContract$Model quotaConversionContract$Model, QuotaConversionContract$View quotaConversionContract$View) {
        super(quotaConversionContract$Model, quotaConversionContract$View);
    }

    protected void initParameter(Intent intent) {
        super.initParameter(intent);
        this.platformId = intent.getIntExtra(ApiConstant.DATA, 0);
        intent = this.mRepositoryManager;
        if (intent != null) {
            this.mWalletModelService.initModelService(intent);
        }
    }

    protected BaseQuickAdapter providerAdapter() {
        this.mQuotaConversionAdapter = new QuotaConversionAdapter(new QuotaConversionPresenter$1(this), this.platformId);
        this.mQuotaConversionAdapter.setOnItemChildClickListener(new -$$Lambda$QuotaConversionPresenter$VnLh2HGXXf8onqDm86jSG2_hzoo(this));
        return this.mQuotaConversionAdapter;
    }

    public /* synthetic */ void lambda$providerAdapter$0$QuotaConversionPresenter(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        QuotaConversionWalletp quotaConversionWalletp = (QuotaConversionWalletp) ((MultiTypeData) this.mQuotaConversionAdapter.getData().get(i)).getData();
        QuotaConversionWalletp quotaConversionWalletp2 = (QuotaConversionWalletp) ((MultiTypeData) this.mQuotaConversionAdapter.getData().get(0)).getData();
        view = view.getId();
        if (view == R.id.iv_refresh) {
            syncGameWallet(quotaConversionWalletp.getPlatformId(), i);
        } else if (view == R.id.tv_transfer_into) {
            this.position = i;
            this.type = 1;
            startActivity(quotaConversionWalletp, 1, quotaConversionWalletp2.getBalance());
        } else if (view == R.id.tv_transfer_out) {
            this.position = i;
            this.type = 2;
            startActivity(quotaConversionWalletp, 2, quotaConversionWalletp2.getBalance());
        }
    }

    protected Observable exePageRequest() {
        return ((QuotaConversionContract$Model) this.mModel).queryGameWallet();
    }

    protected List convertPageData(List<QuotaConversionWalletp> list) {
        if (list != null && list.size() > 0) {
            int i = 0;
            boolean isAutoTransfer = ((QuotaConversionWalletp) list.get(0)).isAutoTransfer();
            while (i < list.size()) {
                ((QuotaConversionWalletp) list.get(i)).setAutoTransfer(isAutoTransfer);
                i++;
            }
        }
        return handleData(list);
    }

    public void init(Intent intent) {
        super.init(intent);
    }

    public void setAutoTransfer(boolean z) {
        ((QuotaConversionContract$View) this.mRootView).showLoading();
        ((QuotaConversionContract$Model) this.mModel).setAutoTransfer(Integer.valueOf(z)).compose(compose(this.mApplication, this.mRootView)).subscribe(new QuotaConversionPresenter$2(this, this.mApplication, z));
    }

    public void syncGameWallet(int i, int i2) {
        ((QuotaConversionContract$View) this.mRootView).showLoading();
        ((QuotaConversionContract$Model) this.mModel).syncGameWallet(Integer.valueOf(i)).compose(compose(this.mApplication, this.mRootView)).subscribe(new QuotaConversionPresenter$3(this, this.mApplication, i2));
    }

    public void transfer(int i, int i2, int i3) {
        Recyclingq recyclingq = new Recyclingq();
        recyclingq.setOperateType(i);
        recyclingq.setPlatformId(i2);
        recyclingq.setTradeAmount((long) i3);
        ((QuotaConversionContract$View) this.mRootView).showLoading();
        this.mWalletModelService.transfer(composeNoLoading(), new QuotaConversionPresenter$4(this), recyclingq);
    }

    public void refreshMoney(LinkedTreeMap<String, Double> linkedTreeMap, int i, boolean z) {
        if (linkedTreeMap == null) {
            return;
        }
        if (linkedTreeMap.size() != 0) {
            if (this.mQuotaConversionAdapter.getData() == null) {
                return;
            }
            if (this.mQuotaConversionAdapter.getData().size() != 0) {
                for (int i2 = 0; i2 < this.mQuotaConversionAdapter.getData().size(); i2++) {
                    if (z) {
                        ((QuotaConversionWalletp) ((MultiTypeData) this.mQuotaConversionAdapter.getData().get(i2)).getData()).setRefreshError(true);
                    } else {
                        QuotaConversionWalletp quotaConversionWalletp = (QuotaConversionWalletp) ((MultiTypeData) this.mQuotaConversionAdapter.getData().get(i2)).getData();
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append(quotaConversionWalletp.getPlatformId());
                        stringBuilder.append("");
                        String stringBuilder2 = stringBuilder.toString();
                        if (linkedTreeMap.containsKey(stringBuilder2)) {
                            if (i == 2 && ((Double) linkedTreeMap.get(stringBuilder2)).doubleValue() == -2.0d) {
                                ((QuotaConversionWalletp) ((MultiTypeData) this.mQuotaConversionAdapter.getData().get(i2)).getData()).setRefreshError(true);
                            } else if (i == 1 && ((Double) linkedTreeMap.get(stringBuilder2)).doubleValue() == -2.0d) {
                                ((QuotaConversionWalletp) ((MultiTypeData) this.mQuotaConversionAdapter.getData().get(i2)).getData()).setRefreshError(false);
                            } else {
                                ((QuotaConversionWalletp) ((MultiTypeData) this.mQuotaConversionAdapter.getData().get(i2)).getData()).setRefreshError(false);
                                ((QuotaConversionWalletp) ((MultiTypeData) this.mQuotaConversionAdapter.getData().get(i2)).getData()).setBalance(((Double) linkedTreeMap.get(stringBuilder2)).longValue());
                            }
                        } else if (i == 3 && quotaConversionWalletp.getBalance() != 0) {
                            ((QuotaConversionWalletp) ((MultiTypeData) this.mQuotaConversionAdapter.getData().get(i2)).getData()).setRefreshError(true);
                        } else if (i == 3 && quotaConversionWalletp.getBalance() == 0) {
                            ((QuotaConversionWalletp) ((MultiTypeData) this.mQuotaConversionAdapter.getData().get(i2)).getData()).setRefreshError(false);
                        }
                    }
                }
                this.mQuotaConversionAdapter.notifyDataSetChanged();
            }
        }
    }

    public List<MultiTypeData> handleData(List<QuotaConversionWalletp> list) {
        List<MultiTypeData> arrayList = new ArrayList();
        int i = 0;
        while (i < list.size()) {
            QuotaConversionWalletp quotaConversionWalletp = (QuotaConversionWalletp) list.get(i);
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
                ((QuotaConversionWalletp) ((MultiTypeData) this.mQuotaConversionAdapter.getData().get(i)).getData()).setAutoTransfer(z);
            }
            this.mQuotaConversionAdapter.notifyDataSetChanged();
        }
    }

    public boolean isAutoTransfer() {
        int size = this.mQuotaConversionAdapter.getData().size();
        for (int i = 1; i < size; i++) {
            if (((QuotaConversionWalletp) ((MultiTypeData) this.mQuotaConversionAdapter.getData().get(i)).getData()).getBalance() != 0) {
                return true;
            }
        }
        return false;
    }

    @Subscriber(tag = "quota_conversion_into")
    public void refreshDataInfo(LinkedTreeMap<String, Double> linkedTreeMap) {
        refreshMoney(linkedTreeMap, 1, false);
    }

    @Subscriber(tag = "quota_conversion_out")
    public void refreshDataOut(LinkedTreeMap<String, Double> linkedTreeMap) {
        refreshMoney(linkedTreeMap, 2, false);
    }

    public void startActivity(QuotaConversionWalletp quotaConversionWalletp, int i, long j) {
        this.mPopupWindowService.recyclingView(((QuotaConversionContract$View) this.mRootView).getHActivity(), i, j, quotaConversionWalletp);
    }

    protected void loadPageEnd() {
        super.loadPageEnd();
        this.mStatusViewUse.showNoNextPage(4);
    }
}
