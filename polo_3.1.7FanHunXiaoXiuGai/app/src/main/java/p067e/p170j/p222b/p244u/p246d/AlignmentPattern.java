package p067e.p170j.p222b.p244u.p246d;

import p067e.p170j.p222b.ResultPoint;

/* renamed from: e.j.b.u.d.a */
/* loaded from: classes.dex */
public final class AlignmentPattern extends ResultPoint {

    /* renamed from: c */
    public final float f17000c;

    public AlignmentPattern(float f, float f2, float f3) {
        super(f, f2);
        this.f17000c = f3;
    }

    /* renamed from: a */
    public boolean m5227a(float f, float f2, float f3) {
        if (Math.abs(f2 - m5904b()) > f || Math.abs(f3 - m5908a()) > f) {
            return false;
        }
        float abs = Math.abs(f - this.f17000c);
        return abs <= 1.0f || abs <= this.f17000c;
    }

    /* renamed from: b */
    public AlignmentPattern m5226b(float f, float f2, float f3) {
        return new AlignmentPattern((m5908a() + f2) / 2.0f, (m5904b() + f) / 2.0f, (this.f17000c + f3) / 2.0f);
    }
}
