package p063c.p120j.p121a.p168b.p182y;

import android.graphics.RectF;
import java.util.Arrays;

/* renamed from: c.j.a.b.y.a */
/* loaded from: classes.dex */
public final class C2623a implements AbstractC2625c {

    /* renamed from: a */
    private final float f11879a;

    public C2623a(float f) {
        this.f11879a = f;
    }

    @Override // p063c.p120j.p121a.p168b.p182y.AbstractC2625c
    /* renamed from: a */
    public float mo17544a(RectF rectF) {
        return this.f11879a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2623a) && this.f11879a == ((C2623a) obj).f11879a;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f11879a)});
    }
}
