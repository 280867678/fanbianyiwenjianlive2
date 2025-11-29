package e.j0.f;

import d.j.b.d;

/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a  reason: collision with root package name */
    public c f3050a;

    /* renamed from: b  reason: collision with root package name */
    public long f3051b = -1;

    /* renamed from: c  reason: collision with root package name */
    public final String f3052c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f3053d;

    public a(String str, boolean z) {
        d.d(str, "name");
        this.f3052c = str;
        this.f3053d = z;
    }

    public abstract long a();

    public String toString() {
        return this.f3052c;
    }
}
