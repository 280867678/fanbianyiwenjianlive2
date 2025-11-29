package e.j.a.a.m0;

import e.j.a.a.m0.s.c;
import e.j.a.a.m0.v.g;
import e.j.a.a.m0.v.i;
import e.j.a.a.m0.w.d;
import e.j.a.a.m0.y.d0;
import e.j.a.a.m0.y.w;
import e.j.a.a.m0.z.b;
import java.lang.reflect.Constructor;

/* compiled from: DefaultExtractorsFactory.java */
/* loaded from: classes.dex */
public final class e implements j {
    public static final Constructor<? extends g> j;

    /* renamed from: a  reason: collision with root package name */
    public boolean f9217a;

    /* renamed from: b  reason: collision with root package name */
    public int f9218b;

    /* renamed from: c  reason: collision with root package name */
    public int f9219c;

    /* renamed from: d  reason: collision with root package name */
    public int f9220d;

    /* renamed from: e  reason: collision with root package name */
    public int f9221e;

    /* renamed from: f  reason: collision with root package name */
    public int f9222f;

    /* renamed from: g  reason: collision with root package name */
    public int f9223g;

    /* renamed from: h  reason: collision with root package name */
    public int f9224h = 1;

    /* renamed from: i  reason: collision with root package name */
    public int f9225i;

    static {
        Constructor<? extends g> constructor;
        try {
            constructor = Class.forName("com.google.android.exoplayer2.ext.flac.FlacExtractor").asSubclass(g.class).getConstructor(new Class[0]);
        } catch (ClassNotFoundException unused) {
            constructor = null;
        } catch (Exception e2) {
            throw new RuntimeException("Error instantiating FLAC extension", e2);
        }
        j = constructor;
    }

    @Override // e.j.a.a.m0.j
    public synchronized g[] a() {
        g[] gVarArr;
        gVarArr = new g[j == null ? 12 : 13];
        gVarArr[0] = new e.j.a.a.m0.t.e(this.f9220d);
        int i2 = 1;
        gVarArr[1] = new g(this.f9222f);
        gVarArr[2] = new i(this.f9221e);
        gVarArr[3] = new e.j.a.a.m0.u.e(this.f9223g | (this.f9217a ? 1 : 0));
        gVarArr[4] = new e.j.a.a.m0.y.g(0L, this.f9218b | (this.f9217a ? 1 : 0));
        gVarArr[5] = new e.j.a.a.m0.y.e();
        gVarArr[6] = new d0(this.f9224h, this.f9225i);
        gVarArr[7] = new c();
        gVarArr[8] = new d();
        gVarArr[9] = new w();
        gVarArr[10] = new b();
        int i3 = this.f9219c;
        if (!this.f9217a) {
            i2 = 0;
        }
        gVarArr[11] = new e.j.a.a.m0.r.b(i2 | i3);
        if (j != null) {
            try {
                gVarArr[12] = (g) j.newInstance(new Object[0]);
            } catch (Exception e2) {
                throw new IllegalStateException("Unexpected error creating FLAC extractor", e2);
            }
        }
        return gVarArr;
    }
}
