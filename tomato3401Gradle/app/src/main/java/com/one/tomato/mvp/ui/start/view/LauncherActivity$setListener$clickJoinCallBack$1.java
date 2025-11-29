package com.one.tomato.mvp.ui.start.view;

import android.content.Context;
import com.one.tomato.ui.MainTabActivity;
import com.one.tomato.utils.PreferencesUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: LauncherActivity.kt */
/* loaded from: classes3.dex */
public final class LauncherActivity$setListener$clickJoinCallBack$1 extends Lambda implements Function0<Unit> {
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
        Context mContext;
        PreferencesUtil.getInstance().putBoolean("Launcher_333", false);
        mContext = this.this$0.getMContext();
        MainTabActivity.startActivity(mContext, 0);
    }
}
