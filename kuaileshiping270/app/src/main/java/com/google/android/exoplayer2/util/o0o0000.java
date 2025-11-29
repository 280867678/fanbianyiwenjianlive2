package com.google.android.exoplayer2.util;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.os.Build;
import androidx.annotation.CallSuper;
import androidx.annotation.FloatRange;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.o00OOO0O;
import com.google.android.exoplayer2.util.o0OO0O0;
import com.google.android.exoplayer2.util.ooo0Oo0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes3.dex */
public abstract class o0o0000 implements o00O0O0O, o00OOO0O.OooO0O0, o0oO0Ooo {
    public final String OooOO0o;
    public final o000OO00 OooOOO;
    public final ooo0Oo0 OooOOOO;
    @Nullable
    public oo00oO OooOOOo;
    @Nullable
    public o0o0000 OooOOo;
    @Nullable
    public o00OOOOo OooOOo0;
    @Nullable
    public o0o0000 OooOOoo;
    public boolean OooOo;
    public List<o0o0000> OooOo00;
    public final o0OoOoOo OooOo0O;
    @Nullable
    public Paint OooOoO0;
    @Nullable
    public BlurMaskFilter OooOoOO;
    public final Path OooO00o = new Path();
    public final Matrix OooO0O0 = new Matrix();
    public final Paint OooO0OO = new o00O00o0(1);
    public final Paint OooO0Oo = new o00O00o0(1, PorterDuff.Mode.DST_IN);
    public final Paint OooO0o0 = new o00O00o0(1, PorterDuff.Mode.DST_OUT);
    public final Paint OooO0o = new o00O00o0(1);
    public final Paint OooO0oO = new o00O00o0(PorterDuff.Mode.CLEAR);
    public final RectF OooO0oo = new RectF();
    public final RectF OooO = new RectF();
    public final RectF OooOO0 = new RectF();
    public final RectF OooOO0O = new RectF();
    public final Matrix OooOOO0 = new Matrix();
    public final List<o00OOO0O<?, ?>> OooOo0 = new ArrayList();
    public boolean OooOo0o = true;
    public float OooOoO = 0.0f;

    /* loaded from: classes3.dex */
    public static /* synthetic */ class OooO00o {
        public static final /* synthetic */ int[] OooO00o;
        public static final /* synthetic */ int[] OooO0O0;

        static {
            int[] iArr = new int[o0OO0O0.OooO00o.values().length];
            OooO0O0 = iArr;
            try {
                iArr[o0OO0O0.OooO00o.MASK_MODE_NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                OooO0O0[o0OO0O0.OooO00o.MASK_MODE_SUBTRACT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                OooO0O0[o0OO0O0.OooO00o.MASK_MODE_INTERSECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                OooO0O0[o0OO0O0.OooO00o.MASK_MODE_ADD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[ooo0Oo0.OooO00o.values().length];
            OooO00o = iArr2;
            try {
                iArr2[ooo0Oo0.OooO00o.SHAPE.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                OooO00o[ooo0Oo0.OooO00o.PRE_COMP.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                OooO00o[ooo0Oo0.OooO00o.SOLID.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                OooO00o[ooo0Oo0.OooO00o.IMAGE.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                OooO00o[ooo0Oo0.OooO00o.NULL.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                OooO00o[ooo0Oo0.OooO00o.TEXT.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                OooO00o[ooo0Oo0.OooO00o.UNKNOWN.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    public o0o0000(o000OO00 o000oo00, ooo0Oo0 ooo0oo0) {
        this.OooOOO = o000oo00;
        this.OooOOOO = ooo0oo0;
        this.OooOO0o = ooo0oo0.OooO() + "#draw";
        if (ooo0oo0.OooO0oo() == ooo0Oo0.OooO0O0.INVERT) {
            this.OooO0o.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        } else {
            this.OooO0o.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        }
        o0OoOoOo OooO0O0 = ooo0oo0.OooOo0o().OooO0O0();
        this.OooOo0O = OooO0O0;
        OooO0O0.OooO0O0(this);
        if (ooo0oo0.OooO0oO() != null && !ooo0oo0.OooO0oO().isEmpty()) {
            oo00oO oo00oo = new oo00oO(ooo0oo0.OooO0oO());
            this.OooOOOo = oo00oo;
            for (o00OOO0O<o0OO, Path> o00ooo0o : oo00oo.OooO00o()) {
                o00ooo0o.OooO00o(this);
            }
            for (o00OOO0O<Integer, Integer> o00ooo0o2 : this.OooOOOo.OooO0OO()) {
                OooO0o0(o00ooo0o2);
                o00ooo0o2.OooO00o(this);
            }
        }
        Oooo0o0();
    }

    @Nullable
    public static o0o0000 OooOOoo(oO0Oo oo0oo, ooo0Oo0 ooo0oo0, o000OO00 o000oo00, o000O0O0 o000o0o0) {
        switch (OooO00o.OooO00o[ooo0oo0.OooO0o().ordinal()]) {
            case 1:
                return new oO00000(o000oo00, ooo0oo0, oo0oo);
            case 2:
                return new oO0Oo(o000oo00, ooo0oo0, o000o0o0.OooOOOO(ooo0oo0.OooOOO0()), o000o0o0);
            case 3:
                return new oO00000o(o000oo00, ooo0oo0);
            case 4:
                return new o0oo0000(o000oo00, ooo0oo0);
            case 5:
                return new C1695o(o000oo00, ooo0oo0);
            case 6:
                return new oO0000O(o000oo00, ooo0oo0);
            default:
                oO0OO0O.OooO0OO("Unknown layer type " + ooo0oo0.OooO0o());
                return null;
        }
    }

    public final void OooO(Canvas canvas, Matrix matrix, o00OOO0O<o0OO, Path> o00ooo0o, o00OOO0O<Integer, Integer> o00ooo0o2) {
        oOo00o00.OooOOO0(canvas, this.OooO0oo, this.OooO0Oo);
        this.OooO00o.set(o00ooo0o.OooO0oo());
        this.OooO00o.transform(matrix);
        this.OooO0OO.setAlpha((int) (o00ooo0o2.OooO0oo().intValue() * 2.55f));
        canvas.drawPath(this.OooO00o, this.OooO0OO);
        canvas.restore();
    }

    @Override // com.google.android.exoplayer2.util.o00OOO0O.OooO0O0
    public void OooO00o() {
        OooOoo0();
    }

    @Override // com.google.android.exoplayer2.util.o00O0O00
    public void OooO0O0(List<o00O0O00> list, List<o00O0O00> list2) {
    }

    @Override // com.google.android.exoplayer2.util.o0oO0Ooo
    public void OooO0OO(o0O00OOO o0o00ooo, int i, List<o0O00OOO> list, o0O00OOO o0o00ooo2) {
        o0o0000 o0o0000Var = this.OooOOo;
        if (o0o0000Var != null) {
            o0O00OOO OooO00o2 = o0o00ooo2.OooO00o(o0o0000Var.getName());
            if (o0o00ooo.OooO0OO(this.OooOOo.getName(), i)) {
                list.add(OooO00o2.OooO(this.OooOOo));
            }
            if (o0o00ooo.OooO0oo(getName(), i)) {
                this.OooOOo.Oooo000(o0o00ooo, o0o00ooo.OooO0o0(this.OooOOo.getName(), i) + i, list, OooO00o2);
            }
        }
        if (o0o00ooo.OooO0oO(getName(), i)) {
            if (!"__container".equals(getName())) {
                o0o00ooo2 = o0o00ooo2.OooO00o(getName());
                if (o0o00ooo.OooO0OO(getName(), i)) {
                    list.add(o0o00ooo2.OooO(this));
                }
            }
            if (o0o00ooo.OooO0oo(getName(), i)) {
                Oooo000(o0o00ooo, i + o0o00ooo.OooO0o0(getName(), i), list, o0o00ooo2);
            }
        }
    }

    @Override // com.google.android.exoplayer2.util.o00O0O0O
    @CallSuper
    public void OooO0Oo(RectF rectF, Matrix matrix, boolean z) {
        this.OooO0oo.set(0.0f, 0.0f, 0.0f, 0.0f);
        OooOOOo();
        this.OooOOO0.set(matrix);
        if (z) {
            List<o0o0000> list = this.OooOo00;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.OooOOO0.preConcat(this.OooOo00.get(size).OooOo0O.OooO0o());
                }
            } else {
                o0o0000 o0o0000Var = this.OooOOoo;
                if (o0o0000Var != null) {
                    this.OooOOO0.preConcat(o0o0000Var.OooOo0O.OooO0o());
                }
            }
        }
        this.OooOOO0.preConcat(this.OooOo0O.OooO0o());
    }

    @Override // com.google.android.exoplayer2.util.o00O0O0O
    public void OooO0o(Canvas canvas, Matrix matrix, int i) {
        Paint paint;
        o000OO0O.OooO00o(this.OooOO0o);
        if (!this.OooOo0o || this.OooOOOO.OooOo()) {
            o000OO0O.OooO0O0(this.OooOO0o);
            return;
        }
        OooOOOo();
        o000OO0O.OooO00o("Layer#parentMatrix");
        this.OooO0O0.reset();
        this.OooO0O0.set(matrix);
        for (int size = this.OooOo00.size() - 1; size >= 0; size--) {
            this.OooO0O0.preConcat(this.OooOo00.get(size).OooOo0O.OooO0o());
        }
        o000OO0O.OooO0O0("Layer#parentMatrix");
        int intValue = (int) ((((i / 255.0f) * (this.OooOo0O.OooO0oo() == null ? 100 : this.OooOo0O.OooO0oo().OooO0oo().intValue())) / 100.0f) * 255.0f);
        if (OooOoO0() || OooOo()) {
            o000OO0O.OooO00o("Layer#computeBounds");
            OooO0Oo(this.OooO0oo, this.OooO0O0, false);
            OooOoOO(this.OooO0oo, matrix);
            this.OooO0O0.preConcat(this.OooOo0O.OooO0o());
            OooOoO(this.OooO0oo, this.OooO0O0);
            if (!this.OooO0oo.intersect(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight())) {
                this.OooO0oo.set(0.0f, 0.0f, 0.0f, 0.0f);
            }
            o000OO0O.OooO0O0("Layer#computeBounds");
            if (this.OooO0oo.width() >= 1.0f && this.OooO0oo.height() >= 1.0f) {
                o000OO0O.OooO00o("Layer#saveLayer");
                this.OooO0OO.setAlpha(255);
                oOo00o00.OooOOO0(canvas, this.OooO0oo, this.OooO0OO);
                o000OO0O.OooO0O0("Layer#saveLayer");
                OooOOo0(canvas);
                o000OO0O.OooO00o("Layer#drawLayer");
                OooOOo(canvas, this.OooO0O0, intValue);
                o000OO0O.OooO0O0("Layer#drawLayer");
                if (OooOo()) {
                    OooOOO0(canvas, this.OooO0O0);
                }
                if (OooOoO0()) {
                    o000OO0O.OooO00o("Layer#drawMatte");
                    o000OO0O.OooO00o("Layer#saveLayer");
                    oOo00o00.OooOOO(canvas, this.OooO0oo, this.OooO0o, 19);
                    o000OO0O.OooO0O0("Layer#saveLayer");
                    OooOOo0(canvas);
                    this.OooOOo.OooO0o(canvas, matrix, intValue);
                    o000OO0O.OooO00o("Layer#restoreLayer");
                    canvas.restore();
                    o000OO0O.OooO0O0("Layer#restoreLayer");
                    o000OO0O.OooO0O0("Layer#drawMatte");
                }
                o000OO0O.OooO00o("Layer#restoreLayer");
                canvas.restore();
                o000OO0O.OooO0O0("Layer#restoreLayer");
            }
            if (this.OooOo && (paint = this.OooOoO0) != null) {
                paint.setStyle(Paint.Style.STROKE);
                this.OooOoO0.setColor(-251901);
                this.OooOoO0.setStrokeWidth(4.0f);
                canvas.drawRect(this.OooO0oo, this.OooOoO0);
                this.OooOoO0.setStyle(Paint.Style.FILL);
                this.OooOoO0.setColor(1357638635);
                canvas.drawRect(this.OooO0oo, this.OooOoO0);
            }
            OooOooO(o000OO0O.OooO0O0(this.OooOO0o));
            return;
        }
        this.OooO0O0.preConcat(this.OooOo0O.OooO0o());
        o000OO0O.OooO00o("Layer#drawLayer");
        OooOOo(canvas, this.OooO0O0, intValue);
        o000OO0O.OooO0O0("Layer#drawLayer");
        OooOooO(o000OO0O.OooO0O0(this.OooOO0o));
    }

    public void OooO0o0(@Nullable o00OOO0O<?, ?> o00ooo0o) {
        if (o00ooo0o != null) {
            this.OooOo0.add(o00ooo0o);
        }
    }

    @Override // com.google.android.exoplayer2.util.o0oO0Ooo
    @CallSuper
    public <T> void OooO0oO(T t, @Nullable oOO0000<T> ooo0000) {
        this.OooOo0O.OooO0OO(t, ooo0000);
    }

    public final void OooO0oo(Canvas canvas, Matrix matrix, o00OOO0O<o0OO, Path> o00ooo0o, o00OOO0O<Integer, Integer> o00ooo0o2) {
        this.OooO00o.set(o00ooo0o.OooO0oo());
        this.OooO00o.transform(matrix);
        this.OooO0OO.setAlpha((int) (o00ooo0o2.OooO0oo().intValue() * 2.55f));
        canvas.drawPath(this.OooO00o, this.OooO0OO);
    }

    public final void OooOO0(Canvas canvas, Matrix matrix, o00OOO0O<o0OO, Path> o00ooo0o, o00OOO0O<Integer, Integer> o00ooo0o2) {
        oOo00o00.OooOOO0(canvas, this.OooO0oo, this.OooO0OO);
        canvas.drawRect(this.OooO0oo, this.OooO0OO);
        this.OooO00o.set(o00ooo0o.OooO0oo());
        this.OooO00o.transform(matrix);
        this.OooO0OO.setAlpha((int) (o00ooo0o2.OooO0oo().intValue() * 2.55f));
        canvas.drawPath(this.OooO00o, this.OooO0o0);
        canvas.restore();
    }

    public final void OooOO0O(Canvas canvas, Matrix matrix, o00OOO0O<o0OO, Path> o00ooo0o, o00OOO0O<Integer, Integer> o00ooo0o2) {
        oOo00o00.OooOOO0(canvas, this.OooO0oo, this.OooO0Oo);
        canvas.drawRect(this.OooO0oo, this.OooO0OO);
        this.OooO0o0.setAlpha((int) (o00ooo0o2.OooO0oo().intValue() * 2.55f));
        this.OooO00o.set(o00ooo0o.OooO0oo());
        this.OooO00o.transform(matrix);
        canvas.drawPath(this.OooO00o, this.OooO0o0);
        canvas.restore();
    }

    public final void OooOO0o(Canvas canvas, Matrix matrix, o00OOO0O<o0OO, Path> o00ooo0o, o00OOO0O<Integer, Integer> o00ooo0o2) {
        oOo00o00.OooOOO0(canvas, this.OooO0oo, this.OooO0o0);
        canvas.drawRect(this.OooO0oo, this.OooO0OO);
        this.OooO0o0.setAlpha((int) (o00ooo0o2.OooO0oo().intValue() * 2.55f));
        this.OooO00o.set(o00ooo0o.OooO0oo());
        this.OooO00o.transform(matrix);
        canvas.drawPath(this.OooO00o, this.OooO0o0);
        canvas.restore();
    }

    public final void OooOOO(Canvas canvas, Matrix matrix, o00OOO0O<o0OO, Path> o00ooo0o) {
        this.OooO00o.set(o00ooo0o.OooO0oo());
        this.OooO00o.transform(matrix);
        canvas.drawPath(this.OooO00o, this.OooO0o0);
    }

    public final void OooOOO0(Canvas canvas, Matrix matrix) {
        o000OO0O.OooO00o("Layer#saveLayer");
        oOo00o00.OooOOO(canvas, this.OooO0oo, this.OooO0Oo, 19);
        if (Build.VERSION.SDK_INT < 28) {
            OooOOo0(canvas);
        }
        o000OO0O.OooO0O0("Layer#saveLayer");
        for (int i = 0; i < this.OooOOOo.OooO0O0().size(); i++) {
            o0OO0O0 o0oo0o0 = this.OooOOOo.OooO0O0().get(i);
            o00OOO0O<o0OO, Path> o00ooo0o = this.OooOOOo.OooO00o().get(i);
            o00OOO0O<Integer, Integer> o00ooo0o2 = this.OooOOOo.OooO0OO().get(i);
            int i2 = OooO00o.OooO0O0[o0oo0o0.OooO00o().ordinal()];
            if (i2 != 1) {
                if (i2 == 2) {
                    if (i == 0) {
                        this.OooO0OO.setColor(-16777216);
                        this.OooO0OO.setAlpha(255);
                        canvas.drawRect(this.OooO0oo, this.OooO0OO);
                    }
                    if (o0oo0o0.OooO0Oo()) {
                        OooOO0o(canvas, matrix, o00ooo0o, o00ooo0o2);
                    } else {
                        OooOOO(canvas, matrix, o00ooo0o);
                    }
                } else if (i2 != 3) {
                    if (i2 == 4) {
                        if (o0oo0o0.OooO0Oo()) {
                            OooOO0(canvas, matrix, o00ooo0o, o00ooo0o2);
                        } else {
                            OooO0oo(canvas, matrix, o00ooo0o, o00ooo0o2);
                        }
                    }
                } else if (o0oo0o0.OooO0Oo()) {
                    OooOO0O(canvas, matrix, o00ooo0o, o00ooo0o2);
                } else {
                    OooO(canvas, matrix, o00ooo0o, o00ooo0o2);
                }
            } else if (OooOOOO()) {
                this.OooO0OO.setAlpha(255);
                canvas.drawRect(this.OooO0oo, this.OooO0OO);
            }
        }
        o000OO0O.OooO00o("Layer#restoreLayer");
        canvas.restore();
        o000OO0O.OooO0O0("Layer#restoreLayer");
    }

    public final boolean OooOOOO() {
        if (this.OooOOOo.OooO00o().isEmpty()) {
            return false;
        }
        for (int i = 0; i < this.OooOOOo.OooO0O0().size(); i++) {
            if (this.OooOOOo.OooO0O0().get(i).OooO00o() != o0OO0O0.OooO00o.MASK_MODE_NONE) {
                return false;
            }
        }
        return true;
    }

    public final void OooOOOo() {
        if (this.OooOo00 == null) {
            if (this.OooOOoo == null) {
                this.OooOo00 = Collections.emptyList();
                return;
            }
            this.OooOo00 = new ArrayList();
            for (o0o0000 o0o0000Var = this.OooOOoo; o0o0000Var != null; o0o0000Var = o0o0000Var.OooOOoo) {
                this.OooOo00.add(o0o0000Var);
            }
        }
    }

    public abstract void OooOOo(Canvas canvas, Matrix matrix, int i);

    public final void OooOOo0(Canvas canvas) {
        o000OO0O.OooO00o("Layer#clearLayer");
        RectF rectF = this.OooO0oo;
        canvas.drawRect(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f, this.OooO0oO);
        o000OO0O.OooO0O0("Layer#clearLayer");
    }

    public boolean OooOo() {
        oo00oO oo00oo = this.OooOOOo;
        return oo00oo != null && !oo00oo.OooO00o().isEmpty();
    }

    public BlurMaskFilter OooOo0(float f) {
        if (this.OooOoO == f) {
            return this.OooOoOO;
        }
        BlurMaskFilter blurMaskFilter = new BlurMaskFilter(f / 2.0f, BlurMaskFilter.Blur.NORMAL);
        this.OooOoOO = blurMaskFilter;
        this.OooOoO = f;
        return blurMaskFilter;
    }

    @Nullable
    public o0OO000 OooOo00() {
        return this.OooOOOO.OooO00o();
    }

    @Nullable
    public oO00O0o OooOo0O() {
        return this.OooOOOO.OooO0OO();
    }

    public ooo0Oo0 OooOo0o() {
        return this.OooOOOO;
    }

    public final void OooOoO(RectF rectF, Matrix matrix) {
        this.OooO.set(0.0f, 0.0f, 0.0f, 0.0f);
        if (OooOo()) {
            int size = this.OooOOOo.OooO0O0().size();
            for (int i = 0; i < size; i++) {
                o0OO0O0 o0oo0o0 = this.OooOOOo.OooO0O0().get(i);
                Path OooO0oo = this.OooOOOo.OooO00o().get(i).OooO0oo();
                if (OooO0oo != null) {
                    this.OooO00o.set(OooO0oo);
                    this.OooO00o.transform(matrix);
                    int i2 = OooO00o.OooO0O0[o0oo0o0.OooO00o().ordinal()];
                    if (i2 != 1 && i2 != 2) {
                        if ((i2 != 3 && i2 != 4) || !o0oo0o0.OooO0Oo()) {
                            this.OooO00o.computeBounds(this.OooOO0O, false);
                            if (i == 0) {
                                this.OooO.set(this.OooOO0O);
                            } else {
                                RectF rectF2 = this.OooO;
                                rectF2.set(Math.min(rectF2.left, this.OooOO0O.left), Math.min(this.OooO.top, this.OooOO0O.top), Math.max(this.OooO.right, this.OooOO0O.right), Math.max(this.OooO.bottom, this.OooOO0O.bottom));
                            }
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                }
            }
            if (!rectF.intersect(this.OooO)) {
                rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
            }
        }
    }

    public boolean OooOoO0() {
        return this.OooOOo != null;
    }

    public final void OooOoOO(RectF rectF, Matrix matrix) {
        if (OooOoO0() && this.OooOOOO.OooO0oo() != ooo0Oo0.OooO0O0.INVERT) {
            this.OooOO0.set(0.0f, 0.0f, 0.0f, 0.0f);
            this.OooOOo.OooO0Oo(this.OooOO0, matrix, true);
            if (!rectF.intersect(this.OooOO0)) {
                rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
            }
        }
    }

    public /* synthetic */ void OooOoo() {
        Oooo0OO(this.OooOOo0.OooOOOo() == 1.0f);
    }

    public final void OooOoo0() {
        this.OooOOO.invalidateSelf();
    }

    public final void OooOooO(float f) {
        this.OooOOO.OooOOOo().OooOOO().OooO00o(this.OooOOOO.OooO(), f);
    }

    public void OooOooo(o00OOO0O<?, ?> o00ooo0o) {
        this.OooOo0.remove(o00ooo0o);
    }

    public void Oooo0(@Nullable o0o0000 o0o0000Var) {
        this.OooOOoo = o0o0000Var;
    }

    public void Oooo000(o0O00OOO o0o00ooo, int i, List<o0O00OOO> list, o0O00OOO o0o00ooo2) {
    }

    public void Oooo00O(@Nullable o0o0000 o0o0000Var) {
        this.OooOOo = o0o0000Var;
    }

    public void Oooo00o(boolean z) {
        if (z && this.OooOoO0 == null) {
            this.OooOoO0 = new o00O00o0();
        }
        this.OooOo = z;
    }

    public void Oooo0O0(@FloatRange(from = 0.0d, m1101to = 1.0d) float f) {
        this.OooOo0O.OooOO0(f);
        if (this.OooOOOo != null) {
            for (int i = 0; i < this.OooOOOo.OooO00o().size(); i++) {
                this.OooOOOo.OooO00o().get(i).OooOOO0(f);
            }
        }
        o00OOOOo o00ooooo = this.OooOOo0;
        if (o00ooooo != null) {
            o00ooooo.OooOOO0(f);
        }
        o0o0000 o0o0000Var = this.OooOOo;
        if (o0o0000Var != null) {
            o0o0000Var.Oooo0O0(f);
        }
        for (int i2 = 0; i2 < this.OooOo0.size(); i2++) {
            this.OooOo0.get(i2).OooOOO0(f);
        }
    }

    public final void Oooo0OO(boolean z) {
        if (z != this.OooOo0o) {
            this.OooOo0o = z;
            OooOoo0();
        }
    }

    public final void Oooo0o0() {
        boolean z = true;
        if (!this.OooOOOO.OooO0o0().isEmpty()) {
            o00OOOOo o00ooooo = new o00OOOOo(this.OooOOOO.OooO0o0());
            this.OooOOo0 = o00ooooo;
            o00ooooo.OooOO0o();
            this.OooOOo0.OooO00o(new o00OOO0O.OooO0O0() { // from class: com.google.android.exoplayer2.util.o0OOo000
                @Override // com.google.android.exoplayer2.util.o00OOO0O.OooO0O0
                public final void OooO00o() {
                    o0o0000.this.OooOoo();
                }
            });
            if (this.OooOOo0.OooO0oo().floatValue() != 1.0f) {
                z = false;
            }
            Oooo0OO(z);
            OooO0o0(this.OooOOo0);
            return;
        }
        Oooo0OO(true);
    }

    @Override // com.google.android.exoplayer2.util.o00O0O00
    public String getName() {
        return this.OooOOOO.OooO();
    }
}
