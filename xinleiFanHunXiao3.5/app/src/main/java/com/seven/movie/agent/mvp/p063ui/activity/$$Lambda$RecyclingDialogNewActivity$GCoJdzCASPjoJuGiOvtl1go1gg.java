package com.seven.movie.agent.mvp.p063ui.activity;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.ObservableTransformer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import me.jessyan.rxerrorhandler.handler.RetryWithDelay;

/* compiled from: lambda */
/* renamed from: com.seven.movie.agent.mvp.ui.activity.-$$Lambda$RecyclingDialogNewActivity$GCoJdzCASPjoJuGiOv-tl1go1gg  reason: invalid class name */
/* loaded from: classes9.dex */
public final /* synthetic */ class $$Lambda$RecyclingDialogNewActivity$GCoJdzCASPjoJuGiOvtl1go1gg implements ObservableTransformer {
    public static final /* synthetic */ $$Lambda$RecyclingDialogNewActivity$GCoJdzCASPjoJuGiOvtl1go1gg INSTANCE = new $$Lambda$RecyclingDialogNewActivity$GCoJdzCASPjoJuGiOvtl1go1gg();

    private /* synthetic */ $$Lambda$RecyclingDialogNewActivity$GCoJdzCASPjoJuGiOvtl1go1gg() {
    }

    @Override // io.reactivex.ObservableTransformer
    public final ObservableSource apply(Observable observable) {
        ObservableSource observeOn;
        observeOn = observable.subscribeOn(Schedulers.m107io()).retryWhen(new RetryWithDelay(2, 2)).observeOn(AndroidSchedulers.mainThread());
        return observeOn;
    }
}
