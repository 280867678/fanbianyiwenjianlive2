package com.seven.movie.game.mvp.presenter;

import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.common.NetModelCallback.-CC;
import com.seven.movie.commonservice.game.bean.GameBookMarkListp;
import com.seven.movie.game.mvp.contract.GameCenterSecondListContract$View;
import java.util.Collection;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016J\u0012\u0010\u0007\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\t"}, d2 = {"com/seven/movie/game/mvp/presenter/GameCenterSecondListPresenter$requestSmallIconGroup$1", "Lcom/seven/movie/commonservice/common/NetModelCallback;", "Lcom/seven/movie/commonservice/game/bean/GameBookMarkListp;", "onFail", "", "code", "", "onSuccess", "datas", "module_game_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class GameCenterSecondListPresenter$requestSmallIconGroup$1 implements NetModelCallback<GameBookMarkListp> {
    final /* synthetic */ GameCenterSecondListPresenter this$0;

    public /* synthetic */ void onError(Throwable th) {
        -CC.$default$onError(this, th);
    }

    GameCenterSecondListPresenter$requestSmallIconGroup$1(GameCenterSecondListPresenter gameCenterSecondListPresenter) {
        this.this$0 = gameCenterSecondListPresenter;
    }

    public void onSuccess(@Nullable GameBookMarkListp gameBookMarkListp) {
        ((GameCenterSecondListContract$View) this.this$0.mRootView).hiddenLoading();
        if (gameBookMarkListp != null) {
            Object obj;
            Collection list = gameBookMarkListp.getList();
            if (list != null) {
                if (!list.isEmpty()) {
                    obj = null;
                    if (obj != null) {
                        ((GameCenterSecondListContract$View) this.this$0.mRootView).initFragment(gameBookMarkListp.getList(), this.this$0.bookMarkId, gameBookMarkListp.getSelectGroupId());
                        return;
                    }
                }
            }
            obj = 1;
            if (obj != null) {
                ((GameCenterSecondListContract$View) this.this$0.mRootView).initFragment(gameBookMarkListp.getList(), this.this$0.bookMarkId, gameBookMarkListp.getSelectGroupId());
                return;
            }
        }
        ((GameCenterSecondListContract$View) this.this$0.mRootView).showEmptyView();
    }

    public void onFail(@Nullable String str) {
        ((GameCenterSecondListContract$View) this.this$0.mRootView).showErrorView();
    }
}
