package com.gen.p172mh.webapp_extensions.views.player.custom;

/* renamed from: com.gen.mh.webapp_extensions.views.player.custom.g */
/* loaded from: classes4.dex */
public interface AbstractC5658g {
    boolean isCanPlay();

    boolean isCanPreview();

    void jumpToVip();

    void onAdsCLick();

    void onBackClick(boolean z, boolean z2);

    void onClarityChange(int i);

    void onClarityClick(C5665k kVar);

    void onCollectClick(boolean z);

    void onErrorClick();

    void onOtherAdsCLick();

    void onPrepared(int i);

    void onRefresh(long j);

    void onShareClick();

    void onSpeedChange(int i);

    void onSpeedClick();

    String provideResource(int i);

    void requestPreview(int i, int i2);

    void sendVideoScreen(boolean z);

    void setStatus(int i);
}
