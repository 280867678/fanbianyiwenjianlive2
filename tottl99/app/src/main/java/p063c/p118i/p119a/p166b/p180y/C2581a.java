package p063c.p118i.p119a.p166b.p180y;

import android.graphics.RectF;
import java.util.Arrays;

/* renamed from: c.i.a.b.y.a */
/* loaded from: classes.dex */
public final class C2581a implements AbstractC2583c {

    /* renamed from: a */
    private final float f11845a;

    public C2581a(float f) {
        this.f11845a = f;
    }

    @Override // p063c.p118i.p119a.p166b.p180y.AbstractC2583c
    /* renamed from: a */
    public float mo9276a(RectF rectF) {
        return this.f11845a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2581a) && this.f11845a == ((C2581a) obj).f11845a;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f11845a)});
    }
}
