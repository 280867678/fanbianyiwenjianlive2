package com.zackratos.ultimatebarx.ultimatebarx.core;

import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.Toolbar;
import com.zackratos.ultimatebarx.ultimatebarx.UltimateBarX;

/* compiled from: Core.kt */
/* loaded from: classes2.dex */
public final class CoreKt$addStatusBarTopPadding$1 implements Runnable {
    public final /* synthetic */ View $this_addStatusBarTopPadding;

    /* renamed from: a */
    public final /* synthetic */ ViewGroup.LayoutParams f35073a;

    @Override // java.lang.Runnable
    public final void run() {
        this.f35073a.height = ((Toolbar) this.$this_addStatusBarTopPadding).getHeight() + UltimateBarX.m6262b();
        ((Toolbar) this.$this_addStatusBarTopPadding).setLayoutParams(this.f35073a);
    }
}
