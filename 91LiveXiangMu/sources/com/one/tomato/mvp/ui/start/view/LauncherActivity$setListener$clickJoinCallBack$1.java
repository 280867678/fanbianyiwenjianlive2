package com.one.tomato.mvp.ui.start.view;

import com.one.tomato.mvp.ui.main.MainTabActivity;
import com.one.tomato.utils.PreferencesUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: LauncherActivity.kt */
/* loaded from: classes3.dex */
final class LauncherActivity$setListener$clickJoinCallBack$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ LauncherActivity this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LauncherActivity$setListener$clickJoinCallBack$1(LauncherActivity launcherActivity) {
        super(0);
        this.this$0 = launcherActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final void invoke2() {
        PreferencesUtil.getInstance().putBoolean("Launcher", true);
        MainTabActivity.Companion companion = MainTabActivity.Companion;
        companion.startActivity(this.this$0, companion.getTAB_ITEM_LIVE());
    }
}
