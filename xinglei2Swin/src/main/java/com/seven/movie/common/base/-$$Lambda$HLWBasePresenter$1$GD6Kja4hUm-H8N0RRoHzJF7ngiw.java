package com.seven.movie.common.base;

import com.jess.arms.mvp.IView;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$HLWBasePresenter$1$GD6Kja4hUm-H8N0RRoHzJF7ngiw implements Consumer {
    private final /* synthetic */ boolean f$0;
    private final /* synthetic */ IView f$1;

    public /* synthetic */ -$$Lambda$HLWBasePresenter$1$GD6Kja4hUm-H8N0RRoHzJF7ngiw(boolean z, IView iView) {
        this.f$0 = z;
        this.f$1 = iView;
    }

    public final void accept(Object obj) {
        HLWBasePresenter$1.lambda$apply$0(this.f$0, this.f$1, (Disposable) obj);
    }
}
