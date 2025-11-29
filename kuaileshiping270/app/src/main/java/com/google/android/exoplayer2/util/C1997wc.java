package com.google.android.exoplayer2.util;

import android.text.TextUtils;
import com.google.android.exoplayer2.util.AbstractC1889tc;
import java.util.HashSet;
import java.util.Set;

/* renamed from: com.google.android.exoplayer2.util.wc */
/* loaded from: classes6.dex */
public final class C1997wc implements AbstractC1889tc {
    public final Set<String> OooOOO0 = new HashSet();
    public int OooOOO = 0;

    @Override // com.google.android.exoplayer2.util.AbstractC1889tc
    public final AbstractC1889tc.OooO00o OooO00o(AbstractC1499ig igVar) {
        if (!igVar.mo938a().equals(EnumC1430gg.USER_PROPERTY)) {
            return AbstractC1889tc.OooO00o;
        }
        String str = ((C1322dg) igVar.mo961f()).OooO0Oo;
        if (TextUtils.isEmpty(str)) {
            return AbstractC1889tc.OooOO0;
        }
        int i = this.OooOOO;
        this.OooOOO = i + 1;
        if (i >= 200) {
            return AbstractC1889tc.OooOO0O;
        }
        if (!this.OooOOO0.contains(str) && this.OooOOO0.size() >= 100) {
            return AbstractC1889tc.OooOO0o;
        }
        this.OooOOO0.add(str);
        return AbstractC1889tc.OooO00o;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1889tc
    /* renamed from: a */
    public final void mo945a() {
        this.OooOOO0.clear();
        this.OooOOO = 0;
    }
}
