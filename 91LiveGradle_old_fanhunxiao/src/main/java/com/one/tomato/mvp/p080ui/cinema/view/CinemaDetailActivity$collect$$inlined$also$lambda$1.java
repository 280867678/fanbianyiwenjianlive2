package com.one.tomato.mvp.p080ui.cinema.view;

import com.one.tomato.entity.PostList;
import p114io.reactivex.disposables.Disposable;
import p114io.reactivex.functions.Consumer;

/* access modifiers changed from: package-private */
/* renamed from: com.one.tomato.mvp.ui.cinema.view.CinemaDetailActivity$collect$$inlined$also$lambda$1 */
/* compiled from: CinemaDetailActivity.kt */
public final class CinemaDetailActivity$collect$$inlined$also$lambda$1<T> implements Consumer<Disposable> {
    final /* synthetic */ CinemaDetailActivity this$0;

    CinemaDetailActivity$collect$$inlined$also$lambda$1(CinemaDetailActivity cinemaDetailActivity, PostList postList) {
        this.this$0 = cinemaDetailActivity;
    }

    public final void accept(Disposable disposable) {
        this.this$0.showWaitingDialog();
    }
}
