package com.one.tomato.mvp.p080ui.game.presenter;

import com.one.tomato.mvp.base.presenter.MvpBasePresenter;
import com.one.tomato.mvp.net.ApiImplService;
import com.one.tomato.mvp.p080ui.game.impl.IGameContact;
import com.one.tomato.mvp.p080ui.game.impl.IGameContact$IGameView;
import com.one.tomato.utils.RxUtils;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.one.tomato.mvp.ui.game.presenter.GamePresenter */
/* compiled from: GamePresenter.kt */
public final class GamePresenter extends MvpBasePresenter<IGameContact$IGameView> implements IGameContact {
    @Override // com.one.tomato.mvp.base.presenter.MvpBasePresenter
    public void onCreate() {
    }

    public static final /* synthetic */ IGameContact$IGameView access$getMView$p(GamePresenter gamePresenter) {
        return (IGameContact$IGameView) gamePresenter.getMView();
    }

    public void requestGameTypeList(HashMap<String, Object> hashMap) {
        Intrinsics.checkParameterIsNotNull(hashMap, "map");
        ApiImplService.Companion.getApiImplService().requestGameCenterList(hashMap).compose(RxUtils.bindToLifecycler(getLifecycleProvider())).compose(RxUtils.schedulersTransformer()).subscribe(new GamePresenter$requestGameTypeList$1(this));
    }
}
