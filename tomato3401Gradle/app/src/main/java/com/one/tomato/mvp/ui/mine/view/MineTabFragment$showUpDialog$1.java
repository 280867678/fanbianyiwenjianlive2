package com.one.tomato.mvp.ui.mine.view;

import com.one.tomato.dialog.UpNotifyDialog;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MineTabFragment.kt */
/* loaded from: classes3.dex */
final class MineTabFragment$showUpDialog$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ UpNotifyDialog $dialog;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MineTabFragment$showUpDialog$1(UpNotifyDialog upNotifyDialog) {
        super(0);
        this.$dialog = upNotifyDialog;
    }

    @Override // kotlin.jvm.functions.Function0
    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final void invoke2() {
        this.$dialog.dismiss();
    }
}
