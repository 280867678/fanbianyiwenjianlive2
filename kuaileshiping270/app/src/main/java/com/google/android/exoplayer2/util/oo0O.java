package com.google.android.exoplayer2.util;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.o00OOO0O;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;

/* loaded from: classes3.dex */
public class oo0O implements o00O0O0O, o00OO00O, oo0oOO0, o00OOO0O.OooO0O0, o00O {
    public final o0OoOoOo OooO;
    public final Matrix OooO00o = new Matrix();
    public final Path OooO0O0 = new Path();
    public final o000OO00 OooO0OO;
    public final o0o0000 OooO0Oo;
    public final boolean OooO0o;
    public final String OooO0o0;
    public final o00OOO0O<Float, Float> OooO0oO;
    public final o00OOO0O<Float, Float> OooO0oo;
    public o00O0O0 OooOO0;

    public oo0O(o000OO00 o000oo00, o0o0000 o0o0000Var, o0OO0oO0 o0oo0oo0) {
        this.OooO0OO = o000oo00;
        this.OooO0Oo = o0o0000Var;
        this.OooO0o0 = o0oo0oo0.OooO0OO();
        this.OooO0o = o0oo0oo0.OooO0o();
        o00OOO0O<Float, Float> OooO00o = o0oo0oo0.OooO0O0().OooO00o();
        this.OooO0oO = OooO00o;
        o0o0000Var.OooO0o0(OooO00o);
        this.OooO0oO.OooO00o(this);
        o00OOO0O<Float, Float> OooO00o2 = o0oo0oo0.OooO0Oo().OooO00o();
        this.OooO0oo = OooO00o2;
        o0o0000Var.OooO0o0(OooO00o2);
        this.OooO0oo.OooO00o(this);
        o0OoOoOo OooO0O0 = o0oo0oo0.OooO0o0().OooO0O0();
        this.OooO = OooO0O0;
        OooO0O0.OooO00o(o0o0000Var);
        this.OooO.OooO0O0(this);
    }

    @Override // com.google.android.exoplayer2.util.o00OOO0O.OooO0O0
    public void OooO00o() {
        this.OooO0OO.invalidateSelf();
    }

    @Override // com.google.android.exoplayer2.util.o00O0O00
    public void OooO0O0(List<o00O0O00> list, List<o00O0O00> list2) {
        this.OooOO0.OooO0O0(list, list2);
    }

    @Override // com.google.android.exoplayer2.util.o0oO0Ooo
    public void OooO0OO(o0O00OOO o0o00ooo, int i, List<o0O00OOO> list, o0O00OOO o0o00ooo2) {
        oO0oO000.OooOOO0(o0o00ooo, i, list, o0o00ooo2, this);
    }

    @Override // com.google.android.exoplayer2.util.o00O0O0O
    public void OooO0Oo(RectF rectF, Matrix matrix, boolean z) {
        this.OooOO0.OooO0Oo(rectF, matrix, z);
    }

    @Override // com.google.android.exoplayer2.util.o00O0O0O
    public void OooO0o(Canvas canvas, Matrix matrix, int i) {
        float floatValue = this.OooO0oO.OooO0oo().floatValue();
        float floatValue2 = this.OooO0oo.OooO0oo().floatValue();
        float floatValue3 = this.OooO.OooO().OooO0oo().floatValue() / 100.0f;
        float floatValue4 = this.OooO.OooO0o0().OooO0oo().floatValue() / 100.0f;
        for (int i2 = ((int) floatValue) - 1; i2 >= 0; i2--) {
            this.OooO00o.set(matrix);
            float f = i2;
            this.OooO00o.preConcat(this.OooO.OooO0oO(f + floatValue2));
            this.OooOO0.OooO0o(canvas, this.OooO00o, (int) (i * oO0oO000.OooOO0O(floatValue3, floatValue4, f / floatValue)));
        }
    }

    @Override // com.google.android.exoplayer2.util.oo0oOO0
    public void OooO0o0(ListIterator<o00O0O00> listIterator) {
        if (this.OooOO0 == null) {
            while (listIterator.hasPrevious() && listIterator.previous() != this) {
            }
            ArrayList arrayList = new ArrayList();
            while (listIterator.hasPrevious()) {
                arrayList.add(listIterator.previous());
                listIterator.remove();
            }
            Collections.reverse(arrayList);
            this.OooOO0 = new o00O0O0(this.OooO0OO, this.OooO0Oo, "Repeater", this.OooO0o, arrayList, null);
        }
    }

    @Override // com.google.android.exoplayer2.util.o0oO0Ooo
    public <T> void OooO0oO(T t, @Nullable oOO0000<T> ooo0000) {
        if (!this.OooO.OooO0OO(t, ooo0000)) {
            if (t == o00oOoo.OooOo0) {
                this.OooO0oO.OooOOO(ooo0000);
            } else if (t == o00oOoo.OooOo0O) {
                this.OooO0oo.OooOOO(ooo0000);
            }
        }
    }

    @Override // com.google.android.exoplayer2.util.o00O0O00
    public String getName() {
        return this.OooO0o0;
    }

    @Override // com.google.android.exoplayer2.util.o00OO00O
    public Path getPath() {
        Path path = this.OooOO0.getPath();
        this.OooO0O0.reset();
        float floatValue = this.OooO0oO.OooO0oo().floatValue();
        float floatValue2 = this.OooO0oo.OooO0oo().floatValue();
        for (int i = ((int) floatValue) - 1; i >= 0; i--) {
            this.OooO00o.set(this.OooO.OooO0oO(i + floatValue2));
            this.OooO0O0.addPath(path, this.OooO00o);
        }
        return this.OooO0O0;
    }
}
