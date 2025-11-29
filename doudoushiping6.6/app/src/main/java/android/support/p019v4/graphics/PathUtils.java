package android.support.p019v4.graphics;

import android.graphics.Path;
import android.graphics.PointF;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0213ak;
import android.support.annotation.AbstractC0243q;
import java.util.ArrayList;
import java.util.Collection;

/* renamed from: android.support.v4.graphics.PathUtils */
/* loaded from: classes3.dex */
public final class PathUtils {
    @AbstractC0213ak(m72229a = 26)
    @AbstractC0208af
    public static Collection<PathSegment> flatten(@AbstractC0208af Path path) {
        return flatten(path, 0.5f);
    }

    @AbstractC0213ak(m72229a = 26)
    @AbstractC0208af
    public static Collection<PathSegment> flatten(@AbstractC0208af Path path, @AbstractC0243q(m72211a = 0.0d) float f) {
        float[] approximate = path.approximate(f);
        int length = approximate.length / 3;
        ArrayList arrayList = new ArrayList(length);
        for (int i = 1; i < length; i++) {
            int i2 = i * 3;
            int i3 = (i - 1) * 3;
            float f2 = approximate[i2];
            float f3 = approximate[i2 + 1];
            float f4 = approximate[i2 + 2];
            float f5 = approximate[i3];
            float f6 = approximate[i3 + 1];
            float f7 = approximate[i3 + 2];
            if (!(f2 == f5 || (f3 == f6 && f4 == f7))) {
                arrayList.add(new PathSegment(new PointF(f6, f7), f5, new PointF(f3, f4), f2));
            }
        }
        return arrayList;
    }

    private PathUtils() {
    }
}
