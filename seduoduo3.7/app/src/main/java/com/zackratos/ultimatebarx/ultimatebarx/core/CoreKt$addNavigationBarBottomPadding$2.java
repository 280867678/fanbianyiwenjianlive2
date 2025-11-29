package com.zackratos.ultimatebarx.ultimatebarx.core;

import android.view.View;
import android.view.ViewGroup;
import com.zackratos.ultimatebarx.ultimatebarx.UltimateBarX;

/* compiled from: Core.kt */
/* loaded from: classes2.dex */
public final class CoreKt$addNavigationBarBottomPadding$2 implements Runnable {
    public final /* synthetic */ View $this_addNavigationBarBottomPadding;

    /* renamed from: a */
    public final /* synthetic */ ViewGroup.LayoutParams f35072a;

    @Override // java.lang.Runnable
    public final void run() {
        this.f35072a.height = this.$this_addNavigationBarBottomPadding.getHeight() + UltimateBarX.m6270a();
        this.$this_addNavigationBarBottomPadding.setLayoutParams(this.f35072a);
    }
}
