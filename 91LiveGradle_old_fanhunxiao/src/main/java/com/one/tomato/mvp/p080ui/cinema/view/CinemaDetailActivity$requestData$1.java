package com.one.tomato.mvp.p080ui.cinema.view;

import p114io.reactivex.disposables.Disposable;
import p114io.reactivex.functions.Consumer;

/* access modifiers changed from: package-private */
/* renamed from: com.one.tomato.mvp.ui.cinema.view.CinemaDetailActivity$requestData$1 */
/* compiled from: CinemaDetailActivity.kt */
public final class CinemaDetailActivity$requestData$1<T> implements Consumer<Disposable> {
    final /* synthetic */ CinemaDetailActivity this$0;

    CinemaDetailActivity$requestData$1(CinemaDetailActivity cinemaDetailActivity) {
        this.this$0 = cinemaDetailActivity;
    }

    public final void accept(Disposable disposable) {
        this.this$0.showDialog();
    }
}
