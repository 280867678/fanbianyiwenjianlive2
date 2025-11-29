package e.j.a.a.m0.y;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import e.j.a.a.m0.i;
import e.j.a.a.m0.q;
import e.j.a.a.m0.y.e0;
import e.j.a.a.w0.f0;
import e.j.a.a.w0.v;

/* compiled from: SpliceInfoSectionReader.java */
/* loaded from: classes.dex */
public final class a0 implements x {

    /* renamed from: a  reason: collision with root package name */
    public f0 f9543a;

    /* renamed from: b  reason: collision with root package name */
    public q f9544b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f9545c;

    @Override // e.j.a.a.m0.y.x
    public void a(f0 f0Var, i iVar, e0.d dVar) {
        this.f9543a = f0Var;
        dVar.a();
        this.f9544b = iVar.a(dVar.c(), 4);
        this.f9544b.a(Format.a(dVar.b(), "application/x-scte35", (String) null, -1, (DrmInitData) null));
    }

    @Override // e.j.a.a.m0.y.x
    public void a(v vVar) {
        if (!this.f9545c) {
            if (this.f9543a.c() != -9223372036854775807L) {
                this.f9544b.a(Format.a(null, "application/x-scte35", this.f9543a.c()));
                this.f9545c = true;
            } else {
                return;
            }
        }
        int a2 = vVar.a();
        this.f9544b.a(vVar, a2);
        this.f9544b.a(this.f9543a.b(), 1, a2, 0, null);
    }
}
