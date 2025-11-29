package p063c.p118i.p119a.p166b.p170o;

import android.graphics.Canvas;
import android.os.Build;

/* renamed from: c.i.a.b.o.a */
/* loaded from: classes.dex */
public class C2576a {
    /* renamed from: a */
    public static int m16679a(Canvas canvas, float f, float f2, float f3, float f4, int i) {
        return Build.VERSION.SDK_INT > 21 ? canvas.saveLayerAlpha(f, f2, f3, f4, i) : canvas.saveLayerAlpha(f, f2, f3, f4, i, 31);
    }
}
