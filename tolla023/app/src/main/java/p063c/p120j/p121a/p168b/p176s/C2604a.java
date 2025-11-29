package p063c.p120j.p121a.p168b.p176s;

import android.content.Context;
import android.graphics.Color;
import p006b.p028g.p029d.C1025a;
import p063c.p120j.p121a.p168b.C2573b;
import p063c.p120j.p121a.p168b.p173p.C2601a;
import p063c.p120j.p121a.p168b.p179v.C2610b;

/* renamed from: c.j.a.b.s.a */
/* loaded from: classes.dex */
public class C2604a {

    /* renamed from: a */
    private final boolean f11819a;

    /* renamed from: b */
    private final int f11820b;

    /* renamed from: c */
    private final int f11821c;

    /* renamed from: d */
    private final float f11822d;

    public C2604a(Context context) {
        this.f11819a = C2610b.m17656b(context, C2573b.f10944v, false);
        this.f11820b = C2601a.m17684b(context, C2573b.f10943u, 0);
        this.f11821c = C2601a.m17684b(context, C2573b.f10941s, 0);
        this.f11822d = context.getResources().getDisplayMetrics().density;
    }

    /* renamed from: e */
    private boolean m17671e(int i) {
        return C1025a.m23067e(i, 255) == this.f11821c;
    }

    /* renamed from: a */
    public float m17675a(float f) {
        float f2 = this.f11822d;
        if (f2 <= 0.0f || f <= 0.0f) {
            return 0.0f;
        }
        return Math.min(((((float) Math.log1p(f / f2)) * 4.5f) + 2.0f) / 100.0f, 1.0f);
    }

    /* renamed from: b */
    public int m17674b(int i, float f) {
        float m17675a = m17675a(f);
        return C1025a.m23067e(C2601a.m17679g(C1025a.m23067e(i, 255), this.f11820b, m17675a), Color.alpha(i));
    }

    /* renamed from: c */
    public int m17673c(int i, float f) {
        return (!this.f11819a || !m17671e(i)) ? i : m17674b(i, f);
    }

    /* renamed from: d */
    public boolean m17672d() {
        return this.f11819a;
    }
}
