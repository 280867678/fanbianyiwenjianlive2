package p063c.p118i.p119a.p166b.p174s;

import android.content.Context;
import android.graphics.Color;
import p006b.p028g.p029d.C1017a;
import p063c.p118i.p119a.p166b.C2549b;
import p063c.p118i.p119a.p166b.p171p.C2577a;
import p063c.p118i.p119a.p166b.p177v.C2586b;

/* renamed from: c.i.a.b.s.a */
/* loaded from: classes.dex */
public class C2580a {

    /* renamed from: a */
    private final boolean f11791a;

    /* renamed from: b */
    private final int f11792b;

    /* renamed from: c */
    private final int f11793c;

    /* renamed from: d */
    private final float f11794d;

    public C2580a(Context context) {
        this.f11791a = C2586b.m16649b(context, C2549b.f10916v, false);
        this.f11792b = C2577a.m16677b(context, C2549b.f10915u, 0);
        this.f11793c = C2577a.m16677b(context, C2549b.f10913s, 0);
        this.f11794d = context.getResources().getDisplayMetrics().density;
    }

    /* renamed from: e */
    private boolean m16664e(int i) {
        return C1017a.m22022e(i, 255) == this.f11793c;
    }

    /* renamed from: a */
    public float m16668a(float f) {
        float f2 = this.f11794d;
        if (f2 <= 0.0f || f <= 0.0f) {
            return 0.0f;
        }
        return Math.min(((((float) Math.log1p(f / f2)) * 4.5f) + 2.0f) / 100.0f, 1.0f);
    }

    /* renamed from: b */
    public int m16667b(int i, float f) {
        float m16668a = m16668a(f);
        return C1017a.m22022e(C2577a.m16672g(C1017a.m22022e(i, 255), this.f11792b, m16668a), Color.alpha(i));
    }

    /* renamed from: c */
    public int m16666c(int i, float f) {
        return (!this.f11791a || !m16664e(i)) ? i : m16667b(i, f);
    }

    /* renamed from: d */
    public boolean m16665d() {
        return this.f11791a;
    }
}
