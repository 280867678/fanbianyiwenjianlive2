package com.google.android.exoplayer2.util;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import androidx.annotation.Nullable;
import androidx.collection.LongSparseArray;

/* loaded from: classes3.dex */
public class o00O0OOO extends oo00o {
    public final String OooOOo;
    public final boolean OooOOoo;
    public final int OooOo;
    public final o0OO0 OooOo0o;
    public final o00OOO0O<PointF, PointF> OooOoO;
    public final o00OOO0O<oo0ooO, oo0ooO> OooOoO0;
    public final o00OOO0O<PointF, PointF> OooOoOO;
    @Nullable
    public o0O000Oo OooOoo0;
    public final LongSparseArray<LinearGradient> OooOo00 = new LongSparseArray<>();
    public final LongSparseArray<RadialGradient> OooOo0 = new LongSparseArray<>();
    public final RectF OooOo0O = new RectF();

    public o00O0OOO(o000OO00 o000oo00, o0o0000 o0o0000Var, o0OO00o0 o0oo00o0) {
        super(o000oo00, o0o0000Var, o0oo00o0.OooO0O0().OooO00o(), o0oo00o0.OooO0oO().OooO00o(), o0oo00o0.OooO(), o0oo00o0.OooOO0O(), o0oo00o0.OooOOO0(), o0oo00o0.OooO0oo(), o0oo00o0.OooO0OO());
        this.OooOOo = o0oo00o0.OooOO0();
        this.OooOo0o = o0oo00o0.OooO0o();
        this.OooOOoo = o0oo00o0.OooOOO();
        this.OooOo = (int) (o000oo00.OooOOOo().OooO0Oo() / 32.0f);
        o00OOO0O<oo0ooO, oo0ooO> OooO00o = o0oo00o0.OooO0o0().OooO00o();
        this.OooOoO0 = OooO00o;
        OooO00o.OooO00o(this);
        o0o0000Var.OooO0o0(this.OooOoO0);
        o00OOO0O<PointF, PointF> OooO00o2 = o0oo00o0.OooOO0o().OooO00o();
        this.OooOoO = OooO00o2;
        OooO00o2.OooO00o(this);
        o0o0000Var.OooO0o0(this.OooOoO);
        o00OOO0O<PointF, PointF> OooO00o3 = o0oo00o0.OooO0Oo().OooO00o();
        this.OooOoOO = OooO00o3;
        OooO00o3.OooO00o(this);
        o0o0000Var.OooO0o0(this.OooOoOO);
    }

    public final int[] OooO(int[] iArr) {
        o0O000Oo o0o000oo = this.OooOoo0;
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

    @Override // com.google.android.exoplayer2.util.oo00o, com.google.android.exoplayer2.util.o00O0O0O
    public void OooO0o(Canvas canvas, Matrix matrix, int i) {
        Shader shader;
        if (!this.OooOOoo) {
            OooO0Oo(this.OooOo0O, matrix, false);
            if (this.OooOo0o == o0OO0.LINEAR) {
                shader = OooOO0O();
            } else {
                shader = OooOO0o();
            }
            shader.setLocalMatrix(matrix);
            this.OooO.setShader(shader);
            super.OooO0o(canvas, matrix, i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.exoplayer2.util.oo00o, com.google.android.exoplayer2.util.o0oO0Ooo
    public <T> void OooO0oO(T t, @Nullable oOO0000<T> ooo0000) {
        super.OooO0oO(t, ooo0000);
        if (t == o00oOoo.Oooo0o0) {
            o0O000Oo o0o000oo = this.OooOoo0;
            if (o0o000oo != null) {
                this.OooO0o.OooOooo(o0o000oo);
            }
            if (ooo0000 == null) {
                this.OooOoo0 = null;
                return;
            }
            o0O000Oo o0o000oo2 = new o0O000Oo(ooo0000);
            this.OooOoo0 = o0o000oo2;
            o0o000oo2.OooO00o(this);
            this.OooO0o.OooO0o0(this.OooOoo0);
        }
    }

    public final int OooOO0() {
        int round = Math.round(this.OooOoO.OooO0o() * this.OooOo);
        int round2 = Math.round(this.OooOoOO.OooO0o() * this.OooOo);
        int round3 = Math.round(this.OooOoO0.OooO0o() * this.OooOo);
        int i = round != 0 ? 527 * round : 17;
        if (round2 != 0) {
            i = i * 31 * round2;
        }
        return round3 != 0 ? i * 31 * round3 : i;
    }

    public final LinearGradient OooOO0O() {
        long OooOO0 = OooOO0();
        LinearGradient linearGradient = this.OooOo00.get(OooOO0);
        if (linearGradient != null) {
            return linearGradient;
        }
        PointF OooO0oo = this.OooOoO.OooO0oo();
        PointF OooO0oo2 = this.OooOoOO.OooO0oo();
        oo0ooO OooO0oo3 = this.OooOoO0.OooO0oo();
        LinearGradient linearGradient2 = new LinearGradient(OooO0oo.x, OooO0oo.y, OooO0oo2.x, OooO0oo2.y, OooO(OooO0oo3.OooO00o()), OooO0oo3.OooO0O0(), Shader.TileMode.CLAMP);
        this.OooOo00.put(OooOO0, linearGradient2);
        return linearGradient2;
    }

    public final RadialGradient OooOO0o() {
        float f;
        float f2;
        long OooOO0 = OooOO0();
        RadialGradient radialGradient = this.OooOo0.get(OooOO0);
        if (radialGradient != null) {
            return radialGradient;
        }
        PointF OooO0oo = this.OooOoO.OooO0oo();
        PointF OooO0oo2 = this.OooOoOO.OooO0oo();
        oo0ooO OooO0oo3 = this.OooOoO0.OooO0oo();
        int[] OooO = OooO(OooO0oo3.OooO00o());
        float[] OooO0O0 = OooO0oo3.OooO0O0();
        RadialGradient radialGradient2 = new RadialGradient(OooO0oo.x, OooO0oo.y, (float) Math.hypot(OooO0oo2.x - f, OooO0oo2.y - f2), OooO, OooO0O0, Shader.TileMode.CLAMP);
        this.OooOo0.put(OooOO0, radialGradient2);
        return radialGradient2;
    }

    @Override // com.google.android.exoplayer2.util.o00O0O00
    public String getName() {
        return this.OooOOo;
    }
}
