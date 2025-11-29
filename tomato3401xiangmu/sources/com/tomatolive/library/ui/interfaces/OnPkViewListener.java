package com.tomatolive.library.ui.interfaces;

import android.view.View;

/* loaded from: classes4.dex */
public interface OnPkViewListener {
    void onAttentionAnchor(String str, View view);

    void onEnterLiveRoom(String str);

    void onPkCountDownComplete();

    void onReadyPK(View view);

    void onShowPKRanking();
}
