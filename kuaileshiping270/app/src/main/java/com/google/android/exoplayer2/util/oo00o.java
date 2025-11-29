package com.google.android.exoplayer2.util;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.RectF;
import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.o00OOO0O;
import com.google.android.exoplayer2.util.o0OOOO0o;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public abstract class oo00o implements o00OOO0O.OooO0O0, o00O, o00O0O0O {
    public final Paint OooO;
    public final o0o0000 OooO0o;
    public final o000OO00 OooO0o0;
    public final float[] OooO0oo;
    public final o00OOO0O<?, Float> OooOO0;
    public final o00OOO0O<?, Integer> OooOO0O;
    public final List<o00OOO0O<?, Float>> OooOO0o;
    @Nullable
    public o00OOO0O<ColorFilter, ColorFilter> OooOOO;
    @Nullable
    public final o00OOO0O<?, Float> OooOOO0;
    @Nullable
    public o00OOO0O<Float, Float> OooOOOO;
    @Nullable
    public o00OOOO0 OooOOo0;
    public final PathMeasure OooO00o = new PathMeasure();
    public final Path OooO0O0 = new Path();
    public final Path OooO0OO = new Path();
    public final RectF OooO0Oo = new RectF();
    public final List<OooO0O0> OooO0oO = new ArrayList();
    public float OooOOOo = 0.0f;

    /* loaded from: classes3.dex */
    public static final class OooO0O0 {
        public final List<o00OO00O> OooO00o;
        @Nullable
        public final o00OOO0 OooO0O0;

        public OooO0O0(@Nullable o00OOO0 o00ooo0) {
            this.OooO00o = new ArrayList();
            this.OooO0O0 = o00ooo0;
        }
    }

    public oo00o(o000OO00 o000oo00, o0o0000 o0o0000Var, Paint.Cap cap, Paint.Join join, float f, o0O0O0o0 o0o0o0o0, o0O0oo0o o0o0oo0o, List<o0O0oo0o> list, o0O0oo0o o0o0oo0o2) {
        o00O00o0 o00o00o0 = new o00O00o0(1);
        this.OooO = o00o00o0;
        this.OooO0o0 = o000oo00;
        this.OooO0o = o0o0000Var;
        o00o00o0.setStyle(Paint.Style.STROKE);
        this.OooO.setStrokeCap(cap);
        this.OooO.setStrokeJoin(join);
        this.OooO.setStrokeMiter(f);
        this.OooOO0O = o0o0o0o0.OooO00o();
        this.OooOO0 = o0o0oo0o.OooO00o();
        if (o0o0oo0o2 == null) {
            this.OooOOO0 = null;
        } else {
            this.OooOOO0 = o0o0oo0o2.OooO00o();
        }
        this.OooOO0o = new ArrayList(list.size());
        this.OooO0oo = new float[list.size()];
        for (int i = 0; i < list.size(); i++) {
            this.OooOO0o.add(list.get(i).OooO00o());
        }
        o0o0000Var.OooO0o0(this.OooOO0O);
        o0o0000Var.OooO0o0(this.OooOO0);
        for (int i2 = 0; i2 < this.OooOO0o.size(); i2++) {
            o0o0000Var.OooO0o0(this.OooOO0o.get(i2));
        }
        o00OOO0O<?, Float> o00ooo0o = this.OooOOO0;
        if (o00ooo0o != null) {
            o0o0000Var.OooO0o0(o00ooo0o);
        }
        this.OooOO0O.OooO00o(this);
        this.OooOO0.OooO00o(this);
        for (int i3 = 0; i3 < list.size(); i3++) {
            this.OooOO0o.get(i3).OooO00o(this);
        }
        o00OOO0O<?, Float> o00ooo0o2 = this.OooOOO0;
        if (o00ooo0o2 != null) {
            o00ooo0o2.OooO00o(this);
        }
        if (o0o0000Var.OooOo00() != null) {
            o00OOO0O<Float, Float> OooO00o2 = o0o0000Var.OooOo00().OooO00o().OooO00o();
            this.OooOOOO = OooO00o2;
            OooO00o2.OooO00o(this);
            o0o0000Var.OooO0o0(this.OooOOOO);
        }
        if (o0o0000Var.OooOo0O() != null) {
            this.OooOOo0 = new o00OOOO0(this, o0o0000Var, o0o0000Var.OooOo0O());
        }
    }

    @Override // com.google.android.exoplayer2.util.o00OOO0O.OooO0O0
    public void OooO00o() {
        this.OooO0o0.invalidateSelf();
    }

    @Override // com.google.android.exoplayer2.util.o00O0O00
    public void OooO0O0(List<o00O0O00> list, List<o00O0O00> list2) {
        o00OOO0 o00ooo0 = null;
        for (int size = list.size() - 1; size >= 0; size--) {
            o00O0O00 o00o0o00 = list.get(size);
            if (o00o0o00 instanceof o00OOO0) {
                o00OOO0 o00ooo02 = (o00OOO0) o00o0o00;
                if (o00ooo02.OooO() == o0OOOO0o.OooO00o.INDIVIDUALLY) {
                    o00ooo0 = o00ooo02;
                }
            }
        }
        if (o00ooo0 != null) {
            o00ooo0.OooO0OO(this);
        }
        OooO0O0 oooO0O0 = null;
        for (int size2 = list2.size() - 1; size2 >= 0; size2--) {
            o00O0O00 o00o0o002 = list2.get(size2);
            if (o00o0o002 instanceof o00OOO0) {
                o00OOO0 o00ooo03 = (o00OOO0) o00o0o002;
                if (o00ooo03.OooO() == o0OOOO0o.OooO00o.INDIVIDUALLY) {
                    if (oooO0O0 != null) {
                        this.OooO0oO.add(oooO0O0);
                    }
                    oooO0O0 = new OooO0O0(o00ooo03);
                    o00ooo03.OooO0OO(this);
                }
            }
            if (o00o0o002 instanceof o00OO00O) {
                if (oooO0O0 == null) {
                    oooO0O0 = new OooO0O0(o00ooo0);
                }
                oooO0O0.OooO00o.add((o00OO00O) o00o0o002);
            }
        }
        if (oooO0O0 != null) {
            this.OooO0oO.add(oooO0O0);
        }
    }

    @Override // com.google.android.exoplayer2.util.o0oO0Ooo
    public void OooO0OO(o0O00OOO o0o00ooo, int i, List<o0O00OOO> list, o0O00OOO o0o00ooo2) {
        oO0oO000.OooOOO0(o0o00ooo, i, list, o0o00ooo2, this);
    }

    @Override // com.google.android.exoplayer2.util.o00O0O0O
    public void OooO0Oo(RectF rectF, Matrix matrix, boolean z) {
        o000OO0O.OooO00o("StrokeContent#getBounds");
        this.OooO0O0.reset();
        for (int i = 0; i < this.OooO0oO.size(); i++) {
            OooO0O0 oooO0O0 = this.OooO0oO.get(i);
            for (int i2 = 0; i2 < oooO0O0.OooO00o.size(); i2++) {
                this.OooO0O0.addPath(((o00OO00O) oooO0O0.OooO00o.get(i2)).getPath(), matrix);
            }
        }
        this.OooO0O0.computeBounds(this.OooO0Oo, false);
        float OooOOOo = ((o00OOOOo) this.OooOO0).OooOOOo();
        RectF rectF2 = this.OooO0Oo;
        float f = OooOOOo / 2.0f;
        rectF2.set(rectF2.left - f, rectF2.top - f, rectF2.right + f, rectF2.bottom + f);
        rectF.set(this.OooO0Oo);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
        o000OO0O.OooO0O0("StrokeContent#getBounds");
    }

    public void OooO0o(Canvas canvas, Matrix matrix, int i) {
        o000OO0O.OooO00o("StrokeContent#draw");
        if (oOo00o00.OooO0oo(matrix)) {
            o000OO0O.OooO0O0("StrokeContent#draw");
            return;
        }
        this.OooO.setAlpha(oO0oO000.OooO0Oo((int) ((((i / 255.0f) * ((o0oOO) this.OooOO0O).OooOOOo()) / 100.0f) * 255.0f), 0, 255));
        this.OooO.setStrokeWidth(((o00OOOOo) this.OooOO0).OooOOOo() * oOo00o00.OooO0oO(matrix));
        if (this.OooO.getStrokeWidth() <= 0.0f) {
            o000OO0O.OooO0O0("StrokeContent#draw");
            return;
        }
        OooO0o0(matrix);
        o00OOO0O<ColorFilter, ColorFilter> o00ooo0o = this.OooOOO;
        if (o00ooo0o != null) {
            this.OooO.setColorFilter(o00ooo0o.OooO0oo());
        }
        o00OOO0O<Float, Float> o00ooo0o2 = this.OooOOOO;
        if (o00ooo0o2 != null) {
            float floatValue = o00ooo0o2.OooO0oo().floatValue();
            if (floatValue == 0.0f) {
                this.OooO.setMaskFilter(null);
            } else if (floatValue != this.OooOOOo) {
                this.OooO.setMaskFilter(this.OooO0o.OooOo0(floatValue));
            }
            this.OooOOOo = floatValue;
        }
        o00OOOO0 o00oooo0 = this.OooOOo0;
        if (o00oooo0 != null) {
            o00oooo0.OooO0O0(this.OooO);
        }
        for (int i2 = 0; i2 < this.OooO0oO.size(); i2++) {
            OooO0O0 oooO0O0 = this.OooO0oO.get(i2);
            if (oooO0O0.OooO0O0 != null) {
                OooO0oo(canvas, oooO0O0, matrix);
            } else {
                o000OO0O.OooO00o("StrokeContent#buildPath");
                this.OooO0O0.reset();
                for (int size = oooO0O0.OooO00o.size() - 1; size >= 0; size--) {
                    this.OooO0O0.addPath(((o00OO00O) oooO0O0.OooO00o.get(size)).getPath(), matrix);
                }
                o000OO0O.OooO0O0("StrokeContent#buildPath");
                o000OO0O.OooO00o("StrokeContent#drawPath");
                canvas.drawPath(this.OooO0O0, this.OooO);
                o000OO0O.OooO0O0("StrokeContent#drawPath");
            }
        }
        o000OO0O.OooO0O0("StrokeContent#draw");
    }

    public final void OooO0o0(Matrix matrix) {
        o000OO0O.OooO00o("StrokeContent#applyDashPattern");
        if (this.OooOO0o.isEmpty()) {
            o000OO0O.OooO0O0("StrokeContent#applyDashPattern");
            return;
        }
        float OooO0oO = oOo00o00.OooO0oO(matrix);
        for (int i = 0; i < this.OooOO0o.size(); i++) {
            this.OooO0oo[i] = this.OooOO0o.get(i).OooO0oo().floatValue();
            if (i % 2 == 0) {
                float[] fArr = this.OooO0oo;
                if (fArr[i] < 1.0f) {
                    fArr[i] = 1.0f;
                }
            } else {
                float[] fArr2 = this.OooO0oo;
                if (fArr2[i] < 0.1f) {
                    fArr2[i] = 0.1f;
                }
            }
            float[] fArr3 = this.OooO0oo;
            fArr3[i] = fArr3[i] * OooO0oO;
        }
        o00OOO0O<?, Float> o00ooo0o = this.OooOOO0;
        this.OooO.setPathEffect(new DashPathEffect(this.OooO0oo, o00ooo0o == null ? 0.0f : OooO0oO * o00ooo0o.OooO0oo().floatValue()));
        o000OO0O.OooO0O0("StrokeContent#applyDashPattern");
    }

    @CallSuper
    public <T> void OooO0oO(T t, @Nullable oOO0000<T> ooo0000) {
        o00OOOO0 o00oooo0;
        o00OOOO0 o00oooo02;
        o00OOOO0 o00oooo03;
        o00OOOO0 o00oooo04;
        o00OOOO0 o00oooo05;
        if (t == o00oOoo.OooO0Oo) {
            this.OooOO0O.OooOOO(ooo0000);
        } else if (t == o00oOoo.OooOOoo) {
            this.OooOO0.OooOOO(ooo0000);
        } else if (t == o00oOoo.Oooo0OO) {
            o00OOO0O<ColorFilter, ColorFilter> o00ooo0o = this.OooOOO;
            if (o00ooo0o != null) {
                this.OooO0o.OooOooo(o00ooo0o);
            }
            if (ooo0000 == null) {
                this.OooOOO = null;
                return;
            }
            o0O000Oo o0o000oo = new o0O000Oo(ooo0000);
            this.OooOOO = o0o000oo;
            o0o000oo.OooO00o(this);
            this.OooO0o.OooO0o0(this.OooOOO);
        } else if (t == o00oOoo.OooOO0) {
            o00OOO0O<Float, Float> o00ooo0o2 = this.OooOOOO;
            if (o00ooo0o2 != null) {
                o00ooo0o2.OooOOO(ooo0000);
                return;
            }
            o0O000Oo o0o000oo2 = new o0O000Oo(ooo0000);
            this.OooOOOO = o0o000oo2;
            o0o000oo2.OooO00o(this);
            this.OooO0o.OooO0o0(this.OooOOOO);
        } else if (t == o00oOoo.OooO0o0 && (o00oooo05 = this.OooOOo0) != null) {
            o00oooo05.OooO0OO(ooo0000);
        } else if (t == o00oOoo.Oooo00O && (o00oooo04 = this.OooOOo0) != null) {
            o00oooo04.OooO0o(ooo0000);
        } else if (t == o00oOoo.Oooo00o && (o00oooo03 = this.OooOOo0) != null) {
            o00oooo03.OooO0Oo(ooo0000);
        } else if (t == o00oOoo.Oooo0 && (o00oooo02 = this.OooOOo0) != null) {
            o00oooo02.OooO0o0(ooo0000);
        } else if (t == o00oOoo.Oooo0O0 && (o00oooo0 = this.OooOOo0) != null) {
            o00oooo0.OooO0oO(ooo0000);
        }
    }

    public final void OooO0oo(Canvas canvas, OooO0O0 oooO0O0, Matrix matrix) {
        o000OO0O.OooO00o("StrokeContent#applyTrimPath");
        if (oooO0O0.OooO0O0 == null) {
            o000OO0O.OooO0O0("StrokeContent#applyTrimPath");
            return;
        }
        this.OooO0O0.reset();
        for (int size = oooO0O0.OooO00o.size() - 1; size >= 0; size--) {
            this.OooO0O0.addPath(((o00OO00O) oooO0O0.OooO00o.get(size)).getPath(), matrix);
        }
        this.OooO00o.setPath(this.OooO0O0, false);
        float length = this.OooO00o.getLength();
        while (this.OooO00o.nextContour()) {
            length += this.OooO00o.getLength();
        }
        float floatValue = (oooO0O0.OooO0O0.OooO0oO().OooO0oo().floatValue() * length) / 360.0f;
        float floatValue2 = ((oooO0O0.OooO0O0.OooO0oo().OooO0oo().floatValue() / 100.0f) * length) + floatValue;
        float floatValue3 = ((oooO0O0.OooO0O0.OooO0o0().OooO0oo().floatValue() / 100.0f) * length) + floatValue;
        float f = 0.0f;
        for (int size2 = oooO0O0.OooO00o.size() - 1; size2 >= 0; size2--) {
            this.OooO0OO.set(((o00OO00O) oooO0O0.OooO00o.get(size2)).getPath());
            this.OooO0OO.transform(matrix);
            this.OooO00o.setPath(this.OooO0OO, false);
            float length2 = this.OooO00o.getLength();
            float f2 = 1.0f;
            if (floatValue3 > length) {
                float f3 = floatValue3 - length;
                if (f3 < f + length2 && f < f3) {
                    oOo00o00.OooO00o(this.OooO0OO, floatValue2 > length ? (floatValue2 - length) / length2 : 0.0f, Math.min(f3 / length2, 1.0f), 0.0f);
                    canvas.drawPath(this.OooO0OO, this.OooO);
                    f += length2;
                }
            }
            float f4 = f + length2;
            if (f4 >= floatValue2 && f <= floatValue3) {
                if (f4 > floatValue3 || floatValue2 >= f) {
                    float f5 = floatValue2 < f ? 0.0f : (floatValue2 - f) / length2;
                    if (floatValue3 <= f4) {
                        f2 = (floatValue3 - f) / length2;
                    }
                    oOo00o00.OooO00o(this.OooO0OO, f5, f2, 0.0f);
                    canvas.drawPath(this.OooO0OO, this.OooO);
                } else {
                    canvas.drawPath(this.OooO0OO, this.OooO);
                }
            }
            f += length2;
        }
        o000OO0O.OooO0O0("StrokeContent#applyTrimPath");
    }
}
