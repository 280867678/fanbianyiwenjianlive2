package p063c.p120j.p121a.p168b.p182y;

import android.graphics.RectF;
import java.util.Arrays;

/* renamed from: c.j.a.b.y.k */
/* loaded from: classes.dex */
public final class C2636k implements AbstractC2625c {

    /* renamed from: a */
    private final float f11935a;

    public C2636k(float f) {
        this.f11935a = f;
    }

    @Override // p063c.p120j.p121a.p168b.p182y.AbstractC2625c
    /* renamed from: a */
    public float mo17544a(RectF rectF) {
        return this.f11935a * rectF.height();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2636k) && this.f11935a == ((C2636k) obj).f11935a;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f11935a)});
    }
}
