package com.google.android.exoplayer2.util;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* loaded from: classes3.dex */
public class o0oo0000 extends o0o0000 {
    @Nullable
    public o00OOO0O<ColorFilter, ColorFilter> OooOooo;
    @Nullable
    public o00OOO0O<Bitmap, Bitmap> Oooo000;
    public final Paint OooOoo0 = new o00O00o0(3);
    public final Rect OooOoo = new Rect();
    public final Rect OooOooO = new Rect();

    public o0oo0000(o000OO00 o000oo00, ooo0Oo0 ooo0oo0) {
        super(o000oo00, ooo0oo0);
    }

    @Override // com.google.android.exoplayer2.util.o0o0000, com.google.android.exoplayer2.util.o00O0O0O
    public void OooO0Oo(RectF rectF, Matrix matrix, boolean z) {
        super.OooO0Oo(rectF, matrix, z);
        Bitmap Oooo0o = Oooo0o();
        if (Oooo0o != null) {
            rectF.set(0.0f, 0.0f, Oooo0o.getWidth() * oOo00o00.OooO0o0(), Oooo0o.getHeight() * oOo00o00.OooO0o0());
            this.OooOOO0.mapRect(rectF);
        }
    }

    @Override // com.google.android.exoplayer2.util.o0o0000, com.google.android.exoplayer2.util.o0oO0Ooo
    public <T> void OooO0oO(T t, @Nullable oOO0000<T> ooo0000) {
        super.OooO0oO(t, ooo0000);
        if (t == o00oOoo.Oooo0OO) {
            if (ooo0000 == null) {
                this.OooOooo = null;
            } else {
                this.OooOooo = new o0O000Oo(ooo0000);
            }
        } else if (t != o00oOoo.Oooo0oO) {
        } else {
            if (ooo0000 == null) {
                this.Oooo000 = null;
            } else {
                this.Oooo000 = new o0O000Oo(ooo0000);
            }
        }
    }

    @Override // com.google.android.exoplayer2.util.o0o0000
    public void OooOOo(@NonNull Canvas canvas, Matrix matrix, int i) {
        Bitmap Oooo0o = Oooo0o();
        if (Oooo0o != null && !Oooo0o.isRecycled()) {
            float OooO0o0 = oOo00o00.OooO0o0();
            this.OooOoo0.setAlpha(i);
            o00OOO0O<ColorFilter, ColorFilter> o00ooo0o = this.OooOooo;
            if (o00ooo0o != null) {
                this.OooOoo0.setColorFilter(o00ooo0o.OooO0oo());
            }
            canvas.save();
            canvas.concat(matrix);
            this.OooOoo.set(0, 0, Oooo0o.getWidth(), Oooo0o.getHeight());
            this.OooOooO.set(0, 0, (int) (Oooo0o.getWidth() * OooO0o0), (int) (Oooo0o.getHeight() * OooO0o0));
            canvas.drawBitmap(Oooo0o, this.OooOoo, this.OooOooO, this.OooOoo0);
            canvas.restore();
        }
    }

    @Nullable
    public final Bitmap Oooo0o() {
        Bitmap OooO0oo;
        o00OOO0O<Bitmap, Bitmap> o00ooo0o = this.Oooo000;
        return (o00ooo0o == null || (OooO0oo = o00ooo0o.OooO0oo()) == null) ? this.OooOOO.OooOo00(this.OooOOOO.OooOOO0()) : OooO0oo;
    }
}
