package com.seven.movie.agent.mvp.presenter;

import android.os.Bundle;
import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.common.use.util.StringUtils;
import com.jess.arms.mvp.BasePresenter;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.agent.mvp.adapter.GameAdapter;
import com.seven.movie.agent.mvp.contract.GameCenterListContract;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonres.utils.data.GamePlayerDetailHelper;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.commonservice.wallet.bean.GameLoginp;
import com.seven.movie.commonservice.wallet.bean.Gamep;
import com.seven.movie.commonservice.wallet.service.WalletModelService;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import org.simple.eventbus.EventBus;
import org.simple.eventbus.Subscriber;

@FragmentScope
/* loaded from: classes.dex */
public class GameCenterListPresenter extends HLWBasePagePresenter<GameCenterListContract.Model, GameCenterListContract.View, List<Gamep>> {
    private ArrayList<Gamep> list;
    private GameAdapter mGameAdapter;
    private String type;
    private WalletModelService walletModelService = (WalletModelService) ARouterUtils.convertServiceForUri(RouterHub.AgentComponent.AGRENT_MODEL_SERVICE);

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    protected Observable exePageRequest() {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    public boolean loadPageBefore() {
        return true;
    }

    @Inject
    public GameCenterListPresenter(GameCenterListContract.Model model, GameCenterListContract.View view) {
        super(model, view);
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    protected BaseQuickAdapter providerAdapter() {
        this.mGameAdapter = new GameAdapter();
        this.mGameAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.seven.movie.agent.mvp.presenter.GameCenterListPresenter.1
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                EventBus.getDefault().post(GameCenterListPresenter.this.mGameAdapter.getData().get(i), EventBusHub.CLOSE_GAME);
                GameCenterListPresenter gameCenterListPresenter = GameCenterListPresenter.this;
                gameCenterListPresenter.login(gameCenterListPresenter.mGameAdapter.getData().get(i));
            }
        });
        return this.mGameAdapter;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public List convertPageData(List<Gamep> list) {
        ArrayList<Gamep> arrayList = this.list;
        return arrayList != null ? arrayList : new ArrayList();
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(Bundle bundle) {
        super.init(bundle);
        this.walletModelService.initModelService(this.mRepositoryManager);
        this.list = bundle.getParcelableArrayList(ApiConstant.DATA);
        this.type = bundle.getString("type");
        loadFirstData();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePresenter
    public void initParameter(Bundle bundle) {
        super.initParameter(bundle);
    }

    public void login(final Gamep gamep) {
        ((GameCenterListContract.View) this.mRootView).showLoadingView();
        this.walletModelService.login(composeNoLoading(), new NetModelCallback<GameLoginp>() { // from class: com.seven.movie.agent.mvp.presenter.GameCenterListPresenter.2
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str, String str2) {
                NetModelCallback.CC.$default$onFail(this, str, str2);
            }

            public void onSuccess(GameLoginp gameLoginp) {
                ((GameCenterListContract.View) ((BasePresenter) GameCenterListPresenter.this).mRootView).hiddenLoading();
                GamePlayerDetailHelper.INSTANCE.saveHistoryGameData(gamep);
                if (!Gamep.HISTORY.equals(StringUtils.emptyString(GameCenterListPresenter.this.type))) {
                    EventBus.getDefault().post(true, EventBusHub.GAME_HISTORY_REFRESH);
                }
                if (gameLoginp.getOpenType() == 2) {
                    StartActivityUtils.gameH5Applets(gameLoginp.getParams(), gameLoginp.getType(), gameLoginp.getConfigInfo());
                    return;
                }
                SessionManager.getDefault().putCommonCache(ApiConstant.GAME_PLATFORMID, gamep.getPlatformId());
                StartActivityUtils.gameApplets(gameLoginp.getAppId() + "?" + gameLoginp.getParams());
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(String str) {
                ((GameCenterListContract.View) ((BasePresenter) GameCenterListPresenter.this).mRootView).hiddenLoading();
            }
        }, gamep.getId(), gamep.getPlatformId());
    }

    @Subscriber(tag = EventBusHub.GAME_HISTORY_REFRESH)
    public void refreshHistory(boolean z) {
        if (Gamep.HISTORY.equals(StringUtils.emptyString(this.type))) {
            this.list = GamePlayerDetailHelper.INSTANCE.getHistoryGameData();
            loadFirstData();
        }
    }
}
