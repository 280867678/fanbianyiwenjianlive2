package p063c.p120j.p121a.p168b.p172o;

import android.graphics.Canvas;
import android.os.Build;

/* renamed from: c.j.a.b.o.a */
/* loaded from: classes.dex */
public class C2600a {
    /* renamed from: a */
    public static int m17686a(Canvas canvas, float f, float f2, float f3, float f4, int i) {
        return Build.VERSION.SDK_INT > 21 ? canvas.saveLayerAlpha(f, f2, f3, f4, i) : canvas.saveLayerAlpha(f, f2, f3, f4, i, 31);
    }
}
