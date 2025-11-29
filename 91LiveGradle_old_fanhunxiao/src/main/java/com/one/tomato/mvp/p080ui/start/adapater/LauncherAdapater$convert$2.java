package com.one.tomato.mvp.p080ui.start.adapater;

import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Functions;

/* renamed from: com.one.tomato.mvp.ui.start.adapater.LauncherAdapater$convert$2 */
/* compiled from: LauncherAdapater.kt */
final class LauncherAdapater$convert$2 implements View.OnClickListener {
    final /* synthetic */ LauncherAdapater this$0;

    LauncherAdapater$convert$2(LauncherAdapater launcherAdapater) {
        this.this$0 = launcherAdapater;
    }

    public final void onClick(View view) {
        Functions access$getClickJoin$p = LauncherAdapater.access$getClickJoin$p(this.this$0);
        if (access$getClickJoin$p != null) {
            Unit unit = (Unit) access$getClickJoin$p.invoke();
        }
    }
}
