package d.b.a.q.p.a0;

import a.b.a.g0;
import a.b.a.h0;
import android.annotation.SuppressLint;
import d.b.a.q.h;
import d.b.a.q.p.a0.j;
import d.b.a.q.p.u;
import d.b.a.w.g;

/* compiled from: LruResourceCache.java */
/* loaded from: classes.dex */
public class i extends g<h, u<?>> implements j {

    /* renamed from: e  reason: collision with root package name */
    private j.a f6518e;

    public i(long j2) {
        super(j2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public void a(@g0 h hVar, @h0 u<?> uVar) {
        j.a aVar = this.f6518e;
        if (aVar != null && uVar != null) {
            aVar.a(uVar);
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // d.b.a.q.p.a0.j
    @h0
    public /* bridge */ /* synthetic */ u a(@g0 h hVar, @h0 u uVar) {
        return (u) super.b((i) hVar, (h) uVar);
    }

    @Override // d.b.a.q.p.a0.j
    @h0
    public /* bridge */ /* synthetic */ u a(@g0 h hVar) {
        return (u) super.d(hVar);
    }

    @Override // d.b.a.q.p.a0.j
    public void a(@g0 j.a aVar) {
        this.f6518e = aVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public int c(@h0 u<?> uVar) {
        if (uVar == null) {
            return super.c(null);
        }
        return uVar.b();
    }

    @Override // d.b.a.q.p.a0.j
    @SuppressLint({"InlinedApi"})
    public void a(int i2) {
        if (i2 >= 40) {
            a();
        } else if (i2 >= 20 || i2 == 15) {
            a(b() / 2);
        }
    }
}
