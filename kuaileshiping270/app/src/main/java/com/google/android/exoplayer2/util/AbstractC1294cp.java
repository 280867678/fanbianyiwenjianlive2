package com.google.android.exoplayer2.util;

import androidx.annotation.AbstractC0031Px;
import com.google.android.material.tabs.TabLayout;

/* renamed from: com.google.android.exoplayer2.util.cp */
/* loaded from: classes6.dex */
public abstract class AbstractC1294cp {
    public static final int OooO0Oo = -1;
    public static final OooO00o OooO0o0 = new OooO00o(null);
    public int OooO00o;
    public int OooO0O0;
    public TabLayout OooO0OO;

    /* renamed from: com.google.android.exoplayer2.util.cp$OooO00o */
    /* loaded from: classes6.dex */
    public static final class OooO00o {
        public OooO00o() {
        }

        public final int OooO00o() {
            return AbstractC1294cp.OooO0Oo;
        }

        public /* synthetic */ OooO00o(C1728ow owVar) {
            this();
        }
    }

    public final AbstractC1294cp OooO(@AbstractC0031Px int i) {
        this.OooO00o = i;
        return this;
    }

    public abstract void OooO0O0();

    public final void OooO0OO(TabLayout tabLayout) {
        C1907tw.OooO0o(tabLayout, "tabLayout");
        this.OooO0OO = tabLayout;
        tabLayout.getContext();
    }

    public final int OooO0Oo() {
        return this.OooO0O0;
    }

    public final int OooO0o() {
        return this.OooO00o;
    }

    public final TabLayout OooO0o0() {
        return this.OooO0OO;
    }

    public final AbstractC1294cp OooO0oO(@AbstractC0031Px int i) {
        this.OooO0O0 = i;
        return this;
    }

    public final void OooO0oo(int i) {
        this.OooO0O0 = i;
    }
}
