package com.google.android.exoplayer2.util;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import androidx.annotation.Nullable;

/* loaded from: classes3.dex */
public class oO00000o extends o0o0000 {
    public final ooo0Oo0 Oooo000;
    @Nullable
    public o00OOO0O<ColorFilter, ColorFilter> Oooo00O;
    public final RectF OooOoo0 = new RectF();
    public final Paint OooOoo = new o00O00o0();
    public final float[] OooOooO = new float[8];
    public final Path OooOooo = new Path();

    public oO00000o(o000OO00 o000oo00, ooo0Oo0 ooo0oo0) {
        super(o000oo00, ooo0oo0);
        this.Oooo000 = ooo0oo0;
        this.OooOoo.setAlpha(0);
        this.OooOoo.setStyle(Paint.Style.FILL);
        this.OooOoo.setColor(ooo0oo0.OooOOOO());
    }

    @Override // com.google.android.exoplayer2.util.o0o0000, com.google.android.exoplayer2.util.o00O0O0O
    public void OooO0Oo(RectF rectF, Matrix matrix, boolean z) {
        super.OooO0Oo(rectF, matrix, z);
        this.OooOoo0.set(0.0f, 0.0f, this.Oooo000.OooOOo0(), this.Oooo000.OooOOOo());
        this.OooOOO0.mapRect(this.OooOoo0);
        rectF.set(this.OooOoo0);
    }

    @Override // com.google.android.exoplayer2.util.o0o0000, com.google.android.exoplayer2.util.o0oO0Ooo
    public <T> void OooO0oO(T t, @Nullable oOO0000<T> ooo0000) {
        super.OooO0oO(t, ooo0000);
        if (t != o00oOoo.Oooo0OO) {
            return;
        }
        if (ooo0000 == null) {
            this.Oooo00O = null;
        } else {
            this.Oooo00O = new o0O000Oo(ooo0000);
        }
    }

    @Override // com.google.android.exoplayer2.util.o0o0000
    public void OooOOo(Canvas canvas, Matrix matrix, int i) {
        int alpha = Color.alpha(this.Oooo000.OooOOOO());
        if (alpha != 0) {
            int intValue = (int) ((i / 255.0f) * (((alpha / 255.0f) * (this.OooOo0O.OooO0oo() == null ? 100 : this.OooOo0O.OooO0oo().OooO0oo().intValue())) / 100.0f) * 255.0f);
            this.OooOoo.setAlpha(intValue);
            o00OOO0O<ColorFilter, ColorFilter> o00ooo0o = this.Oooo00O;
            if (o00ooo0o != null) {
                this.OooOoo.setColorFilter(o00ooo0o.OooO0oo());
            }
            if (intValue > 0) {
                float[] fArr = this.OooOooO;
                fArr[0] = 0.0f;
                fArr[1] = 0.0f;
                fArr[2] = this.Oooo000.OooOOo0();
                float[] fArr2 = this.OooOooO;
                fArr2[3] = 0.0f;
                fArr2[4] = this.Oooo000.OooOOo0();
                this.OooOooO[5] = this.Oooo000.OooOOOo();
                float[] fArr3 = this.OooOooO;
                fArr3[6] = 0.0f;
                fArr3[7] = this.Oooo000.OooOOOo();
                matrix.mapPoints(this.OooOooO);
                this.OooOooo.reset();
                Path path = this.OooOooo;
                float[] fArr4 = this.OooOooO;
                path.moveTo(fArr4[0], fArr4[1]);
                Path path2 = this.OooOooo;
                float[] fArr5 = this.OooOooO;
                path2.lineTo(fArr5[2], fArr5[3]);
                Path path3 = this.OooOooo;
                float[] fArr6 = this.OooOooO;
                path3.lineTo(fArr6[4], fArr6[5]);
                Path path4 = this.OooOooo;
                float[] fArr7 = this.OooOooO;
                path4.lineTo(fArr7[6], fArr7[7]);
                Path path5 = this.OooOooo;
                float[] fArr8 = this.OooOooO;
                path5.lineTo(fArr8[0], fArr8[1]);
                this.OooOooo.close();
                canvas.drawPath(this.OooOooo, this.OooOoo);
            }
        }
    }
}
