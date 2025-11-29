package com.google.android.exoplayer2.util;

import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.o00OOO0O;
import com.google.android.exoplayer2.util.o0OOOO0o;
import java.util.List;

/* loaded from: classes3.dex */
public class o00OO0OO implements o00OOO0O.OooO0O0, o00O, o00OO00O {
    public final String OooO0OO;
    public final boolean OooO0Oo;
    public final o00OOO0O<?, PointF> OooO0o;
    public final o000OO00 OooO0o0;
    public final o00OOO0O<?, PointF> OooO0oO;
    public final o00OOO0O<?, Float> OooO0oo;
    public boolean OooOO0;
    public final Path OooO00o = new Path();
    public final RectF OooO0O0 = new RectF();
    public final o00O0 OooO = new o00O0();

    public o00OO0OO(o000OO00 o000oo00, o0o0000 o0o0000Var, o0OO0o o0oo0o) {
        this.OooO0OO = o0oo0o.OooO0OO();
        this.OooO0Oo = o0oo0o.OooO0o();
        this.OooO0o0 = o000oo00;
        this.OooO0o = o0oo0o.OooO0Oo().OooO00o();
        this.OooO0oO = o0oo0o.OooO0o0().OooO00o();
        this.OooO0oo = o0oo0o.OooO0O0().OooO00o();
        o0o0000Var.OooO0o0(this.OooO0o);
        o0o0000Var.OooO0o0(this.OooO0oO);
        o0o0000Var.OooO0o0(this.OooO0oo);
        this.OooO0o.OooO00o(this);
        this.OooO0oO.OooO00o(this);
        this.OooO0oo.OooO00o(this);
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
                    this.OooO.OooO00o(o00ooo0);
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
        this.OooOO0 = false;
        this.OooO0o0.invalidateSelf();
    }

    @Override // com.google.android.exoplayer2.util.o0oO0Ooo
    public <T> void OooO0oO(T t, @Nullable oOO0000<T> ooo0000) {
        if (t == o00oOoo.OooOO0o) {
            this.OooO0oO.OooOOO(ooo0000);
        } else if (t == o00oOoo.OooOOO) {
            this.OooO0o.OooOOO(ooo0000);
        } else if (t == o00oOoo.OooOOO0) {
            this.OooO0oo.OooOOO(ooo0000);
        }
    }

    @Override // com.google.android.exoplayer2.util.o00O0O00
    public String getName() {
        return this.OooO0OO;
    }

    @Override // com.google.android.exoplayer2.util.o00OO00O
    public Path getPath() {
        if (this.OooOO0) {
            return this.OooO00o;
        }
        this.OooO00o.reset();
        if (this.OooO0Oo) {
            this.OooOO0 = true;
            return this.OooO00o;
        }
        PointF OooO0oo = this.OooO0oO.OooO0oo();
        float f = OooO0oo.x / 2.0f;
        float f2 = OooO0oo.y / 2.0f;
        o00OOO0O<?, Float> o00ooo0o = this.OooO0oo;
        float OooOOOo = o00ooo0o == null ? 0.0f : ((o00OOOOo) o00ooo0o).OooOOOo();
        float min = Math.min(f, f2);
        if (OooOOOo > min) {
            OooOOOo = min;
        }
        PointF OooO0oo2 = this.OooO0o.OooO0oo();
        this.OooO00o.moveTo(OooO0oo2.x + f, (OooO0oo2.y - f2) + OooOOOo);
        this.OooO00o.lineTo(OooO0oo2.x + f, (OooO0oo2.y + f2) - OooOOOo);
        int i = (OooOOOo > 0.0f ? 1 : (OooOOOo == 0.0f ? 0 : -1));
        if (i > 0) {
            RectF rectF = this.OooO0O0;
            float f3 = OooO0oo2.x;
            float f4 = OooOOOo * 2.0f;
            float f5 = OooO0oo2.y;
            rectF.set((f3 + f) - f4, (f5 + f2) - f4, f3 + f, f5 + f2);
            this.OooO00o.arcTo(this.OooO0O0, 0.0f, 90.0f, false);
        }
        this.OooO00o.lineTo((OooO0oo2.x - f) + OooOOOo, OooO0oo2.y + f2);
        if (i > 0) {
            RectF rectF2 = this.OooO0O0;
            float f6 = OooO0oo2.x;
            float f7 = OooO0oo2.y;
            float f8 = OooOOOo * 2.0f;
            rectF2.set(f6 - f, (f7 + f2) - f8, (f6 - f) + f8, f7 + f2);
            this.OooO00o.arcTo(this.OooO0O0, 90.0f, 90.0f, false);
        }
        this.OooO00o.lineTo(OooO0oo2.x - f, (OooO0oo2.y - f2) + OooOOOo);
        if (i > 0) {
            RectF rectF3 = this.OooO0O0;
            float f9 = OooO0oo2.x;
            float f10 = OooO0oo2.y;
            float f11 = OooOOOo * 2.0f;
            rectF3.set(f9 - f, f10 - f2, (f9 - f) + f11, (f10 - f2) + f11);
            this.OooO00o.arcTo(this.OooO0O0, 180.0f, 90.0f, false);
        }
        this.OooO00o.lineTo((OooO0oo2.x + f) - OooOOOo, OooO0oo2.y - f2);
        if (i > 0) {
            RectF rectF4 = this.OooO0O0;
            float f12 = OooO0oo2.x;
            float f13 = OooOOOo * 2.0f;
            float f14 = OooO0oo2.y;
            rectF4.set((f12 + f) - f13, f14 - f2, f12 + f, (f14 - f2) + f13);
            this.OooO00o.arcTo(this.OooO0O0, 270.0f, 90.0f, false);
        }
        this.OooO00o.close();
        this.OooO.OooO0O0(this.OooO00o);
        this.OooOO0 = true;
        return this.OooO00o;
    }
}
