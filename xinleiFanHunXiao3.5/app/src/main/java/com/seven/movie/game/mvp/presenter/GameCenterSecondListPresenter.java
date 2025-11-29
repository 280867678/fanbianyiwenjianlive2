package com.seven.movie.game.mvp.presenter;

import android.os.Bundle;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.game.bean.GameBookMarkListp;
import com.seven.movie.commonservice.game.bean.GameBookMarkp;
import com.seven.movie.commonservice.game.service.GameModelService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.game.mvp.contract.GameCenterSecondListContract;
import io.reactivex.ObservableTransformer;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@FragmentScope
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\u001c\u0010\u000b\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u000f\u001a\u00020\bJ\u001f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0002\u0010\u0013J\u0012\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\u0006\u0010\u0018\u001a\u00020\u0015R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0019"}, m104d2 = {"Lcom/seven/movie/game/mvp/presenter/GameCenterSecondListPresenter;", "Lcom/seven/movie/common/base/HLWBasePresenter;", "Lcom/seven/movie/game/mvp/contract/GameCenterSecondListContract$Model;", "Lcom/seven/movie/game/mvp/contract/GameCenterSecondListContract$View;", "model", "rootView", "(Lcom/seven/movie/game/mvp/contract/GameCenterSecondListContract$Model;Lcom/seven/movie/game/mvp/contract/GameCenterSecondListContract$View;)V", "bookMarkId", "", "gameModelService", "Lcom/seven/movie/commonservice/game/service/GameModelService;", "getPosition", "datas", "", "Lcom/seven/movie/commonservice/game/bean/GameBookMarkp;", "position", "getTitles", "", "", "(Ljava/util/List;)[Ljava/lang/String;", "init", "", "dataBundle", "Landroid/os/Bundle;", "requestSmallIconGroup", "module_game_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes12.dex */
public final class GameCenterSecondListPresenter extends HLWBasePresenter<GameCenterSecondListContract.Model, GameCenterSecondListContract.View> {
    private int bookMarkId;
    private GameModelService gameModelService;

    public static final /* synthetic */ GameCenterSecondListContract.View access$getMRootView$p(GameCenterSecondListPresenter gameCenterSecondListPresenter) {
        return (GameCenterSecondListContract.View) gameCenterSecondListPresenter.mRootView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public GameCenterSecondListPresenter(@NotNull GameCenterSecondListContract.Model model, @NotNull GameCenterSecondListContract.View rootView) {
        super(model, rootView);
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Object convertServiceForUri = ARouterUtils.convertServiceForUri(RouterHub.GameComponent.GAME_CENTER_MODEL_SERVICE);
        Intrinsics.checkNotNullExpressionValue(convertServiceForUri, "ARouterUtils.convertServ…AME_CENTER_MODEL_SERVICE)");
        this.gameModelService = (GameModelService) convertServiceForUri;
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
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
        ((GameCenterSecondListContract.View) this.mRootView).showLoadingView();
        GameModelService gameModelService = this.gameModelService;
        ObservableTransformer<T, T> composeNoLoading = composeNoLoading();
        Intrinsics.checkNotNullExpressionValue(composeNoLoading, "composeNoLoading()");
        gameModelService.queryHomePageDetailForSmallGroup(composeNoLoading, new NetModelCallback<GameBookMarkListp>() { // from class: com.seven.movie.game.mvp.presenter.GameCenterSecondListPresenter$requestSmallIconGroup$1
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str, String str2) {
                NetModelCallback.CC.$default$onFail(this, str, str2);
            }

            public void onSuccess(@Nullable GameBookMarkListp gameBookMarkListp) {
                int i;
                GameCenterSecondListPresenter.access$getMRootView$p(GameCenterSecondListPresenter.this).hiddenLoading();
                if (gameBookMarkListp != null) {
                    List<GameBookMarkp> list = gameBookMarkListp.getList();
                    if (!(list == null || list.isEmpty())) {
                        GameCenterSecondListContract.View access$getMRootView$p = GameCenterSecondListPresenter.access$getMRootView$p(GameCenterSecondListPresenter.this);
                        List<GameBookMarkp> list2 = gameBookMarkListp.getList();
                        i = GameCenterSecondListPresenter.this.bookMarkId;
                        access$getMRootView$p.initFragment(list2, i, gameBookMarkListp.getSelectGroupId());
                        return;
                    }
                }
                GameCenterSecondListPresenter.access$getMRootView$p(GameCenterSecondListPresenter.this).showEmptyView();
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(@Nullable String str) {
                GameCenterSecondListPresenter.access$getMRootView$p(GameCenterSecondListPresenter.this).showErrorView();
            }
        }, this.bookMarkId);
    }

    @NotNull
    public final String[] getTitles(@NotNull List<GameBookMarkp> datas) {
        Intrinsics.checkNotNullParameter(datas, "datas");
        int size = datas.size();
        String[] strArr = new String[size];
        for (int i = 0; i < size; i++) {
            strArr[i] = datas.get(i).getGroupName();
        }
        return strArr;
    }

    public final int getPosition(@NotNull List<GameBookMarkp> datas, int i) {
        Intrinsics.checkNotNullParameter(datas, "datas");
        int size = datas.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (datas.get(i2).getGroupId() == i) {
                return i2;
            }
        }
        return 0;
    }
}
