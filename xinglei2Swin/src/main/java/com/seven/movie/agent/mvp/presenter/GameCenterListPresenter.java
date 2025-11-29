package com.seven.movie.agent.mvp.presenter;

import android.os.Bundle;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.common.use.util.StringUtils;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.agent.mvp.adapter.GameAdapter;
import com.seven.movie.agent.mvp.contract.GameCenterListContract$Model;
import com.seven.movie.agent.mvp.contract.GameCenterListContract$View;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.commonres.utils.data.GamePlayerDetailHelper;
import com.seven.movie.commonsdk.core.RouterHub.AgentComponent;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.commonservice.wallet.bean.Gamep;
import com.seven.movie.commonservice.wallet.service.WalletModelService;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import org.simple.eventbus.Subscriber;

@FragmentScope
public class GameCenterListPresenter extends HLWBasePagePresenter<GameCenterListContract$Model, GameCenterListContract$View, List<Gamep>> {
    private ArrayList<Gamep> list;
    private GameAdapter mGameAdapter;
    private String type;
    private WalletModelService walletModelService = ((WalletModelService) ARouterUtils.convertServiceForUri(AgentComponent.AGRENT_MODEL_SERVICE));

    protected Observable exePageRequest() {
        return null;
    }

    protected boolean loadPageBefore() {
        return true;
    }

    @Inject
    public GameCenterListPresenter(GameCenterListContract$Model gameCenterListContract$Model, GameCenterListContract$View gameCenterListContract$View) {
        super(gameCenterListContract$Model, gameCenterListContract$View);
    }

    protected BaseQuickAdapter providerAdapter() {
        this.mGameAdapter = new GameAdapter();
        this.mGameAdapter.setOnItemClickListener(new GameCenterListPresenter$1(this));
        return this.mGameAdapter;
    }

    protected List convertPageData(List<Gamep> list) {
        list = this.list;
        if (list != null) {
            return list;
        }
        return new ArrayList();
    }

    public void init(Bundle bundle) {
        super.init(bundle);
        this.walletModelService.initModelService(this.mRepositoryManager);
        this.list = bundle.getParcelableArrayList(ApiConstant.DATA);
        this.type = bundle.getString("type");
        loadFirstData();
    }

    protected void initParameter(Bundle bundle) {
        super.initParameter(bundle);
    }

    public void login(Gamep gamep) {
        ((GameCenterListContract$View) this.mRootView).showLoadingView();
        this.walletModelService.login(composeNoLoading(), new GameCenterListPresenter$2(this, gamep), gamep.getId(), gamep.getPlatformId());
    }

    @Subscriber(tag = "game_history_refresh")
    public void refreshHistory(boolean z) {
        if (Gamep.HISTORY.equals(StringUtils.emptyString(this.type))) {
            this.list = GamePlayerDetailHelper.INSTANCE.getHistoryGameData();
            loadFirstData();
        }
    }
}
