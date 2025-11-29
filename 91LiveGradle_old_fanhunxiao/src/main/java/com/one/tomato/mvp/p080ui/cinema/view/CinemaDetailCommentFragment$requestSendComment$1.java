package com.one.tomato.mvp.p080ui.cinema.view;

import p114io.reactivex.disposables.Disposable;
import p114io.reactivex.functions.Consumer;

/* access modifiers changed from: package-private */
/* renamed from: com.one.tomato.mvp.ui.cinema.view.CinemaDetailCommentFragment$requestSendComment$1 */
/* compiled from: CinemaDetailCommentFragment.kt */
public final class CinemaDetailCommentFragment$requestSendComment$1<T> implements Consumer<Disposable> {
    final /* synthetic */ CinemaDetailCommentFragment this$0;

    CinemaDetailCommentFragment$requestSendComment$1(CinemaDetailCommentFragment cinemaDetailCommentFragment) {
        this.this$0 = cinemaDetailCommentFragment;
    }

    public final void accept(Disposable disposable) {
        this.this$0.showDialog();
    }
}
