package e.j.a.a.m0.y;

import android.support.v7.widget.RecyclerView;
import com.google.android.exoplayer2.Format;
import e.j.a.a.m0.i;
import e.j.a.a.m0.q;
import e.j.a.a.m0.y.e0;
import e.j.a.a.s0.l.g;
import e.j.a.a.w0.e;
import e.j.a.a.w0.v;
import java.util.List;

/* compiled from: SeiReader.java */
/* loaded from: classes.dex */
public final class z {

    /* renamed from: a  reason: collision with root package name */
    public final List<Format> f9768a;

    /* renamed from: b  reason: collision with root package name */
    public final q[] f9769b;

    public z(List<Format> list) {
        this.f9768a = list;
        this.f9769b = new q[list.size()];
    }

    public void a(i iVar, e0.d dVar) {
        for (int i2 = 0; i2 < this.f9769b.length; i2++) {
            dVar.a();
            q a2 = iVar.a(dVar.c(), 3);
            Format format = this.f9768a.get(i2);
            String str = format.f2379h;
            boolean z = "application/cea-608".equals(str) || "application/cea-708".equals(str);
            e.a(z, "Invalid closed caption mime type provided: " + str);
            String str2 = format.f2373b;
            if (str2 == null) {
                str2 = dVar.b();
            }
            a2.a(Format.a(str2, str, null, -1, format.z, format.A, format.B, null, RecyclerView.FOREVER_NS, format.j));
            this.f9769b[i2] = a2;
        }
    }

    public void a(long j, v vVar) {
        g.a(j, vVar, this.f9769b);
    }
}
