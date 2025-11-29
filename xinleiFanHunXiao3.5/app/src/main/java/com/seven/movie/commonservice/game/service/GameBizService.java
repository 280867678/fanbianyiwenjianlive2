package com.seven.movie.commonservice.game.service;

import com.seven.movie.commonservice.common.BizService;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.wallet.bean.GameLoginp;
import com.seven.movie.commonservice.wallet.bean.Gamep;
import io.reactivex.ObservableTransformer;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J.\u0010\u0002\u001a\u00020\u00032\u000e\u0010\u0004\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\nH&J6\u0010\u0002\u001a\u00020\u00032\u000e\u0010\u0004\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH&¨\u0006\u000e"}, m104d2 = {"Lcom/seven/movie/commonservice/game/service/GameBizService;", "Lcom/seven/movie/commonservice/common/BizService;", "gameLogin", "", "compose", "Lio/reactivex/ObservableTransformer;", "callback", "Lcom/seven/movie/commonservice/common/NetModelCallback;", "Lcom/seven/movie/commonservice/wallet/bean/GameLoginp;", "gamep", "Lcom/seven/movie/commonservice/wallet/bean/Gamep;", "id", "", "platformId", "CommonService_release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes10.dex */
public interface GameBizService extends BizService {
    void gameLogin(@NotNull ObservableTransformer<?, ?> observableTransformer, @NotNull NetModelCallback<GameLoginp> netModelCallback, int i, int i2);

    void gameLogin(@NotNull ObservableTransformer<?, ?> observableTransformer, @NotNull NetModelCallback<GameLoginp> netModelCallback, @NotNull Gamep gamep);
}
