package p063c.p118i.p119a.p166b.p180y;

import android.graphics.RectF;
import java.util.Arrays;

/* renamed from: c.i.a.b.y.b */
/* loaded from: classes.dex */
public final class C2600b implements AbstractC2601c {

    /* renamed from: a */
    private final AbstractC2601c f11852a;

    /* renamed from: b */
    private final float f11853b;

    public C2600b(float f, AbstractC2601c abstractC2601c) {
        while (abstractC2601c instanceof C2600b) {
            abstractC2601c = ((C2600b) abstractC2601c).f11852a;
            f += ((C2600b) abstractC2601c).f11853b;
        }
        this.f11852a = abstractC2601c;
        this.f11853b = f;
    }

    @Override // p063c.p118i.p119a.p166b.p180y.AbstractC2601c
    /* renamed from: a */
    public float mo16537a(RectF rectF) {
        return Math.max(0.0f, this.f11852a.mo16537a(rectF) + this.f11853b);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2600b)) {
            return false;
        }
        C2600b c2600b = (C2600b) obj;
        return this.f11852a.equals(c2600b.f11852a) && this.f11853b == c2600b.f11853b;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f11852a, Float.valueOf(this.f11853b)});
    }
}
