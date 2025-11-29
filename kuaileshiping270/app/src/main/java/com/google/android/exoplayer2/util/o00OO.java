package com.google.android.exoplayer2.util;

import android.graphics.Path;
import com.google.android.exoplayer2.util.o00OOO0O;
import com.google.android.exoplayer2.util.o0OOOO0o;
import java.util.List;

/* loaded from: classes3.dex */
public class o00OO implements o00OO00O, o00OOO0O.OooO0O0 {
    public final String OooO0O0;
    public final boolean OooO0OO;
    public final o000OO00 OooO0Oo;
    public boolean OooO0o;
    public final o00OOO0O<?, Path> OooO0o0;
    public final Path OooO00o = new Path();
    public final o00O0 OooO0oO = new o00O0();

    public o00OO(o000OO00 o000oo00, o0o0000 o0o0000Var, o0OOO0OO o0ooo0oo) {
        this.OooO0O0 = o0ooo0oo.OooO0O0();
        this.OooO0OO = o0ooo0oo.OooO0Oo();
        this.OooO0Oo = o000oo00;
        o00OOO0O<o0OO, Path> OooO00o = o0ooo0oo.OooO0OO().OooO00o();
        this.OooO0o0 = OooO00o;
        o0o0000Var.OooO0o0(OooO00o);
        this.OooO0o0.OooO00o(this);
    }

    @Override // com.google.android.exoplayer2.util.o00OOO0O.OooO0O0
    public void OooO00o() {
        OooO0OO();
    }

    @Override // com.google.android.exoplayer2.util.o00O0O00
    public void OooO0O0(List<o00O0O00> list, List<o00O0O00> list2) {
        for (int i = 0; i < list.size(); i++) {
            o00O0O00 o00o0o00 = list.get(i);
            if (o00o0o00 instanceof o00OOO0) {
                o00OOO0 o00ooo0 = (o00OOO0) o00o0o00;
                if (o00ooo0.OooO() == o0OOOO0o.OooO00o.SIMULTANEOUSLY) {
                    this.OooO0oO.OooO00o(o00ooo0);
                    o00ooo0.OooO0OO(this);
                }
            }
        }
    }

    public final void OooO0OO() {
        this.OooO0o = false;
        this.OooO0Oo.invalidateSelf();
    }

    @Override // com.google.android.exoplayer2.util.o00O0O00
    public String getName() {
        return this.OooO0O0;
    }

    @Override // com.google.android.exoplayer2.util.o00OO00O
    public Path getPath() {
        if (this.OooO0o) {
            return this.OooO00o;
        }
        this.OooO00o.reset();
        if (this.OooO0OO) {
            this.OooO0o = true;
            return this.OooO00o;
        }
        Path OooO0oo = this.OooO0o0.OooO0oo();
        if (OooO0oo == null) {
            return this.OooO00o;
        }
        this.OooO00o.set(OooO0oo);
        this.OooO00o.setFillType(Path.FillType.EVEN_ODD);
        this.OooO0oO.OooO0O0(this.OooO00o);
        this.OooO0o = true;
        return this.OooO00o;
    }
}
