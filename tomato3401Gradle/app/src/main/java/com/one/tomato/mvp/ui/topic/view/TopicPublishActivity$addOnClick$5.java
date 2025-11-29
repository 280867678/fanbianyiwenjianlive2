package com.one.tomato.mvp.ui.topic.view;

import android.widget.CompoundButton;
import com.one.tomato.utils.PreferencesUtil;

/* compiled from: TopicPublishActivity.kt */
/* loaded from: classes3.dex */
final class TopicPublishActivity$addOnClick$5 implements CompoundButton.OnCheckedChangeListener {
    public static final TopicPublishActivity$addOnClick$5 INSTANCE = new TopicPublishActivity$addOnClick$5();

    TopicPublishActivity$addOnClick$5() {
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        if (z) {
            PreferencesUtil.getInstance().putBoolean("publish_tip_check", true);
        } else {
            PreferencesUtil.getInstance().putBoolean("publish_tip_check", false);
        }
    }
}
