package p063c.p118i.p119a.p166b.p180y;

import android.graphics.RectF;
import java.util.Arrays;

/* renamed from: c.i.a.b.y.a */
/* loaded from: classes.dex */
public final class C2599a implements AbstractC2601c {

    /* renamed from: a */
    private final float f11851a;

    public C2599a(float f) {
        this.f11851a = f;
    }

    @Override // p063c.p118i.p119a.p166b.p180y.AbstractC2601c
    /* renamed from: a */
    public float mo16537a(RectF rectF) {
        return this.f11851a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2599a) && this.f11851a == ((C2599a) obj).f11851a;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f11851a)});
    }
}
