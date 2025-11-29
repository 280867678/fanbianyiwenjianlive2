package com.seven.movie.player.mvp.p099ui.widget;

import com.seven.movie.commonres.widget.SwitchButton;
import com.seven.movie.commonservice.cache.session.SessionManager;

/* compiled from: lambda */
/* renamed from: com.seven.movie.player.mvp.ui.widget.-$$Lambda$VideoSettingView$olsRpoalMrhTF1Y8EJ0FYZ412h0  reason: invalid class name */
/* loaded from: classes2.dex */
public final /* synthetic */ class $$Lambda$VideoSettingView$olsRpoalMrhTF1Y8EJ0FYZ412h0 implements SwitchButton.OnCheckedChangeListener {
    public static final /* synthetic */ $$Lambda$VideoSettingView$olsRpoalMrhTF1Y8EJ0FYZ412h0 INSTANCE = new $$Lambda$VideoSettingView$olsRpoalMrhTF1Y8EJ0FYZ412h0();

    private /* synthetic */ $$Lambda$VideoSettingView$olsRpoalMrhTF1Y8EJ0FYZ412h0() {
    }

    @Override // com.seven.movie.commonres.widget.SwitchButton.OnCheckedChangeListener
    public final void onCheckedChanged(SwitchButton switchButton, boolean z) {
        SessionManager.getDefault().putCommonCache("settingContinue", r2 ? "1" : "0");
    }
}
