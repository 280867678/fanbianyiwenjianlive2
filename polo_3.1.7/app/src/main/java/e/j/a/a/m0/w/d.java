package e.j.a.a.m0.w;

import com.google.android.exoplayer2.ParserException;
import e.j.a.a.m0.g;
import e.j.a.a.m0.h;
import e.j.a.a.m0.i;
import e.j.a.a.m0.n;
import e.j.a.a.m0.q;
import e.j.a.a.w0.v;
import java.io.IOException;

/* compiled from: OggExtractor.java */
/* loaded from: classes.dex */
public class d implements g {

    /* renamed from: a  reason: collision with root package name */
    public i f9490a;

    /* renamed from: b  reason: collision with root package name */
    public i f9491b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f9492c;

    static {
        a aVar = a.f9474a;
    }

    public static /* synthetic */ g[] a() {
        return new g[]{new d()};
    }

    public final boolean b(h hVar) throws IOException, InterruptedException {
        f fVar = new f();
        if (fVar.a(hVar, true) && (fVar.f9500b & 2) == 2) {
            int min = Math.min(fVar.f9504f, 8);
            v vVar = new v(min);
            hVar.a(vVar.f10906a, 0, min);
            a(vVar);
            if (c.c(vVar)) {
                this.f9491b = new c();
            } else {
                a(vVar);
                if (k.c(vVar)) {
                    this.f9491b = new k();
                } else {
                    a(vVar);
                    if (h.b(vVar)) {
                        this.f9491b = new h();
                    }
                }
            }
            return true;
        }
        return false;
    }

    @Override // e.j.a.a.m0.g
    public void release() {
    }

    @Override // e.j.a.a.m0.g
    public boolean a(h hVar) throws IOException, InterruptedException {
        try {
            return b(hVar);
        } catch (ParserException unused) {
            return false;
        }
    }

    @Override // e.j.a.a.m0.g
    public void a(i iVar) {
        this.f9490a = iVar;
    }

    @Override // e.j.a.a.m0.g
    public void a(long j, long j2) {
        i iVar = this.f9491b;
        if (iVar != null) {
            iVar.a(j, j2);
        }
    }

    @Override // e.j.a.a.m0.g
    public int a(h hVar, n nVar) throws IOException, InterruptedException {
        if (this.f9491b == null) {
            if (b(hVar)) {
                hVar.c();
            } else {
                throw new ParserException("Failed to determine bitstream type");
            }
        }
        if (!this.f9492c) {
            q a2 = this.f9490a.a(0, 1);
            this.f9490a.a();
            this.f9491b.a(this.f9490a, a2);
            this.f9492c = true;
        }
        return this.f9491b.a(hVar, nVar);
    }

    public static v a(v vVar) {
        vVar.e(0);
        return vVar;
    }
}
