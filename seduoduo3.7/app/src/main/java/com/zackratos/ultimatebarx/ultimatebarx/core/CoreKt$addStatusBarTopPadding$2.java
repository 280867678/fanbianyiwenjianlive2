package com.zackratos.ultimatebarx.ultimatebarx.core;

import android.view.View;
import android.view.ViewGroup;
import com.zackratos.ultimatebarx.ultimatebarx.UltimateBarX;

/* compiled from: Core.kt */
/* loaded from: classes2.dex */
public final class CoreKt$addStatusBarTopPadding$2 implements Runnable {
    public final /* synthetic */ View $this_addStatusBarTopPadding;

    /* renamed from: a */
    public final /* synthetic */ ViewGroup.LayoutParams f35074a;

    @Override // java.lang.Runnable
    public final void run() {
        this.f35074a.height = this.$this_addStatusBarTopPadding.getHeight() + UltimateBarX.m6262b();
        this.$this_addStatusBarTopPadding.setLayoutParams(this.f35074a);
    }
}
