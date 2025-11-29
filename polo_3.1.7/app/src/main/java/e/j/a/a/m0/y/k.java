package e.j.a.a.m0.y;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import e.j.a.a.m0.i;
import e.j.a.a.m0.q;
import e.j.a.a.m0.y.e0;
import e.j.a.a.w0.v;
import java.util.Collections;
import java.util.List;

/* compiled from: DvbSubtitleReader.java */
/* loaded from: classes.dex */
public final class k implements l {

    /* renamed from: a  reason: collision with root package name */
    public final List<e0.a> f9632a;

    /* renamed from: b  reason: collision with root package name */
    public final q[] f9633b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f9634c;

    /* renamed from: d  reason: collision with root package name */
    public int f9635d;

    /* renamed from: e  reason: collision with root package name */
    public int f9636e;

    /* renamed from: f  reason: collision with root package name */
    public long f9637f;

    public k(List<e0.a> list) {
        this.f9632a = list;
        this.f9633b = new q[list.size()];
    }

    @Override // e.j.a.a.m0.y.l
    public void a() {
        this.f9634c = false;
    }

    @Override // e.j.a.a.m0.y.l
    public void b() {
        if (this.f9634c) {
            for (q qVar : this.f9633b) {
                qVar.a(this.f9637f, 1, this.f9636e, 0, null);
            }
            this.f9634c = false;
        }
    }

    @Override // e.j.a.a.m0.y.l
    public void a(i iVar, e0.d dVar) {
        for (int i2 = 0; i2 < this.f9633b.length; i2++) {
            e0.a aVar = this.f9632a.get(i2);
            dVar.a();
            q a2 = iVar.a(dVar.c(), 3);
            a2.a(Format.a(dVar.b(), "application/dvbsubs", (String) null, -1, 0, Collections.singletonList(aVar.f9582b), aVar.f9581a, (DrmInitData) null));
            this.f9633b[i2] = a2;
        }
    }

    @Override // e.j.a.a.m0.y.l
    public void a(long j, int i2) {
        if ((i2 & 4) != 0) {
            this.f9634c = true;
            this.f9637f = j;
            this.f9636e = 0;
            this.f9635d = 2;
        }
    }

    @Override // e.j.a.a.m0.y.l
    public void a(v vVar) {
        q[] qVarArr;
        if (!this.f9634c) {
            return;
        }
        if (this.f9635d != 2 || a(vVar, 32)) {
            if (this.f9635d != 1 || a(vVar, 0)) {
                int c2 = vVar.c();
                int a2 = vVar.a();
                for (q qVar : this.f9633b) {
                    vVar.e(c2);
                    qVar.a(vVar, a2);
                }
                this.f9636e += a2;
            }
        }
    }

    public final boolean a(v vVar, int i2) {
        if (vVar.a() == 0) {
            return false;
        }
        if (vVar.u() != i2) {
            this.f9634c = false;
        }
        this.f9635d--;
        return this.f9634c;
    }
}
