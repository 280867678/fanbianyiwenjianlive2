package com.asha.vrlib.p099b;

/* renamed from: com.asha.vrlib.b.f */
/* loaded from: classes2.dex */
public class C3293f {

    /* renamed from: a */
    private static final C3293f f9855a = new C3295a();

    /* renamed from: b */
    private static final float f9856b = Float.MAX_VALUE;

    /* renamed from: c */
    private float f9857c;

    /* renamed from: d */
    private float f9858d;

    /* renamed from: e */
    private float f9859e;

    public C3293f() {
        m61014a();
    }

    /* renamed from: a */
    public void m61014a() {
        this.f9857c = Float.MAX_VALUE;
    }

    /* renamed from: b */
    public boolean m61011b() {
        return this.f9857c == Float.MAX_VALUE;
    }

    /* renamed from: a */
    public boolean m61013a(C3293f fVar) {
        return this.f9857c <= fVar.f9857c;
    }

    /* renamed from: c */
    public float mo60435c() {
        return this.f9858d;
    }

    /* renamed from: d */
    public float mo60436d() {
        return this.f9859e;
    }

    /* renamed from: a */
    public void mo61009a(float f, float f2, float f3) {
        this.f9857c = f;
        this.f9858d = f2;
        this.f9859e = f3;
    }

    /* renamed from: a */
    public static C3293f m61012a(C3293f fVar, C3293f fVar2) {
        return fVar.f9857c < fVar2.f9857c ? fVar : fVar2;
    }

    /* renamed from: e */
    public static C3293f m61010e() {
        return f9855a;
    }

    /* renamed from: com.asha.vrlib.b.f$a */
    /* loaded from: classes2.dex */
    private static class C3295a extends C3293f {
        private C3295a() {
        }

        @Override // com.asha.vrlib.p099b.C3293f
        /* renamed from: a */
        public void mo61009a(float f, float f2, float f3) {
            throw new RuntimeException("NotHit can't be set.");
        }
    }
}
