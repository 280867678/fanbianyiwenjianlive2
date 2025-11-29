package com.seven.movie.dialog.app.service;

import android.app.Activity;
import android.view.View;
import android.view.View.OnClickListener;
import com.seven.movie.dialog.app.service.PopupWindowServiceImpl.AnonymousClass15;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$PopupWindowServiceImpl$15$MUGx5pdrmXLmYCrBL8JO-3CU0_A implements Runnable {
    private final /* synthetic */ AnonymousClass15 f$0;
    private final /* synthetic */ Activity f$1;
    private final /* synthetic */ View f$2;
    private final /* synthetic */ OnClickListener f$3;

    public /* synthetic */ -$$Lambda$PopupWindowServiceImpl$15$MUGx5pdrmXLmYCrBL8JO-3CU0_A(AnonymousClass15 anonymousClass15, Activity activity, View view, OnClickListener onClickListener) {
        this.f$0 = anonymousClass15;
        this.f$1 = activity;
        this.f$2 = view;
        this.f$3 = onClickListener;
    }

    public final void run() {
        this.f$0.lambda$onRemoved$0$PopupWindowServiceImpl$15(this.f$1, this.f$2, this.f$3);
    }
}
