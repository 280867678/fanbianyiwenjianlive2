package com.slzhibo.library.p095ui.interfaces;

import android.view.View;

/* renamed from: com.slzhibo.library.ui.interfaces.OnPkViewListener */
public interface OnPkViewListener {
    void onAttentionAnchor(String str, View view);

    void onEnterLiveRoom(String str);

    void onPkCountDownComplete();

    void onReadyPK(View view);

    void onShowPKRanking();
}
