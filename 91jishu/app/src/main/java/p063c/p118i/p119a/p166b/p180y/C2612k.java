package p063c.p118i.p119a.p166b.p180y;

import android.graphics.RectF;
import java.util.Arrays;

/* renamed from: c.i.a.b.y.k */
/* loaded from: classes.dex */
public final class C2612k implements AbstractC2601c {

    /* renamed from: a */
    private final float f11907a;

    public C2612k(float f) {
        this.f11907a = f;
    }

    @Override // p063c.p118i.p119a.p166b.p180y.AbstractC2601c
    /* renamed from: a */
    public float mo16537a(RectF rectF) {
        return this.f11907a * rectF.height();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2612k) && this.f11907a == ((C2612k) obj).f11907a;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f11907a)});
    }
}
