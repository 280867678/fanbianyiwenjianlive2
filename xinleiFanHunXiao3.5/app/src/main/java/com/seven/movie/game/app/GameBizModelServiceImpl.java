package com.seven.movie.game.app;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonsdk.core.RouterHub;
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

@Route(name = "游戏中心逻辑", path = RouterHub.GameComponent.GAME_CENTER_BIZ_MODEL_SERVICE)
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J.\u0010\n\u001a\u00020\u000b2\u000e\u0010\f\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J6\u0010\n\u001a\u00020\u000b2\u000e\u0010\f\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014H\u0016R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u0016"}, m104d2 = {"Lcom/seven/movie/game/app/GameBizModelServiceImpl;", "Lcom/seven/movie/commonservice/common/HBizService;", "Lcom/seven/movie/commonservice/game/service/GameBizService;", "()V", "walletModelService", "Lcom/seven/movie/commonservice/wallet/service/WalletModelService;", "getWalletModelService", "()Lcom/seven/movie/commonservice/wallet/service/WalletModelService;", "setWalletModelService", "(Lcom/seven/movie/commonservice/wallet/service/WalletModelService;)V", "gameLogin", "", "compose", "Lio/reactivex/ObservableTransformer;", "callback", "Lcom/seven/movie/commonservice/common/NetModelCallback;", "Lcom/seven/movie/commonservice/wallet/bean/GameLoginp;", "gamep", "Lcom/seven/movie/commonservice/wallet/bean/Gamep;", "id", "", "platformId", "module_game_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes12.dex */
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

    @Override // com.seven.movie.commonservice.game.service.GameBizService
    public void gameLogin(@NotNull ObservableTransformer<?, ?> compose, @NotNull final NetModelCallback<GameLoginp> callback, int i, int i2) {
        Intrinsics.checkNotNullParameter(compose, "compose");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (this.walletModelService == null) {
            this.walletModelService = (WalletModelService) ARouterUtils.convertServiceForUri(RouterHub.AgentComponent.AGRENT_MODEL_SERVICE);
        }
        WalletModelService walletModelService = this.walletModelService;
        if (walletModelService != null) {
            walletModelService.login(compose, new NetModelCallback<GameLoginp>() { // from class: com.seven.movie.game.app.GameBizModelServiceImpl$gameLogin$1
                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public /* synthetic */ void onError(Throwable th) {
                    NetModelCallback.CC.$default$onError(this, th);
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public /* synthetic */ void onFail(String str, String str2) {
                    NetModelCallback.CC.$default$onFail(this, str, str2);
                }

                public void onSuccess(@Nullable GameLoginp gameLoginp) {
                    NetModelCallback.this.onSuccess(gameLoginp);
                    if (gameLoginp == null || gameLoginp.getOpenType() != 2) {
                        StringBuilder sb = new StringBuilder();
                        String str = null;
                        sb.append(gameLoginp != null ? gameLoginp.getAppId() : null);
                        sb.append("?");
                        if (gameLoginp != null) {
                            str = gameLoginp.getParams();
                        }
                        sb.append(str);
                        StartActivityUtils.gameApplets(sb.toString());
                        return;
                    }
                    StartActivityUtils.gameH5Applets(gameLoginp.getParams(), gameLoginp.getType(), gameLoginp.getConfigInfo());
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public void onFail(@Nullable String str) {
                    NetModelCallback.this.onFail(str);
                }
            }, i, i2);
        }
    }

    @Override // com.seven.movie.commonservice.game.service.GameBizService
    public void gameLogin(@NotNull ObservableTransformer<?, ?> compose, @NotNull final NetModelCallback<GameLoginp> callback, @NotNull Gamep gamep) {
        Intrinsics.checkNotNullParameter(compose, "compose");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(gamep, "gamep");
        if (this.walletModelService == null) {
            this.walletModelService = (WalletModelService) ARouterUtils.convertServiceForUri(RouterHub.AgentComponent.AGRENT_MODEL_SERVICE);
        }
        WalletModelService walletModelService = this.walletModelService;
        if (walletModelService != null) {
            walletModelService.login(compose, new NetModelCallback<GameLoginp>() { // from class: com.seven.movie.game.app.GameBizModelServiceImpl$gameLogin$2
                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public /* synthetic */ void onError(Throwable th) {
                    NetModelCallback.CC.$default$onError(this, th);
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public /* synthetic */ void onFail(String str, String str2) {
                    NetModelCallback.CC.$default$onFail(this, str, str2);
                }

                public void onSuccess(@Nullable GameLoginp gameLoginp) {
                    NetModelCallback.this.onSuccess(gameLoginp);
                    if (gameLoginp == null || gameLoginp.getOpenType() != 2) {
                        StringBuilder sb = new StringBuilder();
                        String str = null;
                        sb.append(gameLoginp != null ? gameLoginp.getAppId() : null);
                        sb.append("?");
                        if (gameLoginp != null) {
                            str = gameLoginp.getParams();
                        }
                        sb.append(str);
                        StartActivityUtils.gameApplets(sb.toString());
                        return;
                    }
                    StartActivityUtils.gameH5Applets(gameLoginp.getParams(), gameLoginp.getType(), gameLoginp.getConfigInfo());
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public void onFail(@Nullable String str) {
                    NetModelCallback.this.onFail(str);
                }
            }, gamep.getId(), gamep.getPlatformId());
        }
    }
}
