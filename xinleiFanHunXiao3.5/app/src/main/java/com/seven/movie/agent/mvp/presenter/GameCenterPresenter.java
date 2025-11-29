package com.seven.movie.agent.mvp.presenter;

import android.content.Intent;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.mvp.BasePresenter;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.agent.mvp.contract.GameCenterContract;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.commonservice.wallet.bean.GameCenterp;
import com.seven.movie.commonservice.wallet.service.WalletModelService;
import java.util.List;
import javax.inject.Inject;

@ActivityScope
/* loaded from: classes9.dex */
public class GameCenterPresenter extends HLWBasePresenter<GameCenterContract.Model, GameCenterContract.View> {
    private WalletModelService mWalletModelService;

    @Inject
    public GameCenterPresenter(GameCenterContract.Model model, GameCenterContract.View view) {
        super(model, view);
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(Intent intent) {
        super.init(intent);
        this.mWalletModelService = (WalletModelService) ARouterUtils.convertServiceForUri(RouterHub.AgentComponent.AGRENT_MODEL_SERVICE);
        IRepositoryManager iRepositoryManager = this.mRepositoryManager;
        if (iRepositoryManager != null) {
            this.mWalletModelService.initModelService(iRepositoryManager);
        }
        queryGameList();
    }

    public void queryGameList() {
        this.mWalletModelService.queryGameList(composeNoLoading(), new NetModelCallback<List<GameCenterp>>() { // from class: com.seven.movie.agent.mvp.presenter.GameCenterPresenter.1
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(String str) {
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str, String str2) {
                NetModelCallback.CC.$default$onFail(this, str, str2);
            }

            public void onSuccess(List<GameCenterp> list) {
                GameCenterPresenter.this.setSelectPositionData(list, 0);
                ((GameCenterContract.View) ((BasePresenter) GameCenterPresenter.this).mRootView).setCenterData(list);
                ((GameCenterContract.View) ((BasePresenter) GameCenterPresenter.this).mRootView).setTitleData(list);
            }
        }, new Integer[]{1});
    }

    public void clearSelectData(List<GameCenterp> list) {
        if (!(list == null || list.size() == 0)) {
            for (int i = 0; i < list.size(); i++) {
                list.get(i).setSelect(false);
            }
        }
    }

    public void setSelectPositionData(List<GameCenterp> list, int i) {
        if (list != null && list.size() >= i + 1) {
            list.get(i).setSelect(true);
        }
    }
}
