package e.a.a.d.b;

/* compiled from: Duration.java */
/* loaded from: classes.dex */
public class g implements Cloneable {

    /* renamed from: a  reason: collision with root package name */
    private long f11222a;

    /* renamed from: b  reason: collision with root package name */
    private float f11223b = 1.0f;

    /* renamed from: c  reason: collision with root package name */
    public long f11224c;

    public g(long j2) {
        this.f11222a = j2;
        this.f11224c = j2;
    }

    public void a(long j2) {
        this.f11222a = j2;
        this.f11224c = ((float) this.f11222a) * this.f11223b;
    }

    public void a(float f2) {
        if (this.f11223b != f2) {
            this.f11223b = f2;
            this.f11224c = ((float) this.f11222a) * f2;
        }
    }
}
