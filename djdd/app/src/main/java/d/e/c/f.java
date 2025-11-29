package d.e.c;

import java.util.EnumSet;
import java.util.Set;

/* compiled from: DlType.java */
/* loaded from: classes.dex */
public enum f {
    Cache(1),
    Download(2),
    CAndD(3);
    

    /* renamed from: a  reason: collision with root package name */
    private int f8225a;

    f(int i2) {
        this.f8225a = i2;
    }

    public static f a(int i2) {
        if (i2 == 1) {
            return Cache;
        }
        if (i2 == 2) {
            return Download;
        }
        if (i2 == 3) {
            return CAndD;
        }
        return Download;
    }

    public long b() {
        return this.f8225a;
    }

    public boolean c() {
        return a(h.CACHE);
    }

    public boolean d() {
        return a(h.DOWNLOAD);
    }

    public static f a(Set<h> set) {
        int i2 = 0;
        for (h hVar : set) {
            i2 |= hVar.a();
        }
        return a(i2);
    }

    public boolean a(h hVar) {
        byte a2 = hVar.a();
        return (this.f8225a & a2) == a2;
    }

    public EnumSet<h> a() {
        h[] values;
        EnumSet<h> noneOf = EnumSet.noneOf(h.class);
        for (h hVar : h.values()) {
            byte a2 = hVar.a();
            if ((this.f8225a & a2) == a2) {
                noneOf.add(hVar);
            }
        }
        return noneOf;
    }
}
