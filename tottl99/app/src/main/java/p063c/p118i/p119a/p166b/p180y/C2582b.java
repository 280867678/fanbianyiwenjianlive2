package p063c.p118i.p119a.p166b.p180y;

import android.graphics.RectF;
import java.util.Arrays;

/* renamed from: c.i.a.b.y.b */
/* loaded from: classes.dex */
public final class C2582b implements AbstractC2583c {

    /* renamed from: a */
    private final AbstractC2583c f11846a;

    /* renamed from: b */
    private final float f11847b;

    public C2582b(float f, AbstractC2583c abstractC2583c) {
        while (abstractC2583c instanceof C2582b) {
            abstractC2583c = ((C2582b) abstractC2583c).f11846a;
            f += ((C2582b) abstractC2583c).f11847b;
        }
        this.f11846a = abstractC2583c;
        this.f11847b = f;
    }

    @Override // p063c.p118i.p119a.p166b.p180y.AbstractC2583c
    /* renamed from: a */
    public float mo9276a(RectF rectF) {
        return Math.max(0.0f, this.f11846a.mo9276a(rectF) + this.f11847b);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2582b)) {
            return false;
        }
        C2582b c2582b = (C2582b) obj;
        return this.f11846a.equals(c2582b.f11846a) && this.f11847b == c2582b.f11847b;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f11846a, Float.valueOf(this.f11847b)});
    }
}
