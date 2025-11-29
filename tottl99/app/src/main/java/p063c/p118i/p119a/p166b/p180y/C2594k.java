package p063c.p118i.p119a.p166b.p180y;

import android.graphics.RectF;
import java.util.Arrays;

/* renamed from: c.i.a.b.y.k */
/* loaded from: classes.dex */
public final class C2594k implements AbstractC2583c {

    /* renamed from: a */
    private final float f11901a;

    public C2594k(float f) {
        this.f11901a = f;
    }

    @Override // p063c.p118i.p119a.p166b.p180y.AbstractC2583c
    /* renamed from: a */
    public float mo9276a(RectF rectF) {
        return this.f11901a * rectF.height();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2594k) && this.f11901a == ((C2594k) obj).f11901a;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f11901a)});
    }
}
