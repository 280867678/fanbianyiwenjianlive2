package com.seven.movie.game.app;

import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.common.NetModelCallback.-CC;
import com.seven.movie.commonservice.wallet.bean.GameLoginp;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016J\u0012\u0010\u0007\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\t"}, d2 = {"com/seven/movie/game/app/GameBizModelServiceImpl$gameLogin$2", "Lcom/seven/movie/commonservice/common/NetModelCallback;", "Lcom/seven/movie/commonservice/wallet/bean/GameLoginp;", "onFail", "", "code", "", "onSuccess", "data", "module_game_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class GameBizModelServiceImpl$gameLogin$2 implements NetModelCallback<GameLoginp> {
    final /* synthetic */ NetModelCallback $callback;

    public /* synthetic */ void onError(Throwable th) {
        -CC.$default$onError(this, th);
    }

    GameBizModelServiceImpl$gameLogin$2(NetModelCallback netModelCallback) {
        this.$callback = netModelCallback;
    }

    public void onSuccess(@Nullable GameLoginp gameLoginp) {
        this.$callback.onSuccess(gameLoginp);
        if (gameLoginp == null || gameLoginp.getOpenType() != 2) {
            StringBuilder stringBuilder = new StringBuilder();
            String str = null;
            stringBuilder.append(gameLoginp != null ? gameLoginp.getAppId() : null);
            stringBuilder.append("?");
            if (gameLoginp != null) {
                str = gameLoginp.getParams();
            }
            stringBuilder.append(str);
            StartActivityUtils.gameApplets(stringBuilder.toString());
            return;
        }
        StartActivityUtils.gameH5Applets(gameLoginp.getParams(), gameLoginp.getType(), gameLoginp.getConfigInfo());
    }

    public void onFail(@Nullable String str) {
        this.$callback.onFail(str);
    }
}
