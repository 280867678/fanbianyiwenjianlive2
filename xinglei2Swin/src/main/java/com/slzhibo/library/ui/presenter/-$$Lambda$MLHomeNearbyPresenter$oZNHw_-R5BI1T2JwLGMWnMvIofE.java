package com.slzhibo.library.ui.presenter;

import com.slzhibo.library.http.bean.HttpResultPageModel;
import io.reactivex.functions.BiFunction;
import java.util.List;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$MLHomeNearbyPresenter$oZNHw_-R5BI1T2JwLGMWnMvIofE implements BiFunction {
    private final /* synthetic */ MLHomeNearbyPresenter f$0;

    public /* synthetic */ -$$Lambda$MLHomeNearbyPresenter$oZNHw_-R5BI1T2JwLGMWnMvIofE(MLHomeNearbyPresenter mLHomeNearbyPresenter) {
        this.f$0 = mLHomeNearbyPresenter;
    }

    public final Object apply(Object obj, Object obj2) {
        return this.f$0.lambda$initObservableZip$0$MLHomeNearbyPresenter((HttpResultPageModel) obj, (List) obj2);
    }
}
