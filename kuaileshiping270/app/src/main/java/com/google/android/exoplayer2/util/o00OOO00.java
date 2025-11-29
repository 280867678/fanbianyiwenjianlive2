package com.google.android.exoplayer2.util;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import androidx.annotation.Nullable;

/* loaded from: classes3.dex */
public class o00OOO00 extends oo00o {
    public final o0o0000 OooOOo;
    public final String OooOOoo;
    public final o00OOO0O<Integer, Integer> OooOo0;
    public final boolean OooOo00;
    @Nullable
    public o00OOO0O<ColorFilter, ColorFilter> OooOo0O;

    public o00OOO00(o000OO00 o000oo00, o0o0000 o0o0000Var, o0OOOO00 o0oooo00) {
        super(o000oo00, o0o0000Var, o0oooo00.OooO0O0().OooO00o(), o0oooo00.OooO0o0().OooO00o(), o0oooo00.OooO0oO(), o0oooo00.OooO(), o0oooo00.OooOO0(), o0oooo00.OooO0o(), o0oooo00.OooO0Oo());
        this.OooOOo = o0o0000Var;
        this.OooOOoo = o0oooo00.OooO0oo();
        this.OooOo00 = o0oooo00.OooOO0O();
        o00OOO0O<Integer, Integer> OooO00o = o0oooo00.OooO0OO().OooO00o();
        this.OooOo0 = OooO00o;
        OooO00o.OooO00o(this);
        o0o0000Var.OooO0o0(this.OooOo0);
    }

    @Override // com.google.android.exoplayer2.util.oo00o, com.google.android.exoplayer2.util.o00O0O0O
    public void OooO0o(Canvas canvas, Matrix matrix, int i) {
        if (!this.OooOo00) {
            this.OooO.setColor(((o0o0Oo) this.OooOo0).OooOOOo());
            o00OOO0O<ColorFilter, ColorFilter> o00ooo0o = this.OooOo0O;
            if (o00ooo0o != null) {
                this.OooO.setColorFilter(o00ooo0o.OooO0oo());
            }
            super.OooO0o(canvas, matrix, i);
        }
    }

    @Override // com.google.android.exoplayer2.util.oo00o, com.google.android.exoplayer2.util.o0oO0Ooo
    public <T> void OooO0oO(T t, @Nullable oOO0000<T> ooo0000) {
        super.OooO0oO(t, ooo0000);
        if (t == o00oOoo.OooO0O0) {
            this.OooOo0.OooOOO(ooo0000);
        } else if (t == o00oOoo.Oooo0OO) {
            o00OOO0O<ColorFilter, ColorFilter> o00ooo0o = this.OooOo0O;
            if (o00ooo0o != null) {
                this.OooOOo.OooOooo(o00ooo0o);
            }
            if (ooo0000 == null) {
                this.OooOo0O = null;
                return;
            }
            o0O000Oo o0o000oo = new o0O000Oo(ooo0000);
            this.OooOo0O = o0o000oo;
            o0o000oo.OooO00o(this);
            this.OooOOo.OooO0o0(this.OooOo0);
        }
    }

    @Override // com.google.android.exoplayer2.util.o00O0O00
    public String getName() {
        return this.OooOOoo;
    }
}
