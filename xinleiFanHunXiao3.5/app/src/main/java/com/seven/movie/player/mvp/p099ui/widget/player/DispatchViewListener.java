package com.seven.movie.player.mvp.p099ui.widget.player;

import android.view.View;

/* renamed from: com.seven.movie.player.mvp.ui.widget.player.DispatchViewListener */
/* loaded from: classes3.dex */
public interface DispatchViewListener {
    boolean isNoVip();

    void onFinishScroll(boolean z);

    void onStartScroll();

    View provideClose();

    View provideNoVipClose();

    View providePause();

    View provideTargetView();

    View provideVipBtn();

    void refreshPosition(int i, boolean z);
}
