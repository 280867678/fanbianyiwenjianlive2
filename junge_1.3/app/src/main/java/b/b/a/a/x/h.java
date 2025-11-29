package b.b.a.a.x;

import android.graphics.RectF;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class h implements c {

    /* renamed from: a  reason: collision with root package name */
    public final float f2356a;

    public h(float f2) {
        this.f2356a = f2;
    }

    @Override // b.b.a.a.x.c
    public float a(RectF rectF) {
        return rectF.height() * this.f2356a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof h) && this.f2356a == ((h) obj).f2356a;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f2356a)});
    }
}
