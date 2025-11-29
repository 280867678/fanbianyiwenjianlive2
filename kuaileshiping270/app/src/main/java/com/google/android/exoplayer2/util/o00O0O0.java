package com.google.android.exoplayer2.util;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.o00OOO0O;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public class o00O0O0 implements o00O0O0O, o00OO00O, o00OOO0O.OooO0O0, o0oO0Ooo {
    public final o000OO00 OooO;
    public final Paint OooO00o;
    public final RectF OooO0O0;
    public final Matrix OooO0OO;
    public final Path OooO0Oo;
    public final String OooO0o;
    public final RectF OooO0o0;
    public final boolean OooO0oO;
    public final List<o00O0O00> OooO0oo;
    @Nullable
    public List<o00OO00O> OooOO0;
    @Nullable
    public o0OoOoOo OooOO0O;

    public o00O0O0(o000OO00 o000oo00, o0o0000 o0o0000Var, o0OOO0 o0ooo0) {
        this(o000oo00, o0o0000Var, o0ooo0.OooO0OO(), o0ooo0.OooO0Oo(), OooO0o0(o000oo00, o0o0000Var, o0ooo0.OooO0O0()), OooO0oo(o0ooo0.OooO0O0()));
    }

    public static List<o00O0O00> OooO0o0(o000OO00 o000oo00, o0o0000 o0o0000Var, List<oo0oO0> list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (int i = 0; i < list.size(); i++) {
            o00O0O00 OooO00o = list.get(i).OooO00o(o000oo00, o0o0000Var);
            if (OooO00o != null) {
                arrayList.add(OooO00o);
            }
        }
        return arrayList;
    }

    @Nullable
    public static o0oOo0O0 OooO0oo(List<oo0oO0> list) {
        for (int i = 0; i < list.size(); i++) {
            oo0oO0 oo0oo0 = list.get(i);
            if (oo0oo0 instanceof o0oOo0O0) {
                return (o0oOo0O0) oo0oo0;
            }
        }
        return null;
    }

    public List<o00OO00O> OooO() {
        if (this.OooOO0 == null) {
            this.OooOO0 = new ArrayList();
            for (int i = 0; i < this.OooO0oo.size(); i++) {
                o00O0O00 o00o0o00 = this.OooO0oo.get(i);
                if (o00o0o00 instanceof o00OO00O) {
                    this.OooOO0.add((o00OO00O) o00o0o00);
                }
            }
        }
        return this.OooOO0;
    }

    @Override // com.google.android.exoplayer2.util.o00OOO0O.OooO0O0
    public void OooO00o() {
        this.OooO.invalidateSelf();
    }

    @Override // com.google.android.exoplayer2.util.o00O0O00
    public void OooO0O0(List<o00O0O00> list, List<o00O0O00> list2) {
        ArrayList arrayList = new ArrayList(list.size() + this.OooO0oo.size());
        arrayList.addAll(list);
        for (int size = this.OooO0oo.size() - 1; size >= 0; size--) {
            o00O0O00 o00o0o00 = this.OooO0oo.get(size);
            o00o0o00.OooO0O0(arrayList, this.OooO0oo.subList(0, size));
            arrayList.add(o00o0o00);
        }
    }

    @Override // com.google.android.exoplayer2.util.o0oO0Ooo
    public void OooO0OO(o0O00OOO o0o00ooo, int i, List<o0O00OOO> list, o0O00OOO o0o00ooo2) {
        if (o0o00ooo.OooO0oO(getName(), i) || "__container".equals(getName())) {
            if (!"__container".equals(getName())) {
                o0o00ooo2 = o0o00ooo2.OooO00o(getName());
                if (o0o00ooo.OooO0OO(getName(), i)) {
                    list.add(o0o00ooo2.OooO(this));
                }
            }
            if (o0o00ooo.OooO0oo(getName(), i)) {
                int OooO0o0 = i + o0o00ooo.OooO0o0(getName(), i);
                for (int i2 = 0; i2 < this.OooO0oo.size(); i2++) {
                    o00O0O00 o00o0o00 = this.OooO0oo.get(i2);
                    if (o00o0o00 instanceof o0oO0Ooo) {
                        ((o0oO0Ooo) o00o0o00).OooO0OO(o0o00ooo, OooO0o0, list, o0o00ooo2);
                    }
                }
            }
        }
    }

    @Override // com.google.android.exoplayer2.util.o00O0O0O
    public void OooO0Oo(RectF rectF, Matrix matrix, boolean z) {
        this.OooO0OO.set(matrix);
        o0OoOoOo o0oooooo = this.OooOO0O;
        if (o0oooooo != null) {
            this.OooO0OO.preConcat(o0oooooo.OooO0o());
        }
        this.OooO0o0.set(0.0f, 0.0f, 0.0f, 0.0f);
        for (int size = this.OooO0oo.size() - 1; size >= 0; size--) {
            o00O0O00 o00o0o00 = this.OooO0oo.get(size);
            if (o00o0o00 instanceof o00O0O0O) {
                ((o00O0O0O) o00o0o00).OooO0Oo(this.OooO0o0, this.OooO0OO, z);
                rectF.union(this.OooO0o0);
            }
        }
    }

    @Override // com.google.android.exoplayer2.util.o00O0O0O
    public void OooO0o(Canvas canvas, Matrix matrix, int i) {
        if (!this.OooO0oO) {
            this.OooO0OO.set(matrix);
            o0OoOoOo o0oooooo = this.OooOO0O;
            if (o0oooooo != null) {
                this.OooO0OO.preConcat(o0oooooo.OooO0o());
                i = (int) (((((this.OooOO0O.OooO0oo() == null ? 100 : this.OooOO0O.OooO0oo().OooO0oo().intValue()) / 100.0f) * i) / 255.0f) * 255.0f);
            }
            boolean z = this.OooO.Oooo0() && OooOO0O() && i != 255;
            if (z) {
                this.OooO0O0.set(0.0f, 0.0f, 0.0f, 0.0f);
                OooO0Oo(this.OooO0O0, this.OooO0OO, true);
                this.OooO00o.setAlpha(i);
                oOo00o00.OooOOO0(canvas, this.OooO0O0, this.OooO00o);
            }
            if (z) {
                i = 255;
            }
            for (int size = this.OooO0oo.size() - 1; size >= 0; size--) {
                o00O0O00 o00o0o00 = this.OooO0oo.get(size);
                if (o00o0o00 instanceof o00O0O0O) {
                    ((o00O0O0O) o00o0o00).OooO0o(canvas, this.OooO0OO, i);
                }
            }
            if (z) {
                canvas.restore();
            }
        }
    }

    @Override // com.google.android.exoplayer2.util.o0oO0Ooo
    public <T> void OooO0oO(T t, @Nullable oOO0000<T> ooo0000) {
        o0OoOoOo o0oooooo = this.OooOO0O;
        if (o0oooooo != null) {
            o0oooooo.OooO0OO(t, ooo0000);
        }
    }

    public Matrix OooOO0() {
        o0OoOoOo o0oooooo = this.OooOO0O;
        if (o0oooooo != null) {
            return o0oooooo.OooO0o();
        }
        this.OooO0OO.reset();
        return this.OooO0OO;
    }

    public final boolean OooOO0O() {
        int i = 0;
        for (int i2 = 0; i2 < this.OooO0oo.size(); i2++) {
            if ((this.OooO0oo.get(i2) instanceof o00O0O0O) && (i = i + 1) >= 2) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.exoplayer2.util.o00O0O00
    public String getName() {
        return this.OooO0o;
    }

    @Override // com.google.android.exoplayer2.util.o00OO00O
    public Path getPath() {
        this.OooO0OO.reset();
        o0OoOoOo o0oooooo = this.OooOO0O;
        if (o0oooooo != null) {
            this.OooO0OO.set(o0oooooo.OooO0o());
        }
        this.OooO0Oo.reset();
        if (this.OooO0oO) {
            return this.OooO0Oo;
        }
        for (int size = this.OooO0oo.size() - 1; size >= 0; size--) {
            o00O0O00 o00o0o00 = this.OooO0oo.get(size);
            if (o00o0o00 instanceof o00OO00O) {
                this.OooO0Oo.addPath(((o00OO00O) o00o0o00).getPath(), this.OooO0OO);
            }
        }
        return this.OooO0Oo;
    }

    public o00O0O0(o000OO00 o000oo00, o0o0000 o0o0000Var, String str, boolean z, List<o00O0O00> list, @Nullable o0oOo0O0 o0ooo0o0) {
        this.OooO00o = new o00O00o0();
        this.OooO0O0 = new RectF();
        this.OooO0OO = new Matrix();
        this.OooO0Oo = new Path();
        this.OooO0o0 = new RectF();
        this.OooO0o = str;
        this.OooO = o000oo00;
        this.OooO0oO = z;
        this.OooO0oo = list;
        if (o0ooo0o0 != null) {
            o0OoOoOo OooO0O0 = o0ooo0o0.OooO0O0();
            this.OooOO0O = OooO0O0;
            OooO0O0.OooO00o(o0o0000Var);
            this.OooOO0O.OooO0O0(this);
        }
        ArrayList arrayList = new ArrayList();
        for (int size = list.size() - 1; size >= 0; size--) {
            o00O0O00 o00o0o00 = list.get(size);
            if (o00o0o00 instanceof oo0oOO0) {
                arrayList.add((oo0oOO0) o00o0o00);
            }
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            ((oo0oOO0) arrayList.get(size2)).OooO0o0(list.listIterator(list.size()));
        }
    }
}
