package com.seven.movie.lvideo.mvp.presenter;

import com.jess.arms.mvp.IView;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$BaseLVideoPresenter$1$Y_BEz13QZ0MPvSx8Nm2Xl5DFqBs implements Consumer {
    private final /* synthetic */ boolean f$0;
    private final /* synthetic */ IView f$1;

    public /* synthetic */ -$$Lambda$BaseLVideoPresenter$1$Y_BEz13QZ0MPvSx8Nm2Xl5DFqBs(boolean z, IView iView) {
        this.f$0 = z;
        this.f$1 = iView;
    }

    public final void accept(Object obj) {
        BaseLVideoPresenter$1.lambda$apply$0(this.f$0, this.f$1, (Disposable) obj);
    }
}
