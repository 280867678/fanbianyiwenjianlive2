package com.google.android.exoplayer2.util;

import android.graphics.Matrix;
import android.graphics.PointF;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.o00OOO0O;
import java.util.Collections;

/* loaded from: classes3.dex */
public class o0OoOoOo {
    @Nullable
    public o00OOO0O<Float, Float> OooO;
    public final Matrix OooO00o = new Matrix();
    public final Matrix OooO0O0;
    public final Matrix OooO0OO;
    public final Matrix OooO0Oo;
    @Nullable
    public o00OOO0O<PointF, PointF> OooO0o;
    public final float[] OooO0o0;
    @Nullable
    public o00OOO0O<?, PointF> OooO0oO;
    @Nullable
    public o00OOO0O<oOO000, oOO000> OooO0oo;
    @Nullable
    public o00OOO0O<Integer, Integer> OooOO0;
    @Nullable
    public o00OOOOo OooOO0O;
    @Nullable
    public o00OOOOo OooOO0o;
    @Nullable
    public o00OOO0O<?, Float> OooOOO;
    @Nullable
    public o00OOO0O<?, Float> OooOOO0;

    public o0OoOoOo(o0oOo0O0 o0ooo0o0) {
        this.OooO0o = o0ooo0o0.OooO0OO() == null ? null : o0ooo0o0.OooO0OO().OooO00o();
        this.OooO0oO = o0ooo0o0.OooO0o() == null ? null : o0ooo0o0.OooO0o().OooO00o();
        this.OooO0oo = o0ooo0o0.OooO0oo() == null ? null : o0ooo0o0.OooO0oo().OooO00o();
        this.OooO = o0ooo0o0.OooO0oO() == null ? null : o0ooo0o0.OooO0oO().OooO00o();
        o00OOOOo o00ooooo = o0ooo0o0.OooO() == null ? null : (o00OOOOo) o0ooo0o0.OooO().OooO00o();
        this.OooOO0O = o00ooooo;
        if (o00ooooo != null) {
            this.OooO0O0 = new Matrix();
            this.OooO0OO = new Matrix();
            this.OooO0Oo = new Matrix();
            this.OooO0o0 = new float[9];
        } else {
            this.OooO0O0 = null;
            this.OooO0OO = null;
            this.OooO0Oo = null;
            this.OooO0o0 = null;
        }
        this.OooOO0o = o0ooo0o0.OooOO0() == null ? null : (o00OOOOo) o0ooo0o0.OooOO0().OooO00o();
        if (o0ooo0o0.OooO0o0() != null) {
            this.OooOO0 = o0ooo0o0.OooO0o0().OooO00o();
        }
        if (o0ooo0o0.OooOO0O() != null) {
            this.OooOOO0 = o0ooo0o0.OooOO0O().OooO00o();
        } else {
            this.OooOOO0 = null;
        }
        if (o0ooo0o0.OooO0Oo() != null) {
            this.OooOOO = o0ooo0o0.OooO0Oo().OooO00o();
        } else {
            this.OooOOO = null;
        }
    }

    @Nullable
    public o00OOO0O<?, Float> OooO() {
        return this.OooOOO0;
    }

    public void OooO00o(o0o0000 o0o0000Var) {
        o0o0000Var.OooO0o0(this.OooOO0);
        o0o0000Var.OooO0o0(this.OooOOO0);
        o0o0000Var.OooO0o0(this.OooOOO);
        o0o0000Var.OooO0o0(this.OooO0o);
        o0o0000Var.OooO0o0(this.OooO0oO);
        o0o0000Var.OooO0o0(this.OooO0oo);
        o0o0000Var.OooO0o0(this.OooO);
        o0o0000Var.OooO0o0(this.OooOO0O);
        o0o0000Var.OooO0o0(this.OooOO0o);
    }

    public void OooO0O0(o00OOO0O.OooO0O0 oooO0O0) {
        o00OOO0O<Integer, Integer> o00ooo0o = this.OooOO0;
        if (o00ooo0o != null) {
            o00ooo0o.OooO00o(oooO0O0);
        }
        o00OOO0O<?, Float> o00ooo0o2 = this.OooOOO0;
        if (o00ooo0o2 != null) {
            o00ooo0o2.OooO00o(oooO0O0);
        }
        o00OOO0O<?, Float> o00ooo0o3 = this.OooOOO;
        if (o00ooo0o3 != null) {
            o00ooo0o3.OooO00o(oooO0O0);
        }
        o00OOO0O<PointF, PointF> o00ooo0o4 = this.OooO0o;
        if (o00ooo0o4 != null) {
            o00ooo0o4.OooO00o(oooO0O0);
        }
        o00OOO0O<?, PointF> o00ooo0o5 = this.OooO0oO;
        if (o00ooo0o5 != null) {
            o00ooo0o5.OooO00o(oooO0O0);
        }
        o00OOO0O<oOO000, oOO000> o00ooo0o6 = this.OooO0oo;
        if (o00ooo0o6 != null) {
            o00ooo0o6.OooO00o(oooO0O0);
        }
        o00OOO0O<Float, Float> o00ooo0o7 = this.OooO;
        if (o00ooo0o7 != null) {
            o00ooo0o7.OooO00o(oooO0O0);
        }
        o00OOOOo o00ooooo = this.OooOO0O;
        if (o00ooooo != null) {
            o00ooooo.OooO00o(oooO0O0);
        }
        o00OOOOo o00ooooo2 = this.OooOO0o;
        if (o00ooooo2 != null) {
            o00ooooo2.OooO00o(oooO0O0);
        }
    }

    public <T> boolean OooO0OO(T t, @Nullable oOO0000<T> ooo0000) {
        if (t == o00oOoo.OooO0o) {
            o00OOO0O<PointF, PointF> o00ooo0o = this.OooO0o;
            if (o00ooo0o == null) {
                this.OooO0o = new o0O000Oo(ooo0000, new PointF());
                return true;
            }
            o00ooo0o.OooOOO(ooo0000);
            return true;
        } else if (t == o00oOoo.OooO0oO) {
            o00OOO0O<?, PointF> o00ooo0o2 = this.OooO0oO;
            if (o00ooo0o2 == null) {
                this.OooO0oO = new o0O000Oo(ooo0000, new PointF());
                return true;
            }
            o00ooo0o2.OooOOO(ooo0000);
            return true;
        } else {
            if (t == o00oOoo.OooO0oo) {
                o00OOO0O<?, PointF> o00ooo0o3 = this.OooO0oO;
                if (o00ooo0o3 instanceof o0O000) {
                    ((o0O000) o00ooo0o3).OooOOo(ooo0000);
                    return true;
                }
            }
            if (t == o00oOoo.OooO) {
                o00OOO0O<?, PointF> o00ooo0o4 = this.OooO0oO;
                if (o00ooo0o4 instanceof o0O000) {
                    ((o0O000) o00ooo0o4).OooOOoo(ooo0000);
                    return true;
                }
            }
            if (t == o00oOoo.OooOOOO) {
                o00OOO0O<oOO000, oOO000> o00ooo0o5 = this.OooO0oo;
                if (o00ooo0o5 == null) {
                    this.OooO0oo = new o0O000Oo(ooo0000, new oOO000());
                    return true;
                }
                o00ooo0o5.OooOOO(ooo0000);
                return true;
            } else if (t == o00oOoo.OooOOOo) {
                o00OOO0O<Float, Float> o00ooo0o6 = this.OooO;
                if (o00ooo0o6 == null) {
                    this.OooO = new o0O000Oo(ooo0000, Float.valueOf(0.0f));
                    return true;
                }
                o00ooo0o6.OooOOO(ooo0000);
                return true;
            } else if (t == o00oOoo.OooO0OO) {
                o00OOO0O<Integer, Integer> o00ooo0o7 = this.OooOO0;
                if (o00ooo0o7 == null) {
                    this.OooOO0 = new o0O000Oo(ooo0000, 100);
                    return true;
                }
                o00ooo0o7.OooOOO(ooo0000);
                return true;
            } else if (t == o00oOoo.OooOoo) {
                o00OOO0O<?, Float> o00ooo0o8 = this.OooOOO0;
                if (o00ooo0o8 == null) {
                    this.OooOOO0 = new o0O000Oo(ooo0000, Float.valueOf(100.0f));
                    return true;
                }
                o00ooo0o8.OooOOO(ooo0000);
                return true;
            } else if (t == o00oOoo.OooOooO) {
                o00OOO0O<?, Float> o00ooo0o9 = this.OooOOO;
                if (o00ooo0o9 == null) {
                    this.OooOOO = new o0O000Oo(ooo0000, Float.valueOf(100.0f));
                    return true;
                }
                o00ooo0o9.OooOOO(ooo0000);
                return true;
            } else if (t == o00oOoo.OooOOo0) {
                if (this.OooOO0O == null) {
                    this.OooOO0O = new o00OOOOo(Collections.singletonList(new C1706oO(Float.valueOf(0.0f))));
                }
                this.OooOO0O.OooOOO(ooo0000);
                return true;
            } else if (t != o00oOoo.OooOOo) {
                return false;
            } else {
                if (this.OooOO0o == null) {
                    this.OooOO0o = new o00OOOOo(Collections.singletonList(new C1706oO(Float.valueOf(0.0f))));
                }
                this.OooOO0o.OooOOO(ooo0000);
                return true;
            }
        }
    }

    public final void OooO0Oo() {
        for (int i = 0; i < 9; i++) {
            this.OooO0o0[i] = 0.0f;
        }
    }

    public Matrix OooO0o() {
        float f;
        this.OooO00o.reset();
        o00OOO0O<?, PointF> o00ooo0o = this.OooO0oO;
        if (o00ooo0o != null) {
            PointF OooO0oo = o00ooo0o.OooO0oo();
            if (!(OooO0oo.x == 0.0f && OooO0oo.y == 0.0f)) {
                this.OooO00o.preTranslate(OooO0oo.x, OooO0oo.y);
            }
        }
        o00OOO0O<Float, Float> o00ooo0o2 = this.OooO;
        if (o00ooo0o2 != null) {
            if (o00ooo0o2 instanceof o0O000Oo) {
                f = o00ooo0o2.OooO0oo().floatValue();
            } else {
                f = ((o00OOOOo) o00ooo0o2).OooOOOo();
            }
            if (f != 0.0f) {
                this.OooO00o.preRotate(f);
            }
        }
        o00OOOOo o00ooooo = this.OooOO0O;
        if (o00ooooo != null) {
            o00OOOOo o00ooooo2 = this.OooOO0o;
            float cos = o00ooooo2 == null ? 0.0f : (float) Math.cos(Math.toRadians((-o00ooooo2.OooOOOo()) + 90.0f));
            o00OOOOo o00ooooo3 = this.OooOO0o;
            float sin = o00ooooo3 == null ? 1.0f : (float) Math.sin(Math.toRadians((-o00ooooo3.OooOOOo()) + 90.0f));
            float tan = (float) Math.tan(Math.toRadians(o00ooooo.OooOOOo()));
            OooO0Oo();
            float[] fArr = this.OooO0o0;
            fArr[0] = cos;
            fArr[1] = sin;
            float f2 = -sin;
            fArr[3] = f2;
            fArr[4] = cos;
            fArr[8] = 1.0f;
            this.OooO0O0.setValues(fArr);
            OooO0Oo();
            float[] fArr2 = this.OooO0o0;
            fArr2[0] = 1.0f;
            fArr2[3] = tan;
            fArr2[4] = 1.0f;
            fArr2[8] = 1.0f;
            this.OooO0OO.setValues(fArr2);
            OooO0Oo();
            float[] fArr3 = this.OooO0o0;
            fArr3[0] = cos;
            fArr3[1] = f2;
            fArr3[3] = sin;
            fArr3[4] = cos;
            fArr3[8] = 1.0f;
            this.OooO0Oo.setValues(fArr3);
            this.OooO0OO.preConcat(this.OooO0O0);
            this.OooO0Oo.preConcat(this.OooO0OO);
            this.OooO00o.preConcat(this.OooO0Oo);
        }
        o00OOO0O<oOO000, oOO000> o00ooo0o3 = this.OooO0oo;
        if (o00ooo0o3 != null) {
            oOO000 OooO0oo2 = o00ooo0o3.OooO0oo();
            if (!(OooO0oo2.OooO0O0() == 1.0f && OooO0oo2.OooO0OO() == 1.0f)) {
                this.OooO00o.preScale(OooO0oo2.OooO0O0(), OooO0oo2.OooO0OO());
            }
        }
        o00OOO0O<PointF, PointF> o00ooo0o4 = this.OooO0o;
        if (o00ooo0o4 != null) {
            PointF OooO0oo3 = o00ooo0o4.OooO0oo();
            if (!(OooO0oo3.x == 0.0f && OooO0oo3.y == 0.0f)) {
                this.OooO00o.preTranslate(-OooO0oo3.x, -OooO0oo3.y);
            }
        }
        return this.OooO00o;
    }

    @Nullable
    public o00OOO0O<?, Float> OooO0o0() {
        return this.OooOOO;
    }

    public Matrix OooO0oO(float f) {
        o00OOO0O<?, PointF> o00ooo0o = this.OooO0oO;
        PointF pointF = null;
        PointF OooO0oo = o00ooo0o == null ? null : o00ooo0o.OooO0oo();
        o00OOO0O<oOO000, oOO000> o00ooo0o2 = this.OooO0oo;
        oOO000 OooO0oo2 = o00ooo0o2 == null ? null : o00ooo0o2.OooO0oo();
        this.OooO00o.reset();
        if (OooO0oo != null) {
            this.OooO00o.preTranslate(OooO0oo.x * f, OooO0oo.y * f);
        }
        if (OooO0oo2 != null) {
            double d = f;
            this.OooO00o.preScale((float) Math.pow(OooO0oo2.OooO0O0(), d), (float) Math.pow(OooO0oo2.OooO0OO(), d));
        }
        o00OOO0O<Float, Float> o00ooo0o3 = this.OooO;
        if (o00ooo0o3 != null) {
            float floatValue = o00ooo0o3.OooO0oo().floatValue();
            o00OOO0O<PointF, PointF> o00ooo0o4 = this.OooO0o;
            if (o00ooo0o4 != null) {
                pointF = o00ooo0o4.OooO0oo();
            }
            Matrix matrix = this.OooO00o;
            float f2 = floatValue * f;
            float f3 = 0.0f;
            float f4 = pointF == null ? 0.0f : pointF.x;
            if (pointF != null) {
                f3 = pointF.y;
            }
            matrix.preRotate(f2, f4, f3);
        }
        return this.OooO00o;
    }

    @Nullable
    public o00OOO0O<?, Integer> OooO0oo() {
        return this.OooOO0;
    }

    public void OooOO0(float f) {
        o00OOO0O<Integer, Integer> o00ooo0o = this.OooOO0;
        if (o00ooo0o != null) {
            o00ooo0o.OooOOO0(f);
        }
        o00OOO0O<?, Float> o00ooo0o2 = this.OooOOO0;
        if (o00ooo0o2 != null) {
            o00ooo0o2.OooOOO0(f);
        }
        o00OOO0O<?, Float> o00ooo0o3 = this.OooOOO;
        if (o00ooo0o3 != null) {
            o00ooo0o3.OooOOO0(f);
        }
        o00OOO0O<PointF, PointF> o00ooo0o4 = this.OooO0o;
        if (o00ooo0o4 != null) {
            o00ooo0o4.OooOOO0(f);
        }
        o00OOO0O<?, PointF> o00ooo0o5 = this.OooO0oO;
        if (o00ooo0o5 != null) {
            o00ooo0o5.OooOOO0(f);
        }
        o00OOO0O<oOO000, oOO000> o00ooo0o6 = this.OooO0oo;
        if (o00ooo0o6 != null) {
            o00ooo0o6.OooOOO0(f);
        }
        o00OOO0O<Float, Float> o00ooo0o7 = this.OooO;
        if (o00ooo0o7 != null) {
            o00ooo0o7.OooOOO0(f);
        }
        o00OOOOo o00ooooo = this.OooOO0O;
        if (o00ooooo != null) {
            o00ooooo.OooOOO0(f);
        }
        o00OOOOo o00ooooo2 = this.OooOO0o;
        if (o00ooooo2 != null) {
            o00ooooo2.OooOOO0(f);
        }
    }
}
