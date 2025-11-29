package com.seven.movie.game.mvp.presenter;

import android.os.Bundle;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.commonsdk.core.RouterHub.GameComponent;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.game.bean.GameBookMarkp;
import com.seven.movie.commonservice.game.service.GameModelService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.game.mvp.contract.GameCenterSecondListContract$Model;
import com.seven.movie.game.mvp.contract.GameCenterSecondListContract$View;
import io.reactivex.ObservableTransformer;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\u001c\u0010\u000b\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u000f\u001a\u00020\bJ\u001f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0002\u0010\u0013J\u0012\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\u0006\u0010\u0018\u001a\u00020\u0015R\u000e\u0010\u0007\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u000e¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/seven/movie/game/mvp/presenter/GameCenterSecondListPresenter;", "Lcom/seven/movie/common/base/HLWBasePresenter;", "Lcom/seven/movie/game/mvp/contract/GameCenterSecondListContract$Model;", "Lcom/seven/movie/game/mvp/contract/GameCenterSecondListContract$View;", "model", "rootView", "(Lcom/seven/movie/game/mvp/contract/GameCenterSecondListContract$Model;Lcom/seven/movie/game/mvp/contract/GameCenterSecondListContract$View;)V", "bookMarkId", "", "gameModelService", "Lcom/seven/movie/commonservice/game/service/GameModelService;", "getPosition", "datas", "", "Lcom/seven/movie/commonservice/game/bean/GameBookMarkp;", "position", "getTitles", "", "", "(Ljava/util/List;)[Ljava/lang/String;", "init", "", "dataBundle", "Landroid/os/Bundle;", "requestSmallIconGroup", "module_game_hlwRelease"}, k = 1, mv = {1, 4, 0})
@FragmentScope
public final class GameCenterSecondListPresenter extends HLWBasePresenter<GameCenterSecondListContract$Model, GameCenterSecondListContract$View> {
    private int bookMarkId;
    private GameModelService gameModelService;

    @Inject
    public GameCenterSecondListPresenter(@NotNull GameCenterSecondListContract$Model gameCenterSecondListContract$Model, @NotNull GameCenterSecondListContract$View gameCenterSecondListContract$View) {
        Intrinsics.checkNotNullParameter(gameCenterSecondListContract$Model, "model");
        Intrinsics.checkNotNullParameter(gameCenterSecondListContract$View, "rootView");
        super(gameCenterSecondListContract$Model, gameCenterSecondListContract$View);
        gameCenterSecondListContract$Model = ARouterUtils.convertServiceForUri(GameComponent.GAME_CENTER_MODEL_SERVICE);
        Intrinsics.checkNotNullExpressionValue(gameCenterSecondListContract$Model, "ARouterUtils.convertServ…AME_CENTER_MODEL_SERVICE)");
        this.gameModelService = (GameModelService) gameCenterSecondListContract$Model;
    }

    public void init(@Nullable Bundle bundle) {
        super.init(bundle);
        int i = 0;
        if (bundle != null) {
            i = bundle.getInt(ApiConstant.GAME_BOOK_MARK_ID, 0);
        }
        this.bookMarkId = i;
        requestSmallIconGroup();
    }

    public final void requestSmallIconGroup() {
        ((GameCenterSecondListContract$View) this.mRootView).showLoadingView();
        GameModelService gameModelService = this.gameModelService;
        ObservableTransformer composeNoLoading = composeNoLoading();
        Intrinsics.checkNotNullExpressionValue(composeNoLoading, "composeNoLoading()");
        gameModelService.queryHomePageDetailForSmallGroup(composeNoLoading, new GameCenterSecondListPresenter$requestSmallIconGroup$1(this), this.bookMarkId);
    }

    @NotNull
    public final String[] getTitles(@NotNull List<GameBookMarkp> list) {
        Intrinsics.checkNotNullParameter(list, "datas");
        int size = list.size();
        String[] strArr = new String[size];
        for (int i = 0; i < size; i++) {
            strArr[i] = ((GameBookMarkp) list.get(i)).getGroupName();
        }
        return strArr;
    }

    public final int getPosition(@NotNull List<GameBookMarkp> list, int i) {
        Intrinsics.checkNotNullParameter(list, "datas");
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (((GameBookMarkp) list.get(i2)).getGroupId() == i) {
                return i2;
            }
        }
        return 0;
    }
}
