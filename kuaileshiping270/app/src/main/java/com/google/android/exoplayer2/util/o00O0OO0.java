package com.google.android.exoplayer2.util;

import android.graphics.Path;
import android.graphics.PointF;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.o00OOO0O;
import com.google.android.exoplayer2.util.o0OOOO0o;
import java.util.List;

/* loaded from: classes3.dex */
public class o00O0OO0 implements o00OO00O, o00OOO0O.OooO0O0, o00O {
    public final String OooO0O0;
    public final o000OO00 OooO0OO;
    public final o00OOO0O<?, PointF> OooO0Oo;
    public final o0OO000o OooO0o;
    public final o00OOO0O<?, PointF> OooO0o0;
    public boolean OooO0oo;
    public final Path OooO00o = new Path();
    public final o00O0 OooO0oO = new o00O0();

    public o00O0OO0(o000OO00 o000oo00, o0o0000 o0o0000Var, o0OO000o o0oo000o) {
        this.OooO0O0 = o0oo000o.OooO0O0();
        this.OooO0OO = o000oo00;
        this.OooO0Oo = o0oo000o.OooO0Oo().OooO00o();
        this.OooO0o0 = o0oo000o.OooO0OO().OooO00o();
        this.OooO0o = o0oo000o;
        o0o0000Var.OooO0o0(this.OooO0Oo);
        o0o0000Var.OooO0o0(this.OooO0o0);
        this.OooO0Oo.OooO00o(this);
        this.OooO0o0.OooO00o(this);
    }

    @Override // com.google.android.exoplayer2.util.o00OOO0O.OooO0O0
    public void OooO00o() {
        OooO0o0();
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

    @Override // com.google.android.exoplayer2.util.o0oO0Ooo
    public void OooO0OO(o0O00OOO o0o00ooo, int i, List<o0O00OOO> list, o0O00OOO o0o00ooo2) {
        oO0oO000.OooOOO0(o0o00ooo, i, list, o0o00ooo2, this);
    }

    public final void OooO0o0() {
        this.OooO0oo = false;
        this.OooO0OO.invalidateSelf();
    }

    @Override // com.google.android.exoplayer2.util.o0oO0Ooo
    public <T> void OooO0oO(T t, @Nullable oOO0000<T> ooo0000) {
        if (t == o00oOoo.OooOO0O) {
            this.OooO0Oo.OooOOO(ooo0000);
        } else if (t == o00oOoo.OooOOO) {
            this.OooO0o0.OooOOO(ooo0000);
        }
    }

    @Override // com.google.android.exoplayer2.util.o00O0O00
    public String getName() {
        return this.OooO0O0;
    }

    @Override // com.google.android.exoplayer2.util.o00OO00O
    public Path getPath() {
        if (this.OooO0oo) {
            return this.OooO00o;
        }
        this.OooO00o.reset();
        if (this.OooO0o.OooO0o0()) {
            this.OooO0oo = true;
            return this.OooO00o;
        }
        PointF OooO0oo = this.OooO0Oo.OooO0oo();
        float f = OooO0oo.x / 2.0f;
        float f2 = OooO0oo.y / 2.0f;
        float f3 = f * 0.55228f;
        float f4 = 0.55228f * f2;
        this.OooO00o.reset();
        if (this.OooO0o.OooO0o()) {
            float f5 = -f2;
            this.OooO00o.moveTo(0.0f, f5);
            float f6 = 0.0f - f3;
            float f7 = -f;
            float f8 = 0.0f - f4;
            this.OooO00o.cubicTo(f6, f5, f7, f8, f7, 0.0f);
            float f9 = f4 + 0.0f;
            this.OooO00o.cubicTo(f7, f9, f6, f2, 0.0f, f2);
            float f10 = f3 + 0.0f;
            this.OooO00o.cubicTo(f10, f2, f, f9, f, 0.0f);
            this.OooO00o.cubicTo(f, f8, f10, f5, 0.0f, f5);
        } else {
            float f11 = -f2;
            this.OooO00o.moveTo(0.0f, f11);
            float f12 = f3 + 0.0f;
            float f13 = 0.0f - f4;
            this.OooO00o.cubicTo(f12, f11, f, f13, f, 0.0f);
            float f14 = f4 + 0.0f;
            this.OooO00o.cubicTo(f, f14, f12, f2, 0.0f, f2);
            float f15 = 0.0f - f3;
            float f16 = -f;
            this.OooO00o.cubicTo(f15, f2, f16, f14, f16, 0.0f);
            this.OooO00o.cubicTo(f16, f13, f15, f11, 0.0f, f11);
        }
        PointF OooO0oo2 = this.OooO0o0.OooO0oo();
        this.OooO00o.offset(OooO0oo2.x, OooO0oo2.y);
        this.OooO00o.close();
        this.OooO0oO.OooO0O0(this.OooO00o);
        this.OooO0oo = true;
        return this.OooO00o;
    }
}
