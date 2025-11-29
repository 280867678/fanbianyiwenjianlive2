package com.seven.movie.pay.mvp.presenter;

import android.view.View;
import android.view.View.OnClickListener;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$VipPayPresenter$7$yxfLFC5xB5dsGIrRSPKw2JA1VPI implements OnClickListener {
    private final /* synthetic */ VipPayPresenter$7 f$0;
    private final /* synthetic */ int f$1;
    private final /* synthetic */ int f$2;

    public /* synthetic */ -$$Lambda$VipPayPresenter$7$yxfLFC5xB5dsGIrRSPKw2JA1VPI(VipPayPresenter$7 vipPayPresenter$7, int i, int i2) {
        this.f$0 = vipPayPresenter$7;
        this.f$1 = i;
        this.f$2 = i2;
    }

    public final void onClick(View view) {
        this.f$0.lambda$onErrorHandlerMsg$0$VipPayPresenter$7(this.f$1, this.f$2, view);
    }
}
