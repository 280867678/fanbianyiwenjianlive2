package com.seven.movie.agent.app.service;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.common.HModelService;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.commonservice.wallet.bean.PromotionGamep;
import com.seven.movie.commonservice.wallet.listener.OnChatListener;
import com.seven.movie.commonservice.wallet.listener.OnPromotionGamesListener;
import com.seven.movie.commonservice.wallet.listener.OnWalletBalanceListener;
import com.seven.movie.commonservice.wallet.listener.OnWalletInfoListener;
import com.seven.movie.commonservice.wallet.service.WalletModelService;
import com.seven.movie.commonservice.wallet.service.WalletService;
import io.reactivex.ObservableTransformer;
import java.util.ArrayList;
import java.util.List;

@Route(name = "钱包和全民推广", path = RouterHub.AgentComponent.AGRENT_SERVICE)
/* loaded from: classes9.dex */
public class AgentServiceImpl extends HModelService implements WalletService {
    OnWalletInfoListener mOnWalletInfoListener;
    WalletModelService mWalletModelService;
    OnChatListener onChatListener;
    OnPromotionGamesListener onPromotionGamesListener;
    OnWalletBalanceListener onWalletBalanceListener;

    @Override // com.seven.movie.commonservice.wallet.service.WalletService
    public void findCustomer(ObservableTransformer observableTransformer) {
    }

    @Override // com.seven.movie.commonservice.wallet.service.WalletService
    public void getCusetomerData(ObservableTransformer observableTransformer) {
    }

    @Override // com.seven.movie.commonservice.wallet.service.WalletService
    public void getWalletInfo(ObservableTransformer observableTransformer) {
    }

    @Override // com.seven.movie.commonservice.common.HModelService, com.seven.movie.commonservice.common.ModelService
    public void initModelService(IRepositoryManager iRepositoryManager) {
        super.initModelService(iRepositoryManager);
        this.mWalletModelService = (WalletModelService) ARouterUtils.convertServiceForUri(RouterHub.AgentComponent.AGRENT_MODEL_SERVICE);
        this.mWalletModelService.initModelService(this.mRepositoryManager);
    }

    @Override // com.seven.movie.commonservice.wallet.service.WalletService
    public void initListener(OnPromotionGamesListener onPromotionGamesListener) {
        this.onPromotionGamesListener = onPromotionGamesListener;
    }

    @Override // com.seven.movie.commonservice.wallet.service.WalletService
    public void setOnWalletListener(OnWalletInfoListener onWalletInfoListener) {
        this.mOnWalletInfoListener = onWalletInfoListener;
    }

    @Override // com.seven.movie.commonservice.wallet.service.WalletService
    public void setOnWalletBalanceListener(OnWalletBalanceListener onWalletBalanceListener) {
        this.onWalletBalanceListener = onWalletBalanceListener;
    }

    @Override // com.seven.movie.commonservice.wallet.service.WalletService
    public void setOnChatListener(OnChatListener onChatListener) {
        this.onChatListener = onChatListener;
    }

    @Override // com.seven.movie.commonservice.wallet.service.WalletService
    public void findWalletBalance(ObservableTransformer observableTransformer) {
        this.mWalletModelService.findWalletBalance(observableTransformer, new NetModelCallback<Double>() { // from class: com.seven.movie.agent.app.service.AgentServiceImpl.1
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

            public void onSuccess(Double d) {
                OnWalletBalanceListener onWalletBalanceListener = AgentServiceImpl.this.onWalletBalanceListener;
                if (onWalletBalanceListener != null) {
                    onWalletBalanceListener.setWalletBalance(Double.valueOf(d.doubleValue() / 100.0d));
                }
            }
        });
    }

    @Override // com.seven.movie.commonservice.wallet.service.WalletService
    public void getPromotionGames(ObservableTransformer observableTransformer) {
        this.mWalletModelService.getPromotionGames(observableTransformer, new NetModelCallback<List<PromotionGamep>>() { // from class: com.seven.movie.agent.app.service.AgentServiceImpl.2
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str, String str2) {
                NetModelCallback.CC.$default$onFail(this, str, str2);
            }

            public void onSuccess(List<PromotionGamep> list) {
                OnPromotionGamesListener onPromotionGamesListener = AgentServiceImpl.this.onPromotionGamesListener;
                if (onPromotionGamesListener != null) {
                    onPromotionGamesListener.getPromotionGames(list);
                }
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(String str) {
                OnPromotionGamesListener onPromotionGamesListener = AgentServiceImpl.this.onPromotionGamesListener;
                if (onPromotionGamesListener != null) {
                    onPromotionGamesListener.getPromotionGames(new ArrayList());
                }
            }
        });
    }
}
