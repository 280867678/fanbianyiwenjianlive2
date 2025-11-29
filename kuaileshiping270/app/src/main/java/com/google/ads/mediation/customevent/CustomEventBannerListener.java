package com.google.ads.mediation.customevent;

import android.view.View;
import androidx.annotation.RecentlyNonNull;

@Deprecated
/* loaded from: classes6.dex */
public interface CustomEventBannerListener extends CustomEventListener {
    void onClick();

    void onReceivedAd(@RecentlyNonNull View view);
}
