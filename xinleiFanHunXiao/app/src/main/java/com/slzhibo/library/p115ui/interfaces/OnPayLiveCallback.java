package com.slzhibo.library.p115ui.interfaces;

import android.view.View;
import com.slzhibo.library.model.RelationLastLiveEntity;

/* renamed from: com.slzhibo.library.ui.interfaces.OnPayLiveCallback */
/* loaded from: classes10.dex */
public interface OnPayLiveCallback {
    void onPayCancelListener();

    void onPayEnterClickListener(View view);

    void onPayExitClickListener();

    void onPayLiveInfoSubmit(String str, String str2, String str3, String str4, RelationLastLiveEntity relationLastLiveEntity);
}
