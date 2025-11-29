package e.j.a.a.m0.y;

import android.support.v7.widget.RecyclerView;
import android.util.SparseArray;
import com.google.android.exoplayer2.Format;
import e.j.a.a.m0.y.e0;
import e.j.a.a.s0.l.d;
import e.j.a.a.w0.v;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: DefaultTsPayloadReaderFactory.java */
/* loaded from: classes.dex */
public final class i implements e0.c {

    /* renamed from: a  reason: collision with root package name */
    public final int f9621a;

    /* renamed from: b  reason: collision with root package name */
    public final List<Format> f9622b;

    public i(int i2) {
        this(i2, Collections.singletonList(Format.a(null, "application/cea-608", 0, null)));
    }

    @Override // e.j.a.a.m0.y.e0.c
    public SparseArray<e0> a() {
        return new SparseArray<>();
    }

    public final g0 b(e0.b bVar) {
        return new g0(c(bVar));
    }

    public final List<Format> c(e0.b bVar) {
        int i2;
        String str;
        if (a(32)) {
            return this.f9622b;
        }
        v vVar = new v(bVar.f9586d);
        List<Format> list = this.f9622b;
        while (vVar.a() > 0) {
            int u = vVar.u();
            int c2 = vVar.c() + vVar.u();
            if (u == 134) {
                list = new ArrayList<>();
                int u2 = vVar.u() & 31;
                for (int i3 = 0; i3 < u2; i3++) {
                    String b2 = vVar.b(3);
                    int u3 = vVar.u();
                    boolean z = true;
                    boolean z2 = (u3 & 128) != 0;
                    if (z2) {
                        i2 = u3 & 63;
                        str = "application/cea-708";
                    } else {
                        str = "application/cea-608";
                        i2 = 1;
                    }
                    byte u4 = (byte) vVar.u();
                    vVar.f(1);
                    List<byte[]> list2 = null;
                    if (z2) {
                        if ((u4 & 64) == 0) {
                            z = false;
                        }
                        list2 = d.a(z);
                    }
                    list.add(Format.a(null, str, null, -1, 0, b2, i2, null, RecyclerView.FOREVER_NS, list2));
                }
            }
            vVar.e(c2);
        }
        return list;
    }

    @Override // e.j.a.a.m0.y.e0.c
    public e0 a(int i2, e0.b bVar) {
        if (i2 == 2) {
            return new t(new m(b(bVar)));
        }
        if (i2 == 3 || i2 == 4) {
            return new t(new r(bVar.f9584b));
        }
        if (i2 != 15) {
            if (i2 != 17) {
                if (i2 == 21) {
                    return new t(new p());
                }
                if (i2 != 27) {
                    if (i2 == 36) {
                        return new t(new o(a(bVar)));
                    }
                    if (i2 == 89) {
                        return new t(new k(bVar.f9585c));
                    }
                    if (i2 != 138) {
                        if (i2 != 129) {
                            if (i2 != 130) {
                                if (i2 != 134) {
                                    if (i2 != 135) {
                                        return null;
                                    }
                                } else if (a(16)) {
                                    return null;
                                } else {
                                    return new y(new a0());
                                }
                            }
                        }
                        return new t(new f(bVar.f9584b));
                    }
                    return new t(new j(bVar.f9584b));
                } else if (a(4)) {
                    return null;
                } else {
                    return new t(new n(a(bVar), a(1), a(8)));
                }
            } else if (a(2)) {
                return null;
            } else {
                return new t(new q(bVar.f9584b));
            }
        } else if (a(2)) {
            return null;
        } else {
            return new t(new h(false, bVar.f9584b));
        }
    }

    public i(int i2, List<Format> list) {
        this.f9621a = i2;
        this.f9622b = list;
    }

    public final z a(e0.b bVar) {
        return new z(c(bVar));
    }

    public final boolean a(int i2) {
        return (i2 & this.f9621a) != 0;
    }
}
