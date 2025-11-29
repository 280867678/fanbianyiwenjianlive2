package com.google.android.exoplayer2.util;

import android.text.TextUtils;
import com.google.android.exoplayer2.util.AbstractC1889tc;
import com.google.android.exoplayer2.util.C1567kd;
import java.util.HashSet;
import java.util.Set;

/* renamed from: com.google.android.exoplayer2.util.sc */
/* loaded from: classes6.dex */
public final class C1852sc implements AbstractC1889tc {
    public final Set<Integer> OooOOO0 = new HashSet();
    public final Set<Integer> OooOOO = new HashSet();
    public final Set<String> OooOOOO = new HashSet();
    public final Set<Integer> OooOOOo = new HashSet();
    public final Set<Integer> OooOOo0 = new HashSet();

    public static boolean OooO0O0(C1567kd kdVar) {
        return kdVar.OooO0oO && !kdVar.OooO0oo;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1889tc
    public final AbstractC1889tc.OooO00o OooO00o(AbstractC1499ig igVar) {
        if (igVar.mo938a().equals(EnumC1430gg.FLUSH_FRAME)) {
            return new AbstractC1889tc.OooO00o(AbstractC1889tc.OooO0O0.DO_NOT_DROP, new C1602ld(new C1637md(this.OooOOO0.size(), this.OooOOO.isEmpty())));
        }
        if (!igVar.mo938a().equals(EnumC1430gg.ANALYTICS_EVENT)) {
            return AbstractC1889tc.OooO00o;
        }
        C1567kd kdVar = (C1567kd) igVar.mo961f();
        String str = kdVar.OooO0O0;
        int i = kdVar.OooO0OO;
        this.OooOOO0.add(Integer.valueOf(i));
        if (kdVar.OooO0Oo != C1567kd.OooO00o.CUSTOM) {
            if (this.OooOOo0.size() < 1000 || OooO0O0(kdVar)) {
                this.OooOOo0.add(Integer.valueOf(i));
                return AbstractC1889tc.OooO00o;
            }
            this.OooOOO.add(Integer.valueOf(i));
            return AbstractC1889tc.OooO0o0;
        } else if (TextUtils.isEmpty(str)) {
            this.OooOOO.add(Integer.valueOf(i));
            return AbstractC1889tc.OooO0OO;
        } else if (OooO0O0(kdVar) && !this.OooOOOo.contains(Integer.valueOf(i))) {
            this.OooOOO.add(Integer.valueOf(i));
            return AbstractC1889tc.OooO0o;
        } else if (this.OooOOOo.size() >= 1000 && !OooO0O0(kdVar)) {
            this.OooOOO.add(Integer.valueOf(i));
            return AbstractC1889tc.OooO0Oo;
        } else if (this.OooOOOO.contains(str) || this.OooOOOO.size() < 500) {
            this.OooOOOO.add(str);
            this.OooOOOo.add(Integer.valueOf(i));
            return AbstractC1889tc.OooO00o;
        } else {
            this.OooOOO.add(Integer.valueOf(i));
            return AbstractC1889tc.OooO0O0;
        }
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1889tc
    /* renamed from: a */
    public final void mo945a() {
        this.OooOOO0.clear();
        this.OooOOO.clear();
        this.OooOOOO.clear();
        this.OooOOOo.clear();
        this.OooOOo0.clear();
    }
}
