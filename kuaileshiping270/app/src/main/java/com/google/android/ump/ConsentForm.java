package com.google.android.ump;

import android.app.Activity;
import androidx.annotation.Nullable;

/* loaded from: classes6.dex */
public interface ConsentForm {

    /* loaded from: classes6.dex */
    public interface OnConsentFormDismissedListener {
        void onConsentFormDismissed(@Nullable FormError formError);
    }

    void show(Activity activity, OnConsentFormDismissedListener onConsentFormDismissedListener);
}
