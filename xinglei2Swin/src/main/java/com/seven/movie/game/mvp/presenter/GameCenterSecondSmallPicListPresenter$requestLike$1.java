package com.seven.movie.game.mvp.presenter;

import android.widget.ImageView;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.common.NetModelCallback.-CC;
import com.seven.movie.commonservice.game.bean.GameLikep;
import com.seven.movie.commonservice.wallet.bean.Gamep;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016J\u0012\u0010\u0007\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\t"}, d2 = {"com/seven/movie/game/mvp/presenter/GameCenterSecondSmallPicListPresenter$requestLike$1", "Lcom/seven/movie/commonservice/common/NetModelCallback;", "Lcom/seven/movie/commonservice/game/bean/GameLikep;", "onFail", "", "code", "", "onSuccess", "data", "module_game_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class GameCenterSecondSmallPicListPresenter$requestLike$1 implements NetModelCallback<GameLikep> {
    final /* synthetic */ Gamep $gamep;
    final /* synthetic */ ImageView $ivLike;
    final /* synthetic */ GameCenterSecondSmallPicListPresenter this$0;

    public /* synthetic */ void onError(Throwable th) {
        -CC.$default$onError(this, th);
    }

    public void onFail(@Nullable String str) {
    }

    GameCenterSecondSmallPicListPresenter$requestLike$1(GameCenterSecondSmallPicListPresenter gameCenterSecondSmallPicListPresenter, ImageView imageView, Gamep gamep) {
        this.this$0 = gameCenterSecondSmallPicListPresenter;
        this.$ivLike = imageView;
        this.$gamep = gamep;
    }

    public void onSuccess(@Nullable GameLikep gameLikep) {
        GameCenterSecondSmallPicListPresenter.access$changeLike(this.this$0, this.$ivLike, gameLikep != null ? gameLikep.getLikeFlag() : null, this.$gamep);
    }
}
