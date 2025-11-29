package master.flame.danmaku.danmaku.model;

/* renamed from: master.flame.danmaku.danmaku.model.g */
/* loaded from: classes.dex */
public class C19897g implements Cloneable {

    /* renamed from: a */
    public long f60902a;

    /* renamed from: b */
    private long f60903b;

    /* renamed from: c */
    private float f60904c = 1.0f;

    public C19897g(long j) {
        this.f60903b = j;
        this.f60902a = j;
    }

    /* renamed from: a */
    public void m8893a(long j) {
        this.f60903b = j;
        this.f60902a = ((float) this.f60903b) * this.f60904c;
    }

    /* renamed from: a */
    public void m8894a(float f) {
        if (this.f60904c != f) {
            this.f60904c = f;
            this.f60902a = ((float) this.f60903b) * f;
        }
    }
}
