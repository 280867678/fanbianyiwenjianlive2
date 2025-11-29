package com.google.android.exoplayer2.util;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.o00OOO0O;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public class oo0o0O0 implements o00O0O0O, o00OOO0O.OooO0O0, o00O {
    @Nullable
    public o00OOO0O<ColorFilter, ColorFilter> OooO;
    public final o0o0000 OooO0OO;
    public final String OooO0Oo;
    public final boolean OooO0o0;
    public final o00OOO0O<Integer, Integer> OooO0oO;
    public final o00OOO0O<Integer, Integer> OooO0oo;
    public final o000OO00 OooOO0;
    @Nullable
    public o00OOO0O<Float, Float> OooOO0O;
    public float OooOO0o;
    @Nullable
    public o00OOOO0 OooOOO0;
    public final Path OooO00o = new Path();
    public final Paint OooO0O0 = new o00O00o0(1);
    public final List<o00OO00O> OooO0o = new ArrayList();

    public oo0o0O0(o000OO00 o000oo00, o0o0000 o0o0000Var, o0OOO00 o0ooo00) {
        this.OooO0OO = o0o0000Var;
        this.OooO0Oo = o0ooo00.OooO0Oo();
        this.OooO0o0 = o0ooo00.OooO0o();
        this.OooOO0 = o000oo00;
        if (o0o0000Var.OooOo00() != null) {
            o00OOO0O<Float, Float> OooO00o = o0o0000Var.OooOo00().OooO00o().OooO00o();
            this.OooOO0O = OooO00o;
            OooO00o.OooO00o(this);
            o0o0000Var.OooO0o0(this.OooOO0O);
        }
        if (o0o0000Var.OooOo0O() != null) {
            this.OooOOO0 = new o00OOOO0(this, o0o0000Var, o0o0000Var.OooOo0O());
        }
        if (o0ooo00.OooO0O0() == null || o0ooo00.OooO0o0() == null) {
            this.OooO0oO = null;
            this.OooO0oo = null;
            return;
        }
        this.OooO00o.setFillType(o0ooo00.OooO0OO());
        o00OOO0O<Integer, Integer> OooO00o2 = o0ooo00.OooO0O0().OooO00o();
        this.OooO0oO = OooO00o2;
        OooO00o2.OooO00o(this);
        o0o0000Var.OooO0o0(this.OooO0oO);
        o00OOO0O<Integer, Integer> OooO00o3 = o0ooo00.OooO0o0().OooO00o();
        this.OooO0oo = OooO00o3;
        OooO00o3.OooO00o(this);
        o0o0000Var.OooO0o0(this.OooO0oo);
    }

    @Override // com.google.android.exoplayer2.util.o00OOO0O.OooO0O0
    public void OooO00o() {
        this.OooOO0.invalidateSelf();
    }

    @Override // com.google.android.exoplayer2.util.o00O0O00
    public void OooO0O0(List<o00O0O00> list, List<o00O0O00> list2) {
        for (int i = 0; i < list2.size(); i++) {
            o00O0O00 o00o0o00 = list2.get(i);
            if (o00o0o00 instanceof o00OO00O) {
                this.OooO0o.add((o00OO00O) o00o0o00);
            }
        }
    }

    @Override // com.google.android.exoplayer2.util.o0oO0Ooo
    public void OooO0OO(o0O00OOO o0o00ooo, int i, List<o0O00OOO> list, o0O00OOO o0o00ooo2) {
        oO0oO000.OooOOO0(o0o00ooo, i, list, o0o00ooo2, this);
    }

    @Override // com.google.android.exoplayer2.util.o00O0O0O
    public void OooO0Oo(RectF rectF, Matrix matrix, boolean z) {
        this.OooO00o.reset();
        for (int i = 0; i < this.OooO0o.size(); i++) {
            this.OooO00o.addPath(this.OooO0o.get(i).getPath(), matrix);
        }
        this.OooO00o.computeBounds(rectF, false);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
    }

    @Override // com.google.android.exoplayer2.util.o00O0O0O
    public void OooO0o(Canvas canvas, Matrix matrix, int i) {
        if (!this.OooO0o0) {
            o000OO0O.OooO00o("FillContent#draw");
            this.OooO0O0.setColor(((o0o0Oo) this.OooO0oO).OooOOOo());
            this.OooO0O0.setAlpha(oO0oO000.OooO0Oo((int) ((((i / 255.0f) * this.OooO0oo.OooO0oo().intValue()) / 100.0f) * 255.0f), 0, 255));
            o00OOO0O<ColorFilter, ColorFilter> o00ooo0o = this.OooO;
            if (o00ooo0o != null) {
                this.OooO0O0.setColorFilter(o00ooo0o.OooO0oo());
            }
            o00OOO0O<Float, Float> o00ooo0o2 = this.OooOO0O;
            if (o00ooo0o2 != null) {
                float floatValue = o00ooo0o2.OooO0oo().floatValue();
                if (floatValue == 0.0f) {
                    this.OooO0O0.setMaskFilter(null);
                } else if (floatValue != this.OooOO0o) {
                    this.OooO0O0.setMaskFilter(this.OooO0OO.OooOo0(floatValue));
                }
                this.OooOO0o = floatValue;
            }
            o00OOOO0 o00oooo0 = this.OooOOO0;
            if (o00oooo0 != null) {
                o00oooo0.OooO0O0(this.OooO0O0);
            }
            this.OooO00o.reset();
            for (int i2 = 0; i2 < this.OooO0o.size(); i2++) {
                this.OooO00o.addPath(this.OooO0o.get(i2).getPath(), matrix);
            }
            canvas.drawPath(this.OooO00o, this.OooO0O0);
            o000OO0O.OooO0O0("FillContent#draw");
        }
    }

    @Override // com.google.android.exoplayer2.util.o0oO0Ooo
    public <T> void OooO0oO(T t, @Nullable oOO0000<T> ooo0000) {
        o00OOOO0 o00oooo0;
        o00OOOO0 o00oooo02;
        o00OOOO0 o00oooo03;
        o00OOOO0 o00oooo04;
        o00OOOO0 o00oooo05;
        if (t == o00oOoo.OooO00o) {
            this.OooO0oO.OooOOO(ooo0000);
        } else if (t == o00oOoo.OooO0Oo) {
            this.OooO0oo.OooOOO(ooo0000);
        } else if (t == o00oOoo.Oooo0OO) {
            o00OOO0O<ColorFilter, ColorFilter> o00ooo0o = this.OooO;
            if (o00ooo0o != null) {
                this.OooO0OO.OooOooo(o00ooo0o);
            }
            if (ooo0000 == null) {
                this.OooO = null;
                return;
            }
            o0O000Oo o0o000oo = new o0O000Oo(ooo0000);
            this.OooO = o0o000oo;
            o0o000oo.OooO00o(this);
            this.OooO0OO.OooO0o0(this.OooO);
        } else if (t == o00oOoo.OooOO0) {
            o00OOO0O<Float, Float> o00ooo0o2 = this.OooOO0O;
            if (o00ooo0o2 != null) {
                o00ooo0o2.OooOOO(ooo0000);
                return;
            }
            o0O000Oo o0o000oo2 = new o0O000Oo(ooo0000);
            this.OooOO0O = o0o000oo2;
            o0o000oo2.OooO00o(this);
            this.OooO0OO.OooO0o0(this.OooOO0O);
        } else if (t == o00oOoo.OooO0o0 && (o00oooo05 = this.OooOOO0) != null) {
            o00oooo05.OooO0OO(ooo0000);
        } else if (t == o00oOoo.Oooo00O && (o00oooo04 = this.OooOOO0) != null) {
            o00oooo04.OooO0o(ooo0000);
        } else if (t == o00oOoo.Oooo00o && (o00oooo03 = this.OooOOO0) != null) {
            o00oooo03.OooO0Oo(ooo0000);
        } else if (t == o00oOoo.Oooo0 && (o00oooo02 = this.OooOOO0) != null) {
            o00oooo02.OooO0o0(ooo0000);
        } else if (t == o00oOoo.Oooo0O0 && (o00oooo0 = this.OooOOO0) != null) {
            o00oooo0.OooO0oO(ooo0000);
        }
    }

    @Override // com.google.android.exoplayer2.util.o00O0O00
    public String getName() {
        return this.OooO0Oo;
    }
}
