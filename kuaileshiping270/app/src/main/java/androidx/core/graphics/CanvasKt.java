package androidx.core.graphics;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1872sw;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C2122zs;

/* loaded from: classes3.dex */
public final class CanvasKt {
    public static final void withClip(Canvas canvas, Rect rect, AbstractC2015wv<? super Canvas, C2122zs> wvVar) {
        C1907tw.OooO0o0(canvas, "<this>");
        C1907tw.OooO0o0(rect, "clipRect");
        C1907tw.OooO0o0(wvVar, "block");
        int save = canvas.save();
        canvas.clipRect(rect);
        try {
            wvVar.invoke(canvas);
        } finally {
            C1872sw.OooO0O0(1);
            canvas.restoreToCount(save);
            C1872sw.OooO00o(1);
        }
    }

    public static final void withMatrix(Canvas canvas, Matrix matrix, AbstractC2015wv<? super Canvas, C2122zs> wvVar) {
        C1907tw.OooO0o0(canvas, "<this>");
        C1907tw.OooO0o0(matrix, "matrix");
        C1907tw.OooO0o0(wvVar, "block");
        int save = canvas.save();
        canvas.concat(matrix);
        try {
            wvVar.invoke(canvas);
        } finally {
            C1872sw.OooO0O0(1);
            canvas.restoreToCount(save);
            C1872sw.OooO00o(1);
        }
    }

    public static /* synthetic */ void withMatrix$default(Canvas canvas, Matrix matrix, AbstractC2015wv wvVar, int i, Object obj) {
        if ((i & 1) != 0) {
            matrix = new Matrix();
        }
        C1907tw.OooO0o0(canvas, "<this>");
        C1907tw.OooO0o0(matrix, "matrix");
        C1907tw.OooO0o0(wvVar, "block");
        int save = canvas.save();
        canvas.concat(matrix);
        try {
            wvVar.invoke(canvas);
        } finally {
            C1872sw.OooO0O0(1);
            canvas.restoreToCount(save);
            C1872sw.OooO00o(1);
        }
    }

    public static final void withRotation(Canvas canvas, float f, float f2, float f3, AbstractC2015wv<? super Canvas, C2122zs> wvVar) {
        C1907tw.OooO0o0(canvas, "<this>");
        C1907tw.OooO0o0(wvVar, "block");
        int save = canvas.save();
        canvas.rotate(f, f2, f3);
        try {
            wvVar.invoke(canvas);
        } finally {
            C1872sw.OooO0O0(1);
            canvas.restoreToCount(save);
            C1872sw.OooO00o(1);
        }
    }

    public static /* synthetic */ void withRotation$default(Canvas canvas, float f, float f2, float f3, AbstractC2015wv wvVar, int i, Object obj) {
        if ((i & 1) != 0) {
            f = 0.0f;
        }
        if ((i & 2) != 0) {
            f2 = 0.0f;
        }
        if ((i & 4) != 0) {
            f3 = 0.0f;
        }
        C1907tw.OooO0o0(canvas, "<this>");
        C1907tw.OooO0o0(wvVar, "block");
        int save = canvas.save();
        canvas.rotate(f, f2, f3);
        try {
            wvVar.invoke(canvas);
        } finally {
            C1872sw.OooO0O0(1);
            canvas.restoreToCount(save);
            C1872sw.OooO00o(1);
        }
    }

    public static final void withSave(Canvas canvas, AbstractC2015wv<? super Canvas, C2122zs> wvVar) {
        C1907tw.OooO0o0(canvas, "<this>");
        C1907tw.OooO0o0(wvVar, "block");
        int save = canvas.save();
        try {
            wvVar.invoke(canvas);
        } finally {
            C1872sw.OooO0O0(1);
            canvas.restoreToCount(save);
            C1872sw.OooO00o(1);
        }
    }

    public static final void withScale(Canvas canvas, float f, float f2, float f3, float f4, AbstractC2015wv<? super Canvas, C2122zs> wvVar) {
        C1907tw.OooO0o0(canvas, "<this>");
        C1907tw.OooO0o0(wvVar, "block");
        int save = canvas.save();
        canvas.scale(f, f2, f3, f4);
        try {
            wvVar.invoke(canvas);
        } finally {
            C1872sw.OooO0O0(1);
            canvas.restoreToCount(save);
            C1872sw.OooO00o(1);
        }
    }

    public static /* synthetic */ void withScale$default(Canvas canvas, float f, float f2, float f3, float f4, AbstractC2015wv wvVar, int i, Object obj) {
        if ((i & 1) != 0) {
            f = 1.0f;
        }
        if ((i & 2) != 0) {
            f2 = 1.0f;
        }
        if ((i & 4) != 0) {
            f3 = 0.0f;
        }
        if ((i & 8) != 0) {
            f4 = 0.0f;
        }
        C1907tw.OooO0o0(canvas, "<this>");
        C1907tw.OooO0o0(wvVar, "block");
        int save = canvas.save();
        canvas.scale(f, f2, f3, f4);
        try {
            wvVar.invoke(canvas);
        } finally {
            C1872sw.OooO0O0(1);
            canvas.restoreToCount(save);
            C1872sw.OooO00o(1);
        }
    }

    public static final void withSkew(Canvas canvas, float f, float f2, AbstractC2015wv<? super Canvas, C2122zs> wvVar) {
        C1907tw.OooO0o0(canvas, "<this>");
        C1907tw.OooO0o0(wvVar, "block");
        int save = canvas.save();
        canvas.skew(f, f2);
        try {
            wvVar.invoke(canvas);
        } finally {
            C1872sw.OooO0O0(1);
            canvas.restoreToCount(save);
            C1872sw.OooO00o(1);
        }
    }

    public static /* synthetic */ void withSkew$default(Canvas canvas, float f, float f2, AbstractC2015wv wvVar, int i, Object obj) {
        if ((i & 1) != 0) {
            f = 0.0f;
        }
        if ((i & 2) != 0) {
            f2 = 0.0f;
        }
        C1907tw.OooO0o0(canvas, "<this>");
        C1907tw.OooO0o0(wvVar, "block");
        int save = canvas.save();
        canvas.skew(f, f2);
        try {
            wvVar.invoke(canvas);
        } finally {
            C1872sw.OooO0O0(1);
            canvas.restoreToCount(save);
            C1872sw.OooO00o(1);
        }
    }

    public static final void withTranslation(Canvas canvas, float f, float f2, AbstractC2015wv<? super Canvas, C2122zs> wvVar) {
        C1907tw.OooO0o0(canvas, "<this>");
        C1907tw.OooO0o0(wvVar, "block");
        int save = canvas.save();
        canvas.translate(f, f2);
        try {
            wvVar.invoke(canvas);
        } finally {
            C1872sw.OooO0O0(1);
            canvas.restoreToCount(save);
            C1872sw.OooO00o(1);
        }
    }

    public static /* synthetic */ void withTranslation$default(Canvas canvas, float f, float f2, AbstractC2015wv wvVar, int i, Object obj) {
        if ((i & 1) != 0) {
            f = 0.0f;
        }
        if ((i & 2) != 0) {
            f2 = 0.0f;
        }
        C1907tw.OooO0o0(canvas, "<this>");
        C1907tw.OooO0o0(wvVar, "block");
        int save = canvas.save();
        canvas.translate(f, f2);
        try {
            wvVar.invoke(canvas);
        } finally {
            C1872sw.OooO0O0(1);
            canvas.restoreToCount(save);
            C1872sw.OooO00o(1);
        }
    }

    public static final void withClip(Canvas canvas, RectF rectF, AbstractC2015wv<? super Canvas, C2122zs> wvVar) {
        C1907tw.OooO0o0(canvas, "<this>");
        C1907tw.OooO0o0(rectF, "clipRect");
        C1907tw.OooO0o0(wvVar, "block");
        int save = canvas.save();
        canvas.clipRect(rectF);
        try {
            wvVar.invoke(canvas);
        } finally {
            C1872sw.OooO0O0(1);
            canvas.restoreToCount(save);
            C1872sw.OooO00o(1);
        }
    }

    public static final void withClip(Canvas canvas, int i, int i2, int i3, int i4, AbstractC2015wv<? super Canvas, C2122zs> wvVar) {
        C1907tw.OooO0o0(canvas, "<this>");
        C1907tw.OooO0o0(wvVar, "block");
        int save = canvas.save();
        canvas.clipRect(i, i2, i3, i4);
        try {
            wvVar.invoke(canvas);
        } finally {
            C1872sw.OooO0O0(1);
            canvas.restoreToCount(save);
            C1872sw.OooO00o(1);
        }
    }

    public static final void withClip(Canvas canvas, float f, float f2, float f3, float f4, AbstractC2015wv<? super Canvas, C2122zs> wvVar) {
        C1907tw.OooO0o0(canvas, "<this>");
        C1907tw.OooO0o0(wvVar, "block");
        int save = canvas.save();
        canvas.clipRect(f, f2, f3, f4);
        try {
            wvVar.invoke(canvas);
        } finally {
            C1872sw.OooO0O0(1);
            canvas.restoreToCount(save);
            C1872sw.OooO00o(1);
        }
    }

    public static final void withClip(Canvas canvas, Path path, AbstractC2015wv<? super Canvas, C2122zs> wvVar) {
        C1907tw.OooO0o0(canvas, "<this>");
        C1907tw.OooO0o0(path, "clipPath");
        C1907tw.OooO0o0(wvVar, "block");
        int save = canvas.save();
        canvas.clipPath(path);
        try {
            wvVar.invoke(canvas);
        } finally {
            C1872sw.OooO0O0(1);
            canvas.restoreToCount(save);
            C1872sw.OooO00o(1);
        }
    }
}
