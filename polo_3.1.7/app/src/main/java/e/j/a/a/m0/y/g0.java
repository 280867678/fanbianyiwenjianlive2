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

/* compiled from: UserDataReader.java */
/* loaded from: classes.dex */
public final class g0 {

    /* renamed from: a  reason: collision with root package name */
    public final List<Format> f9610a;

    /* renamed from: b  reason: collision with root package name */
    public final q[] f9611b;

    public g0(List<Format> list) {
        this.f9610a = list;
        this.f9611b = new q[list.size()];
    }

    public void a(i iVar, e0.d dVar) {
        for (int i2 = 0; i2 < this.f9611b.length; i2++) {
            dVar.a();
            q a2 = iVar.a(dVar.c(), 3);
            Format format = this.f9610a.get(i2);
            String str = format.f2379h;
            boolean z = "application/cea-608".equals(str) || "application/cea-708".equals(str);
            e.a(z, "Invalid closed caption mime type provided: " + str);
            a2.a(Format.a(dVar.b(), str, null, -1, format.z, format.A, format.B, null, RecyclerView.FOREVER_NS, format.j));
            this.f9611b[i2] = a2;
        }
    }

    public void a(long j, v vVar) {
        if (vVar.a() >= 9) {
            int i2 = vVar.i();
            int i3 = vVar.i();
            int u = vVar.u();
            if (i2 == 434 && i3 == g.f10435a && u == 3) {
                g.b(j, vVar, this.f9611b);
            }
        }
    }
}
