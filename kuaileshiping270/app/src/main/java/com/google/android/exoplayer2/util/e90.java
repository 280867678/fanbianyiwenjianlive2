package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.util.g90;
import java.io.IOException;

/* loaded from: classes6.dex */
public class e90 extends l90 {
    public e90(String str) {
        this.OooO0o = str;
    }

    @Override // com.google.android.exoplayer2.util.m90
    public String OooOoO() {
        return "#comment";
    }

    @Override // com.google.android.exoplayer2.util.m90
    public void OooOooO(Appendable appendable, int i, g90.OooO00o oooO00o) throws IOException {
        if (oooO00o.OooOOO0()) {
            OooOo(appendable, i, oooO00o);
        }
        appendable.append("<!--").append(o000oOoO()).append("-->");
    }

    @Override // com.google.android.exoplayer2.util.m90
    public void OooOooo(Appendable appendable, int i, g90.OooO00o oooO00o) {
    }

    public String o000oOoO() {
        return OoooO();
    }

    @Override // com.google.android.exoplayer2.util.m90
    public String toString() {
        return OooOoo0();
    }
}
