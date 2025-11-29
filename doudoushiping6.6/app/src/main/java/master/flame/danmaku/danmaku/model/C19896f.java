package master.flame.danmaku.danmaku.model;

/* renamed from: master.flame.danmaku.danmaku.model.f */
/* loaded from: classes.dex */
public class C19896f {

    /* renamed from: a */
    public long f60900a;

    /* renamed from: b */
    private long f60901b;

    public C19896f() {
    }

    public C19896f(long j) {
        m8896a(j);
    }

    /* renamed from: a */
    public long m8896a(long j) {
        this.f60901b = j - this.f60900a;
        this.f60900a = j;
        return this.f60901b;
    }

    /* renamed from: b */
    public long m8895b(long j) {
        return m8896a(this.f60900a + j);
    }

    /* renamed from: a */
    public long m8897a() {
        return this.f60901b;
    }
}
