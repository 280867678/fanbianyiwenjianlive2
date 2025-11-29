package com.google.android.exoplayer2.util;

import android.graphics.Path;
import android.graphics.PointF;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.o00OOO0O;
import com.google.android.exoplayer2.util.o0OO0o00;
import com.google.android.exoplayer2.util.o0OOOO0o;
import java.util.List;

/* loaded from: classes3.dex */
public class o00OO0O0 implements o00OO00O, o00OOO0O.OooO0O0, o00O {
    @Nullable
    public final o00OOO0O<?, Float> OooO;
    public final String OooO0O0;
    public final o000OO00 OooO0OO;
    public final o0OO0o00.OooO00o OooO0Oo;
    public final o00OOO0O<?, Float> OooO0o;
    public final boolean OooO0o0;
    public final o00OOO0O<?, PointF> OooO0oO;
    public final o00OOO0O<?, Float> OooO0oo;
    public final o00OOO0O<?, Float> OooOO0;
    @Nullable
    public final o00OOO0O<?, Float> OooOO0O;
    public final o00OOO0O<?, Float> OooOO0o;
    public boolean OooOOO;
    public final Path OooO00o = new Path();
    public final o00O0 OooOOO0 = new o00O0();

    /* loaded from: classes3.dex */
    public static /* synthetic */ class OooO00o {
        public static final /* synthetic */ int[] OooO00o;

        static {
            int[] iArr = new int[o0OO0o00.OooO00o.values().length];
            OooO00o = iArr;
            try {
                iArr[o0OO0o00.OooO00o.STAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                OooO00o[o0OO0o00.OooO00o.POLYGON.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public o00OO0O0(o000OO00 o000oo00, o0o0000 o0o0000Var, o0OO0o00 o0oo0o00) {
        this.OooO0OO = o000oo00;
        this.OooO0O0 = o0oo0o00.OooO0Oo();
        this.OooO0Oo = o0oo0o00.OooOO0();
        this.OooO0o0 = o0oo0o00.OooOO0O();
        this.OooO0o = o0oo0o00.OooO0oO().OooO00o();
        this.OooO0oO = o0oo0o00.OooO0oo().OooO00o();
        this.OooO0oo = o0oo0o00.OooO().OooO00o();
        this.OooOO0 = o0oo0o00.OooO0o0().OooO00o();
        this.OooOO0o = o0oo0o00.OooO0o().OooO00o();
        if (this.OooO0Oo == o0OO0o00.OooO00o.STAR) {
            this.OooO = o0oo0o00.OooO0O0().OooO00o();
            this.OooOO0O = o0oo0o00.OooO0OO().OooO00o();
        } else {
            this.OooO = null;
            this.OooOO0O = null;
        }
        o0o0000Var.OooO0o0(this.OooO0o);
        o0o0000Var.OooO0o0(this.OooO0oO);
        o0o0000Var.OooO0o0(this.OooO0oo);
        o0o0000Var.OooO0o0(this.OooOO0);
        o0o0000Var.OooO0o0(this.OooOO0o);
        if (this.OooO0Oo == o0OO0o00.OooO00o.STAR) {
            o0o0000Var.OooO0o0(this.OooO);
            o0o0000Var.OooO0o0(this.OooOO0O);
        }
        this.OooO0o.OooO00o(this);
        this.OooO0oO.OooO00o(this);
        this.OooO0oo.OooO00o(this);
        this.OooOO0.OooO00o(this);
        this.OooOO0o.OooO00o(this);
        if (this.OooO0Oo == o0OO0o00.OooO00o.STAR) {
            this.OooO.OooO00o(this);
            this.OooOO0O.OooO00o(this);
        }
    }

    public final void OooO() {
        this.OooOOO = false;
        this.OooO0OO.invalidateSelf();
    }

    @Override // com.google.android.exoplayer2.util.o00OOO0O.OooO0O0
    public void OooO00o() {
        OooO();
    }

    @Override // com.google.android.exoplayer2.util.o00O0O00
    public void OooO0O0(List<o00O0O00> list, List<o00O0O00> list2) {
        for (int i = 0; i < list.size(); i++) {
            o00O0O00 o00o0o00 = list.get(i);
            if (o00o0o00 instanceof o00OOO0) {
                o00OOO0 o00ooo0 = (o00OOO0) o00o0o00;
                if (o00ooo0.OooO() == o0OOOO0o.OooO00o.SIMULTANEOUSLY) {
                    this.OooOOO0.OooO00o(o00ooo0);
                    o00ooo0.OooO0OO(this);
                }
            }
        }
    }

    @Override // com.google.android.exoplayer2.util.o0oO0Ooo
    public void OooO0OO(o0O00OOO o0o00ooo, int i, List<o0O00OOO> list, o0O00OOO o0o00ooo2) {
        oO0oO000.OooOOO0(o0o00ooo, i, list, o0o00ooo2, this);
    }

    public final void OooO0o0() {
        o00OOO0O<?, Float> o00ooo0o;
        double d;
        double d2;
        double d3;
        int i;
        int floor = (int) Math.floor(this.OooO0o.OooO0oo().floatValue());
        double radians = Math.toRadians((this.OooO0oo == null ? 0.0d : o00ooo0o.OooO0oo().floatValue()) - 90.0d);
        double d4 = floor;
        float floatValue = this.OooOO0o.OooO0oo().floatValue() / 100.0f;
        float floatValue2 = this.OooOO0.OooO0oo().floatValue();
        double d5 = floatValue2;
        float cos = (float) (Math.cos(radians) * d5);
        float sin = (float) (Math.sin(radians) * d5);
        this.OooO00o.moveTo(cos, sin);
        double d6 = (float) (6.283185307179586d / d4);
        double d7 = radians + d6;
        double ceil = Math.ceil(d4);
        int i2 = 0;
        while (i2 < ceil) {
            float cos2 = (float) (Math.cos(d7) * d5);
            ceil = ceil;
            float sin2 = (float) (d5 * Math.sin(d7));
            if (floatValue != 0.0f) {
                d3 = d5;
                i = i2;
                d2 = d7;
                double atan2 = (float) (Math.atan2(sin, cos) - 1.5707963267948966d);
                float cos3 = (float) Math.cos(atan2);
                d = d6;
                double atan22 = (float) (Math.atan2(sin2, cos2) - 1.5707963267948966d);
                float f = floatValue2 * floatValue * 0.25f;
                this.OooO00o.cubicTo(cos - (cos3 * f), sin - (((float) Math.sin(atan2)) * f), cos2 + (((float) Math.cos(atan22)) * f), sin2 + (f * ((float) Math.sin(atan22))), cos2, sin2);
            } else {
                d2 = d7;
                d3 = d5;
                d = d6;
                i = i2;
                this.OooO00o.lineTo(cos2, sin2);
            }
            d7 = d2 + d;
            i2 = i + 1;
            sin = sin2;
            cos = cos2;
            d5 = d3;
            d6 = d;
        }
        PointF OooO0oo = this.OooO0oO.OooO0oo();
        this.OooO00o.offset(OooO0oo.x, OooO0oo.y);
        this.OooO00o.close();
    }

    @Override // com.google.android.exoplayer2.util.o0oO0Ooo
    public <T> void OooO0oO(T t, @Nullable oOO0000<T> ooo0000) {
        o00OOO0O<?, Float> o00ooo0o;
        o00OOO0O<?, Float> o00ooo0o2;
        if (t == o00oOoo.OooOo0o) {
            this.OooO0o.OooOOO(ooo0000);
        } else if (t == o00oOoo.OooOo) {
            this.OooO0oo.OooOOO(ooo0000);
        } else if (t == o00oOoo.OooOOO) {
            this.OooO0oO.OooOOO(ooo0000);
        } else if (t == o00oOoo.OooOoO0 && (o00ooo0o2 = this.OooO) != null) {
            o00ooo0o2.OooOOO(ooo0000);
        } else if (t == o00oOoo.OooOoO) {
            this.OooOO0.OooOOO(ooo0000);
        } else if (t == o00oOoo.OooOoOO && (o00ooo0o = this.OooOO0O) != null) {
            o00ooo0o.OooOOO(ooo0000);
        } else if (t == o00oOoo.OooOoo0) {
            this.OooOO0o.OooOOO(ooo0000);
        }
    }

    public final void OooO0oo() {
        o00OOO0O<?, Float> o00ooo0o;
        double d;
        int i;
        float f;
        float f2;
        float f3;
        double d2;
        float f4;
        float f5;
        double d3;
        float f6;
        float f7;
        float f8;
        float f9;
        float floatValue = this.OooO0o.OooO0oo().floatValue();
        double radians = Math.toRadians((this.OooO0oo == null ? 0.0d : o00ooo0o.OooO0oo().floatValue()) - 90.0d);
        double d4 = floatValue;
        float f10 = (float) (6.283185307179586d / d4);
        float f11 = f10 / 2.0f;
        float f12 = floatValue - ((int) floatValue);
        int i2 = (f12 > 0.0f ? 1 : (f12 == 0.0f ? 0 : -1));
        if (i2 != 0) {
            radians += (1.0f - f12) * f11;
        }
        float floatValue2 = this.OooOO0.OooO0oo().floatValue();
        float floatValue3 = this.OooO.OooO0oo().floatValue();
        o00OOO0O<?, Float> o00ooo0o2 = this.OooOO0O;
        float floatValue4 = o00ooo0o2 != null ? o00ooo0o2.OooO0oo().floatValue() / 100.0f : 0.0f;
        o00OOO0O<?, Float> o00ooo0o3 = this.OooOO0o;
        float floatValue5 = o00ooo0o3 != null ? o00ooo0o3.OooO0oo().floatValue() / 100.0f : 0.0f;
        if (i2 != 0) {
            f = ((floatValue2 - floatValue3) * f12) + floatValue3;
            i = i2;
            double d5 = f;
            d = d4;
            f3 = (float) (d5 * Math.cos(radians));
            f2 = (float) (d5 * Math.sin(radians));
            this.OooO00o.moveTo(f3, f2);
            d2 = radians + ((f10 * f12) / 2.0f);
        } else {
            d = d4;
            i = i2;
            double d6 = floatValue2;
            float cos = (float) (Math.cos(radians) * d6);
            float sin = (float) (d6 * Math.sin(radians));
            this.OooO00o.moveTo(cos, sin);
            d2 = radians + f11;
            f3 = cos;
            f2 = sin;
            f = 0.0f;
        }
        double ceil = Math.ceil(d) * 2.0d;
        int i3 = 0;
        boolean z = false;
        while (true) {
            double d7 = i3;
            if (d7 < ceil) {
                float f13 = z ? floatValue2 : floatValue3;
                int i4 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
                if (i4 == 0 || d7 != ceil - 2.0d) {
                    f4 = f10;
                    f5 = f11;
                } else {
                    f5 = (f10 * f12) / 2.0f;
                    f4 = f10;
                }
                if (i4 == 0 || d7 != ceil - 1.0d) {
                    f6 = f11;
                    d3 = d7;
                    f7 = f13;
                } else {
                    f6 = f11;
                    d3 = d7;
                    f7 = f;
                }
                double d8 = f7;
                double d9 = ceil;
                float cos2 = (float) (d8 * Math.cos(d2));
                float sin2 = (float) (d8 * Math.sin(d2));
                if (floatValue4 == 0.0f && floatValue5 == 0.0f) {
                    this.OooO00o.lineTo(cos2, sin2);
                    f9 = floatValue4;
                    f8 = f;
                } else {
                    f9 = floatValue4;
                    f8 = f;
                    double atan2 = (float) (Math.atan2(f2, f3) - 1.5707963267948966d);
                    float cos3 = (float) Math.cos(atan2);
                    float sin3 = (float) Math.sin(atan2);
                    double atan22 = (float) (Math.atan2(sin2, cos2) - 1.5707963267948966d);
                    float cos4 = (float) Math.cos(atan22);
                    float sin4 = (float) Math.sin(atan22);
                    float f14 = z ? f9 : floatValue5;
                    float f15 = z ? floatValue5 : f9;
                    float f16 = (z ? floatValue3 : floatValue2) * f14 * 0.47829f;
                    float f17 = cos3 * f16;
                    float f18 = f16 * sin3;
                    float f19 = (z ? floatValue2 : floatValue3) * f15 * 0.47829f;
                    float f20 = cos4 * f19;
                    float f21 = f19 * sin4;
                    if (i != 0) {
                        if (i3 == 0) {
                            f17 *= f12;
                            f18 *= f12;
                        } else if (d3 == d9 - 1.0d) {
                            f20 *= f12;
                            f21 *= f12;
                        }
                    }
                    this.OooO00o.cubicTo(f3 - f17, f2 - f18, cos2 + f20, sin2 + f21, cos2, sin2);
                }
                d2 += f5;
                z = !z;
                i3++;
                f3 = cos2;
                f2 = sin2;
                floatValue4 = f9;
                f = f8;
                f11 = f6;
                f10 = f4;
                ceil = d9;
            } else {
                PointF OooO0oo = this.OooO0oO.OooO0oo();
                this.OooO00o.offset(OooO0oo.x, OooO0oo.y);
                this.OooO00o.close();
                return;
            }
        }
    }

    @Override // com.google.android.exoplayer2.util.o00O0O00
    public String getName() {
        return this.OooO0O0;
    }

    @Override // com.google.android.exoplayer2.util.o00OO00O
    public Path getPath() {
        if (this.OooOOO) {
            return this.OooO00o;
        }
        this.OooO00o.reset();
        if (this.OooO0o0) {
            this.OooOOO = true;
            return this.OooO00o;
        }
        int i = OooO00o.OooO00o[this.OooO0Oo.ordinal()];
        if (i == 1) {
            OooO0oo();
        } else if (i == 2) {
            OooO0o0();
        }
        this.OooO00o.close();
        this.OooOOO0.OooO0O0(this.OooO00o);
        this.OooOOO = true;
        return this.OooO00o;
    }
}
