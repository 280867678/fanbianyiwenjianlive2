package com.google.android.exoplayer2.util;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import androidx.annotation.FloatRange;
import androidx.annotation.Nullable;
import androidx.collection.LongSparseArray;
import com.google.android.exoplayer2.util.ooo0Oo0;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public class oO0Oo extends o0o0000 {
    @Nullable
    public o00OOO0O<Float, Float> OooOoo0;
    public final List<o0o0000> OooOoo = new ArrayList();
    public final RectF OooOooO = new RectF();
    public final RectF OooOooo = new RectF();
    public final Paint Oooo000 = new Paint();

    /* loaded from: classes3.dex */
    public static /* synthetic */ class OooO00o {
        public static final /* synthetic */ int[] OooO00o;

        static {
            int[] iArr = new int[ooo0Oo0.OooO0O0.values().length];
            OooO00o = iArr;
            try {
                iArr[ooo0Oo0.OooO0O0.ADD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                OooO00o[ooo0Oo0.OooO0O0.INVERT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public oO0Oo(o000OO00 o000oo00, ooo0Oo0 ooo0oo0, List<ooo0Oo0> list, o000O0O0 o000o0o0) {
        super(o000oo00, ooo0oo0);
        int i;
        o0o0000 o0o0000Var;
        o0O0oo0o OooOo0 = ooo0oo0.OooOo0();
        if (OooOo0 != null) {
            o00OOO0O<Float, Float> OooO00o2 = OooOo0.OooO00o();
            this.OooOoo0 = OooO00o2;
            OooO0o0(OooO00o2);
            this.OooOoo0.OooO00o(this);
        } else {
            this.OooOoo0 = null;
        }
        LongSparseArray longSparseArray = new LongSparseArray(o000o0o0.OooOO0O().size());
        int size = list.size() - 1;
        o0o0000 o0o0000Var2 = null;
        while (true) {
            if (size >= 0) {
                ooo0Oo0 ooo0oo02 = list.get(size);
                o0o0000 OooOOoo = o0o0000.OooOOoo(this, ooo0oo02, o000oo00, o000o0o0);
                if (OooOOoo != null) {
                    longSparseArray.put(OooOOoo.OooOo0o().OooO0Oo(), OooOOoo);
                    if (o0o0000Var2 != null) {
                        o0o0000Var2.Oooo00O(OooOOoo);
                        o0o0000Var2 = null;
                    } else {
                        this.OooOoo.add(0, OooOOoo);
                        int i2 = OooO00o.OooO00o[ooo0oo02.OooO0oo().ordinal()];
                        if (i2 == 1 || i2 == 2) {
                            o0o0000Var2 = OooOOoo;
                        }
                    }
                }
                size--;
            }
        }
        for (i = 0; i < longSparseArray.size(); i++) {
            o0o0000 o0o0000Var3 = (o0o0000) longSparseArray.get(longSparseArray.keyAt(i));
            if (!(o0o0000Var3 == null || (o0o0000Var = (o0o0000) longSparseArray.get(o0o0000Var3.OooOo0o().OooOO0())) == null)) {
                o0o0000Var3.Oooo0(o0o0000Var);
            }
        }
    }

    @Override // com.google.android.exoplayer2.util.o0o0000, com.google.android.exoplayer2.util.o00O0O0O
    public void OooO0Oo(RectF rectF, Matrix matrix, boolean z) {
        super.OooO0Oo(rectF, matrix, z);
        for (int size = this.OooOoo.size() - 1; size >= 0; size--) {
            this.OooOooO.set(0.0f, 0.0f, 0.0f, 0.0f);
            this.OooOoo.get(size).OooO0Oo(this.OooOooO, this.OooOOO0, true);
            rectF.union(this.OooOooO);
        }
    }

    @Override // com.google.android.exoplayer2.util.o0o0000, com.google.android.exoplayer2.util.o0oO0Ooo
    public <T> void OooO0oO(T t, @Nullable oOO0000<T> ooo0000) {
        super.OooO0oO(t, ooo0000);
        if (t != o00oOoo.OooOooo) {
            return;
        }
        if (ooo0000 == null) {
            o00OOO0O<Float, Float> o00ooo0o = this.OooOoo0;
            if (o00ooo0o != null) {
                o00ooo0o.OooOOO(null);
                return;
            }
            return;
        }
        o0O000Oo o0o000oo = new o0O000Oo(ooo0000);
        this.OooOoo0 = o0o000oo;
        o0o000oo.OooO00o(this);
        OooO0o0(this.OooOoo0);
    }

    @Override // com.google.android.exoplayer2.util.o0o0000
    public void OooOOo(Canvas canvas, Matrix matrix, int i) {
        o000OO0O.OooO00o("CompositionLayer#draw");
        this.OooOooo.set(0.0f, 0.0f, this.OooOOOO.OooOO0o(), this.OooOOOO.OooOO0O());
        matrix.mapRect(this.OooOooo);
        boolean z = this.OooOOO.Oooo0() && this.OooOoo.size() > 1 && i != 255;
        if (z) {
            this.Oooo000.setAlpha(i);
            oOo00o00.OooOOO0(canvas, this.OooOooo, this.Oooo000);
        } else {
            canvas.save();
        }
        if (z) {
            i = 255;
        }
        for (int size = this.OooOoo.size() - 1; size >= 0; size--) {
            if (!this.OooOooo.isEmpty() ? canvas.clipRect(this.OooOooo) : true) {
                this.OooOoo.get(size).OooO0o(canvas, matrix, i);
            }
        }
        canvas.restore();
        o000OO0O.OooO0O0("CompositionLayer#draw");
    }

    @Override // com.google.android.exoplayer2.util.o0o0000
    public void Oooo000(o0O00OOO o0o00ooo, int i, List<o0O00OOO> list, o0O00OOO o0o00ooo2) {
        for (int i2 = 0; i2 < this.OooOoo.size(); i2++) {
            this.OooOoo.get(i2).OooO0OO(o0o00ooo, i, list, o0o00ooo2);
        }
    }

    @Override // com.google.android.exoplayer2.util.o0o0000
    public void Oooo00o(boolean z) {
        super.Oooo00o(z);
        for (o0o0000 o0o0000Var : this.OooOoo) {
            o0o0000Var.Oooo00o(z);
        }
    }

    @Override // com.google.android.exoplayer2.util.o0o0000
    public void Oooo0O0(@FloatRange(from = 0.0d, m1101to = 1.0d) float f) {
        super.Oooo0O0(f);
        if (this.OooOoo0 != null) {
            f = ((this.OooOoo0.OooO0oo().floatValue() * this.OooOOOO.OooO0O0().OooO()) - this.OooOOOO.OooO0O0().OooOOOo()) / (this.OooOOO.OooOOOo().OooO0o0() + 0.01f);
        }
        if (this.OooOoo0 == null) {
            f -= this.OooOOOO.OooOOo();
        }
        if (this.OooOOOO.OooOo0O() != 0.0f && !"__container".equals(this.OooOOOO.OooO())) {
            f /= this.OooOOOO.OooOo0O();
        }
        for (int size = this.OooOoo.size() - 1; size >= 0; size--) {
            this.OooOoo.get(size).Oooo0O0(f);
        }
    }
}
