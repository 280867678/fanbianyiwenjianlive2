package com.slzhibo.library.ui.activity.home;

import com.slzhibo.library.model.CountryCodeEntity;
import com.slzhibo.library.ui.view.dialog.BottomDialogUtils.CountryCodeListener;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$AnchorAuthActivity$s_yWDc_VvQY-JlUmmNCCircoEgA implements CountryCodeListener {
    private final /* synthetic */ AnchorAuthActivity f$0;

    public /* synthetic */ -$$Lambda$AnchorAuthActivity$s_yWDc_VvQY-JlUmmNCCircoEgA(AnchorAuthActivity anchorAuthActivity) {
        this.f$0 = anchorAuthActivity;
    }

    public final void onCountryCodeListener(CountryCodeEntity countryCodeEntity, int i) {
        this.f$0.lambda$showPhoneCountryCodeDialog$5$AnchorAuthActivity(countryCodeEntity, i);
    }
}
