package com.one.tomato.mvp.ui.start.view;

import com.one.tomato.mvp.ui.main.MainTabActivity;
import com.one.tomato.utils.PreferencesUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: LauncherActivity.kt */
/* loaded from: classes3.dex */
public final class LauncherActivity$setListener$clickJoinCallBack$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ LauncherActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LauncherActivity$setListener$clickJoinCallBack$1(LauncherActivity launcherActivity) {
        super(0);
        this.this$0 = launcherActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    /* renamed from: invoke */
    public final void invoke2() {
        PreferencesUtil.getInstance().putBoolean("Launcher", true);
        MainTabActivity.Companion companion = MainTabActivity.Companion;
        companion.startActivity(this.this$0, companion.getTAB_ITEM_LIVE());
    }
}
