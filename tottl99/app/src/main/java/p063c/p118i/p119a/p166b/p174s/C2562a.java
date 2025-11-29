package p063c.p118i.p119a.p166b.p174s;

import android.content.Context;
import android.graphics.Color;
import p006b.p028g.p029d.C0999a;
import p063c.p118i.p119a.p166b.C2531b;
import p063c.p118i.p119a.p166b.p171p.C2559a;
import p063c.p118i.p119a.p166b.p177v.C2568b;

/* renamed from: c.i.a.b.s.a */
/* loaded from: classes.dex */
public class C2562a {

    /* renamed from: a */
    private final boolean f11785a;

    /* renamed from: b */
    private final int f11786b;

    /* renamed from: c */
    private final int f11787c;

    /* renamed from: d */
    private final float f11788d;

    public C2562a(Context context) {
        this.f11785a = C2568b.m12770b(context, C2531b.f10910v, false);
        this.f11786b = C2559a.m12739b(context, C2531b.f10909u, 0);
        this.f11787c = C2559a.m12739b(context, C2531b.f10907s, 0);
        this.f11788d = context.getResources().getDisplayMetrics().density;
    }

    /* renamed from: e */
    private boolean m12748e(int i) {
        return C0999a.m5763e(i, 255) == this.f11787c;
    }

    /* renamed from: a */
    public float mo9234a(float f) {
        float f2 = this.f11788d;
        if (f2 <= 0.0f || f <= 0.0f) {
            return 0.0f;
        }
        return Math.min(((((float) Math.log1p(f / f2)) * 4.5f) + 2.0f) / 100.0f, 1.0f);
    }

    /* renamed from: b */
    public int mo9235b(int i, float f) {
        float mo9234a = mo9234a(f);
        return C0999a.m5763e(C2559a.m12744g(C0999a.m5763e(i, 255), this.f11786b, mo9234a), Color.alpha(i));
    }

    /* renamed from: c */
    public int mo9236c(int i, float f) {
        return (!this.f11785a || !m12748e(i)) ? i : mo9235b(i, f);
    }

    /* renamed from: d */
    public boolean mo9237d() {
        return this.f11785a;
    }
}
