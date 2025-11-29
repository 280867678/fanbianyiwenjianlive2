package com.seven.movie.player.mvp.p099ui.widget;

import com.seven.movie.commonres.widget.SwitchButton;
import com.seven.movie.commonservice.cache.session.SessionManager;

/* compiled from: lambda */
/* renamed from: com.seven.movie.player.mvp.ui.widget.-$$Lambda$VideoSettingView$fCgi4MYD1qtMChCwT-FW_z-eHag  reason: invalid class name */
/* loaded from: classes3.dex */
public final /* synthetic */ class $$Lambda$VideoSettingView$fCgi4MYD1qtMChCwTFW_zeHag implements SwitchButton.OnCheckedChangeListener {
    public static final /* synthetic */ $$Lambda$VideoSettingView$fCgi4MYD1qtMChCwTFW_zeHag INSTANCE = new $$Lambda$VideoSettingView$fCgi4MYD1qtMChCwTFW_zeHag();

    private /* synthetic */ $$Lambda$VideoSettingView$fCgi4MYD1qtMChCwTFW_zeHag() {
    }

    @Override // com.seven.movie.commonres.widget.SwitchButton.OnCheckedChangeListener
    public final void onCheckedChanged(SwitchButton switchButton, boolean z) {
        SessionManager.getDefault().putCommonCache("settingSkip", r2 ? "1" : "0");
    }
}
