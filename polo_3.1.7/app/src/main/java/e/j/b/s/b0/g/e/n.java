package e.j.b.s.b0.g.e;

/* compiled from: DecodedInformation.java */
/* loaded from: classes.dex */
public final class n extends p {

    /* renamed from: b  reason: collision with root package name */
    public final String f11199b;

    /* renamed from: c  reason: collision with root package name */
    public final int f11200c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f11201d;

    public n(int i2, String str) {
        super(i2);
        this.f11199b = str;
        this.f11201d = false;
        this.f11200c = 0;
    }

    public String b() {
        return this.f11199b;
    }

    public int c() {
        return this.f11200c;
    }

    public boolean d() {
        return this.f11201d;
    }

    public n(int i2, String str, int i3) {
        super(i2);
        this.f11201d = true;
        this.f11200c = i3;
        this.f11199b = str;
    }
}
