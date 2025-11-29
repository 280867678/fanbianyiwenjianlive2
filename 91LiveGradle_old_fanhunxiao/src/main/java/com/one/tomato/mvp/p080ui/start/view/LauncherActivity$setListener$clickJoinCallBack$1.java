package com.one.tomato.mvp.p080ui.start.view;

import com.one.tomato.mvp.p080ui.main.MainTabActivity;
import com.one.tomato.utils.PreferencesUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Functions;
import kotlin.jvm.internal.Lambda;

/* renamed from: com.one.tomato.mvp.ui.start.view.LauncherActivity$setListener$clickJoinCallBack$1 */
/* compiled from: LauncherActivity.kt */
final class LauncherActivity$setListener$clickJoinCallBack$1 extends Lambda implements Functions<Unit> {
    final /* synthetic */ LauncherActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    LauncherActivity$setListener$clickJoinCallBack$1(LauncherActivity launcherActivity) {
        super(0);
        this.this$0 = launcherActivity;
    }

    @Override // kotlin.jvm.functions.Functions
    public final void invoke() {
        PreferencesUtil.getInstance().putBoolean("Launcher", true);
        MainTabActivity.Companion companion = MainTabActivity.Companion;
        companion.startActivity(this.this$0, companion.getTAB_ITEM_LIVE());
    }
}
