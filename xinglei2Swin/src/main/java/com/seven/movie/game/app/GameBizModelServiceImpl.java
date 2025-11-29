package com.seven.movie.game.app;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.seven.movie.commonsdk.core.RouterHub.AgentComponent;
import com.seven.movie.commonservice.common.HBizService;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.game.service.GameBizService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.commonservice.wallet.bean.GameLoginp;
import com.seven.movie.commonservice.wallet.bean.Gamep;
import com.seven.movie.commonservice.wallet.service.WalletModelService;
import io.reactivex.ObservableTransformer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J.\u0010\n\u001a\u00020\u000b2\u000e\u0010\f\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J6\u0010\n\u001a\u00020\u000b2\u000e\u0010\f\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014H\u0016R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/seven/movie/game/app/GameBizModelServiceImpl;", "Lcom/seven/movie/commonservice/common/HBizService;", "Lcom/seven/movie/commonservice/game/service/GameBizService;", "()V", "walletModelService", "Lcom/seven/movie/commonservice/wallet/service/WalletModelService;", "getWalletModelService", "()Lcom/seven/movie/commonservice/wallet/service/WalletModelService;", "setWalletModelService", "(Lcom/seven/movie/commonservice/wallet/service/WalletModelService;)V", "gameLogin", "", "compose", "Lio/reactivex/ObservableTransformer;", "callback", "Lcom/seven/movie/commonservice/common/NetModelCallback;", "Lcom/seven/movie/commonservice/wallet/bean/GameLoginp;", "gamep", "Lcom/seven/movie/commonservice/wallet/bean/Gamep;", "id", "", "platformId", "module_game_hlwRelease"}, k = 1, mv = {1, 4, 0})
@Route(name = "游戏中心逻辑", path = "/game/service/GameBizModelServiceImpl")
public final class GameBizModelServiceImpl extends HBizService implements GameBizService {
    @Nullable
    private WalletModelService walletModelService;

    @Nullable
    public final WalletModelService getWalletModelService() {
        return this.walletModelService;
    }

    public final void setWalletModelService(@Nullable WalletModelService walletModelService) {
        this.walletModelService = walletModelService;
    }

    public void gameLogin(@NotNull ObservableTransformer<?, ?> observableTransformer, @NotNull NetModelCallback<GameLoginp> netModelCallback, int i, int i2) {
        Intrinsics.checkNotNullParameter(observableTransformer, "compose");
        Intrinsics.checkNotNullParameter(netModelCallback, "callback");
        if (this.walletModelService == null) {
            this.walletModelService = (WalletModelService) ARouterUtils.convertServiceForUri(AgentComponent.AGRENT_MODEL_SERVICE);
        }
        WalletModelService walletModelService = this.walletModelService;
        if (walletModelService != null) {
            walletModelService.login(observableTransformer, new GameBizModelServiceImpl$gameLogin$1(netModelCallback), i, i2);
        }
    }

    public void gameLogin(@NotNull ObservableTransformer<?, ?> observableTransformer, @NotNull NetModelCallback<GameLoginp> netModelCallback, @NotNull Gamep gamep) {
        Intrinsics.checkNotNullParameter(observableTransformer, "compose");
        Intrinsics.checkNotNullParameter(netModelCallback, "callback");
        Intrinsics.checkNotNullParameter(gamep, "gamep");
        if (this.walletModelService == null) {
            this.walletModelService = (WalletModelService) ARouterUtils.convertServiceForUri(AgentComponent.AGRENT_MODEL_SERVICE);
        }
        WalletModelService walletModelService = this.walletModelService;
        if (walletModelService != null) {
            walletModelService.login(observableTransformer, new GameBizModelServiceImpl$gameLogin$2(netModelCallback), gamep.getId(), gamep.getPlatformId());
        }
    }
}
