package p063c.p120j.p121a.p168b.p182y;

import android.graphics.RectF;
import java.util.Arrays;

/* renamed from: c.j.a.b.y.b */
/* loaded from: classes.dex */
public final class C2624b implements AbstractC2625c {

    /* renamed from: a */
    private final AbstractC2625c f11880a;

    /* renamed from: b */
    private final float f11881b;

    public C2624b(float f, AbstractC2625c abstractC2625c) {
        while (abstractC2625c instanceof C2624b) {
            abstractC2625c = ((C2624b) abstractC2625c).f11880a;
            f += ((C2624b) abstractC2625c).f11881b;
        }
        this.f11880a = abstractC2625c;
        this.f11881b = f;
    }

    @Override // p063c.p120j.p121a.p168b.p182y.AbstractC2625c
    /* renamed from: a */
    public float mo17544a(RectF rectF) {
        return Math.max(0.0f, this.f11880a.mo17544a(rectF) + this.f11881b);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2624b)) {
            return false;
        }
        C2624b c2624b = (C2624b) obj;
        return this.f11880a.equals(c2624b.f11880a) && this.f11881b == c2624b.f11881b;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f11880a, Float.valueOf(this.f11881b)});
    }
}
