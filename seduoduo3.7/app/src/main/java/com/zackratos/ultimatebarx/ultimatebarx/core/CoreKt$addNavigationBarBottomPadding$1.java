package com.zackratos.ultimatebarx.ultimatebarx.core;

import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.Toolbar;
import com.zackratos.ultimatebarx.ultimatebarx.UltimateBarX;

/* compiled from: Core.kt */
/* loaded from: classes2.dex */
public final class CoreKt$addNavigationBarBottomPadding$1 implements Runnable {
    public final /* synthetic */ View $this_addNavigationBarBottomPadding;

    /* renamed from: a */
    public final /* synthetic */ ViewGroup.LayoutParams f35071a;

    @Override // java.lang.Runnable
    public final void run() {
        this.f35071a.height = ((Toolbar) this.$this_addNavigationBarBottomPadding).getHeight() + UltimateBarX.m6270a();
        ((Toolbar) this.$this_addNavigationBarBottomPadding).setLayoutParams(this.f35071a);
    }
}
