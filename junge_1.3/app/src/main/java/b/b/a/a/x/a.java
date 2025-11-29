package b.b.a.a.x;

import android.graphics.RectF;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class a implements c {

    /* renamed from: a  reason: collision with root package name */
    public final float f2339a;

    public a(float f2) {
        this.f2339a = f2;
    }

    @Override // b.b.a.a.x.c
    public float a(RectF rectF) {
        return this.f2339a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && this.f2339a == ((a) obj).f2339a;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f2339a)});
    }
}
