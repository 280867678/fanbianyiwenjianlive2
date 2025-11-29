package com.google.android.exoplayer2.util;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.LongSparseArray;
import com.google.android.exoplayer2.util.o00OOO0O;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public class o00O0OO implements o00O0O0O, o00OOO0O.OooO0O0, o00O {
    @NonNull
    public final String OooO00o;
    public final boolean OooO0O0;
    public final o0o0000 OooO0OO;
    public final o0OO0 OooOO0;
    public final o00OOO0O<oo0ooO, oo0ooO> OooOO0O;
    public final o00OOO0O<Integer, Integer> OooOO0o;
    public final o00OOO0O<PointF, PointF> OooOOO;
    public final o00OOO0O<PointF, PointF> OooOOO0;
    @Nullable
    public o00OOO0O<ColorFilter, ColorFilter> OooOOOO;
    @Nullable
    public o0O000Oo OooOOOo;
    public final int OooOOo;
    public final o000OO00 OooOOo0;
    @Nullable
    public o00OOO0O<Float, Float> OooOOoo;
    @Nullable
    public o00OOOO0 OooOo0;
    public final LongSparseArray<LinearGradient> OooO0Oo = new LongSparseArray<>();
    public final LongSparseArray<RadialGradient> OooO0o0 = new LongSparseArray<>();
    public final Path OooO0o = new Path();
    public final Paint OooO0oO = new o00O00o0(1);
    public final RectF OooO0oo = new RectF();
    public final List<o00OO00O> OooO = new ArrayList();
    public float OooOo00 = 0.0f;

    public o00O0OO(o000OO00 o000oo00, o0o0000 o0o0000Var, o0OO00OO o0oo00oo) {
        this.OooO0OO = o0o0000Var;
        this.OooO00o = o0oo00oo.OooO0o();
        this.OooO0O0 = o0oo00oo.OooO();
        this.OooOOo0 = o000oo00;
        this.OooOO0 = o0oo00oo.OooO0o0();
        this.OooO0o.setFillType(o0oo00oo.OooO0OO());
        this.OooOOo = (int) (o000oo00.OooOOOo().OooO0Oo() / 32.0f);
        o00OOO0O<oo0ooO, oo0ooO> OooO00o = o0oo00oo.OooO0Oo().OooO00o();
        this.OooOO0O = OooO00o;
        OooO00o.OooO00o(this);
        o0o0000Var.OooO0o0(this.OooOO0O);
        o00OOO0O<Integer, Integer> OooO00o2 = o0oo00oo.OooO0oO().OooO00o();
        this.OooOO0o = OooO00o2;
        OooO00o2.OooO00o(this);
        o0o0000Var.OooO0o0(this.OooOO0o);
        o00OOO0O<PointF, PointF> OooO00o3 = o0oo00oo.OooO0oo().OooO00o();
        this.OooOOO0 = OooO00o3;
        OooO00o3.OooO00o(this);
        o0o0000Var.OooO0o0(this.OooOOO0);
        o00OOO0O<PointF, PointF> OooO00o4 = o0oo00oo.OooO0O0().OooO00o();
        this.OooOOO = OooO00o4;
        OooO00o4.OooO00o(this);
        o0o0000Var.OooO0o0(this.OooOOO);
        if (o0o0000Var.OooOo00() != null) {
            o00OOO0O<Float, Float> OooO00o5 = o0o0000Var.OooOo00().OooO00o().OooO00o();
            this.OooOOoo = OooO00o5;
            OooO00o5.OooO00o(this);
            o0o0000Var.OooO0o0(this.OooOOoo);
        }
        if (o0o0000Var.OooOo0O() != null) {
            this.OooOo0 = new o00OOOO0(this, o0o0000Var, o0o0000Var.OooOo0O());
        }
    }

    public final LinearGradient OooO() {
        long OooO0oo = OooO0oo();
        LinearGradient linearGradient = this.OooO0Oo.get(OooO0oo);
        if (linearGradient != null) {
            return linearGradient;
        }
        PointF OooO0oo2 = this.OooOOO0.OooO0oo();
        PointF OooO0oo3 = this.OooOOO.OooO0oo();
        oo0ooO OooO0oo4 = this.OooOO0O.OooO0oo();
        LinearGradient linearGradient2 = new LinearGradient(OooO0oo2.x, OooO0oo2.y, OooO0oo3.x, OooO0oo3.y, OooO0o0(OooO0oo4.OooO00o()), OooO0oo4.OooO0O0(), Shader.TileMode.CLAMP);
        this.OooO0Oo.put(OooO0oo, linearGradient2);
        return linearGradient2;
    }

    @Override // com.google.android.exoplayer2.util.o00OOO0O.OooO0O0
    public void OooO00o() {
        this.OooOOo0.invalidateSelf();
    }

    @Override // com.google.android.exoplayer2.util.o00O0O00
    public void OooO0O0(List<o00O0O00> list, List<o00O0O00> list2) {
        for (int i = 0; i < list2.size(); i++) {
            o00O0O00 o00o0o00 = list2.get(i);
            if (o00o0o00 instanceof o00OO00O) {
                this.OooO.add((o00OO00O) o00o0o00);
            }
        }
    }

    @Override // com.google.android.exoplayer2.util.o0oO0Ooo
    public void OooO0OO(o0O00OOO o0o00ooo, int i, List<o0O00OOO> list, o0O00OOO o0o00ooo2) {
        oO0oO000.OooOOO0(o0o00ooo, i, list, o0o00ooo2, this);
    }

    @Override // com.google.android.exoplayer2.util.o00O0O0O
    public void OooO0Oo(RectF rectF, Matrix matrix, boolean z) {
        this.OooO0o.reset();
        for (int i = 0; i < this.OooO.size(); i++) {
            this.OooO0o.addPath(this.OooO.get(i).getPath(), matrix);
        }
        this.OooO0o.computeBounds(rectF, false);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
    }

    @Override // com.google.android.exoplayer2.util.o00O0O0O
    public void OooO0o(Canvas canvas, Matrix matrix, int i) {
        Shader shader;
        if (!this.OooO0O0) {
            o000OO0O.OooO00o("GradientFillContent#draw");
            this.OooO0o.reset();
            for (int i2 = 0; i2 < this.OooO.size(); i2++) {
                this.OooO0o.addPath(this.OooO.get(i2).getPath(), matrix);
            }
            this.OooO0o.computeBounds(this.OooO0oo, false);
            if (this.OooOO0 == o0OO0.LINEAR) {
                shader = OooO();
            } else {
                shader = OooOO0();
            }
            shader.setLocalMatrix(matrix);
            this.OooO0oO.setShader(shader);
            o00OOO0O<ColorFilter, ColorFilter> o00ooo0o = this.OooOOOO;
            if (o00ooo0o != null) {
                this.OooO0oO.setColorFilter(o00ooo0o.OooO0oo());
            }
            o00OOO0O<Float, Float> o00ooo0o2 = this.OooOOoo;
            if (o00ooo0o2 != null) {
                float floatValue = o00ooo0o2.OooO0oo().floatValue();
                if (floatValue == 0.0f) {
                    this.OooO0oO.setMaskFilter(null);
                } else if (floatValue != this.OooOo00) {
                    this.OooO0oO.setMaskFilter(new BlurMaskFilter(floatValue, BlurMaskFilter.Blur.NORMAL));
                }
                this.OooOo00 = floatValue;
            }
            o00OOOO0 o00oooo0 = this.OooOo0;
            if (o00oooo0 != null) {
                o00oooo0.OooO0O0(this.OooO0oO);
            }
            this.OooO0oO.setAlpha(oO0oO000.OooO0Oo((int) ((((i / 255.0f) * this.OooOO0o.OooO0oo().intValue()) / 100.0f) * 255.0f), 0, 255));
            canvas.drawPath(this.OooO0o, this.OooO0oO);
            o000OO0O.OooO0O0("GradientFillContent#draw");
        }
    }

    public final int[] OooO0o0(int[] iArr) {
        o0O000Oo o0o000oo = this.OooOOOo;
        if (o0o000oo != null) {
            Integer[] numArr = (Integer[]) o0o000oo.OooO0oo();
            int i = 0;
            if (iArr.length == numArr.length) {
                while (i < iArr.length) {
                    iArr[i] = numArr[i].intValue();
                    i++;
                }
            } else {
                iArr = new int[numArr.length];
                while (i < numArr.length) {
                    iArr[i] = numArr[i].intValue();
                    i++;
                }
            }
        }
        return iArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.exoplayer2.util.o0oO0Ooo
    public <T> void OooO0oO(T t, @Nullable oOO0000<T> ooo0000) {
        o00OOOO0 o00oooo0;
        o00OOOO0 o00oooo02;
        o00OOOO0 o00oooo03;
        o00OOOO0 o00oooo04;
        o00OOOO0 o00oooo05;
        if (t == o00oOoo.OooO0Oo) {
            this.OooOO0o.OooOOO(ooo0000);
        } else if (t == o00oOoo.Oooo0OO) {
            o00OOO0O<ColorFilter, ColorFilter> o00ooo0o = this.OooOOOO;
            if (o00ooo0o != null) {
                this.OooO0OO.OooOooo(o00ooo0o);
            }
            if (ooo0000 == null) {
                this.OooOOOO = null;
                return;
            }
            o0O000Oo o0o000oo = new o0O000Oo(ooo0000);
            this.OooOOOO = o0o000oo;
            o0o000oo.OooO00o(this);
            this.OooO0OO.OooO0o0(this.OooOOOO);
        } else if (t == o00oOoo.Oooo0o0) {
            o0O000Oo o0o000oo2 = this.OooOOOo;
            if (o0o000oo2 != null) {
                this.OooO0OO.OooOooo(o0o000oo2);
            }
            if (ooo0000 == null) {
                this.OooOOOo = null;
                return;
            }
            this.OooO0Oo.clear();
            this.OooO0o0.clear();
            o0O000Oo o0o000oo3 = new o0O000Oo(ooo0000);
            this.OooOOOo = o0o000oo3;
            o0o000oo3.OooO00o(this);
            this.OooO0OO.OooO0o0(this.OooOOOo);
        } else if (t == o00oOoo.OooOO0) {
            o00OOO0O<Float, Float> o00ooo0o2 = this.OooOOoo;
            if (o00ooo0o2 != null) {
                o00ooo0o2.OooOOO(ooo0000);
                return;
            }
            o0O000Oo o0o000oo4 = new o0O000Oo(ooo0000);
            this.OooOOoo = o0o000oo4;
            o0o000oo4.OooO00o(this);
            this.OooO0OO.OooO0o0(this.OooOOoo);
        } else if (t == o00oOoo.OooO0o0 && (o00oooo05 = this.OooOo0) != null) {
            o00oooo05.OooO0OO(ooo0000);
        } else if (t == o00oOoo.Oooo00O && (o00oooo04 = this.OooOo0) != null) {
            o00oooo04.OooO0o(ooo0000);
        } else if (t == o00oOoo.Oooo00o && (o00oooo03 = this.OooOo0) != null) {
            o00oooo03.OooO0Oo(ooo0000);
        } else if (t == o00oOoo.Oooo0 && (o00oooo02 = this.OooOo0) != null) {
            o00oooo02.OooO0o0(ooo0000);
        } else if (t == o00oOoo.Oooo0O0 && (o00oooo0 = this.OooOo0) != null) {
            o00oooo0.OooO0oO(ooo0000);
        }
    }

    public final int OooO0oo() {
        int round = Math.round(this.OooOOO0.OooO0o() * this.OooOOo);
        int round2 = Math.round(this.OooOOO.OooO0o() * this.OooOOo);
        int round3 = Math.round(this.OooOO0O.OooO0o() * this.OooOOo);
        int i = round != 0 ? 527 * round : 17;
        if (round2 != 0) {
            i = i * 31 * round2;
        }
        return round3 != 0 ? i * 31 * round3 : i;
    }

    public final RadialGradient OooOO0() {
        long OooO0oo = OooO0oo();
        RadialGradient radialGradient = this.OooO0o0.get(OooO0oo);
        if (radialGradient != null) {
            return radialGradient;
        }
        PointF OooO0oo2 = this.OooOOO0.OooO0oo();
        PointF OooO0oo3 = this.OooOOO.OooO0oo();
        oo0ooO OooO0oo4 = this.OooOO0O.OooO0oo();
        int[] OooO0o0 = OooO0o0(OooO0oo4.OooO00o());
        float[] OooO0O0 = OooO0oo4.OooO0O0();
        float f = OooO0oo2.x;
        float f2 = OooO0oo2.y;
        float hypot = (float) Math.hypot(OooO0oo3.x - f, OooO0oo3.y - f2);
        RadialGradient radialGradient2 = new RadialGradient(f, f2, hypot <= 0.0f ? 0.001f : hypot, OooO0o0, OooO0O0, Shader.TileMode.CLAMP);
        this.OooO0o0.put(OooO0oo, radialGradient2);
        return radialGradient2;
    }

    @Override // com.google.android.exoplayer2.util.o00O0O00
    public String getName() {
        return this.OooO00o;
    }
}
