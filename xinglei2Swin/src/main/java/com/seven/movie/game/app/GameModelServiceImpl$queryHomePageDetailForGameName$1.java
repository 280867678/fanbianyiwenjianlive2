package com.seven.movie.game.app;

import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.wallet.bean.Gamep;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0016\u0010\b\u001a\u00020\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¨\u0006\n"}, d2 = {"com/seven/movie/game/app/GameModelServiceImpl$queryHomePageDetailForGameName$1", "Lcom/seven/movie/common/net/ResultHandleSubscriber;", "", "Lcom/seven/movie/commonservice/wallet/bean/Gamep;", "onErrorHandlerCode", "", "code", "", "onSuccessHandler", "gamep", "module_game_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class GameModelServiceImpl$queryHomePageDetailForGameName$1 extends ResultHandleSubscriber<List<? extends Gamep>> {
    final /* synthetic */ NetModelCallback $netModelCallback;

    GameModelServiceImpl$queryHomePageDetailForGameName$1(NetModelCallback netModelCallback) {
        this.$netModelCallback = netModelCallback;
    }

    public void onSuccessHandler(@NotNull List<? extends Gamep> list) throws Exception {
        Intrinsics.checkNotNullParameter(list, "gamep");
        NetModelCallback netModelCallback = this.$netModelCallback;
        if (netModelCallback != null) {
            netModelCallback.onSuccess(list);
        }
    }

    public void onErrorHandlerCode(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "code");
        super.onErrorHandlerCode(str);
        NetModelCallback netModelCallback = this.$netModelCallback;
        if (netModelCallback != null) {
            netModelCallback.onFail(str);
        }
    }
}
