package i.c.j;

import i.c.i.i;
import i.c.k.c;

/* compiled from: StaticMDCBinder.java */
/* loaded from: classes.dex */
public class d {
    public static final d SINGLETON = new d();

    private d() {
    }

    public static final d c() {
        return SINGLETON;
    }

    public c a() {
        return new i();
    }

    public String b() {
        return i.class.getName();
    }
}
