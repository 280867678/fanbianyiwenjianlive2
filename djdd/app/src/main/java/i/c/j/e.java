package i.c.j;

import i.c.b;
import i.c.i.c;
import i.c.k.d;

/* compiled from: StaticMarkerBinder.java */
/* loaded from: classes.dex */
public class e implements d {
    public static final e SINGLETON = new e();

    /* renamed from: a  reason: collision with root package name */
    final b f12777a = new c();

    private e() {
    }

    public static e c() {
        return SINGLETON;
    }

    @Override // i.c.k.d
    public b a() {
        return this.f12777a;
    }

    @Override // i.c.k.d
    public String b() {
        return c.class.getName();
    }
}
