package pro.dxys.ad.listener;

import android.view.View;

/* loaded from: classes5.dex */
public interface OnAdSdkBannerListener {
    void onAdClick();

    void onAdClose();

    void onAdShow();

    void onError(String str);

    void onLoaded(View view);
}
