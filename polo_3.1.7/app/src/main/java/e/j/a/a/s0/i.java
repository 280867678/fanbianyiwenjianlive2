package e.j.a.a.s0;

import android.support.v7.widget.RecyclerView;
import e.j.a.a.j0.f;
import java.util.List;

/* compiled from: SubtitleOutputBuffer.java */
/* loaded from: classes.dex */
public abstract class i extends f implements e {

    /* renamed from: e  reason: collision with root package name */
    public e f10394e;

    /* renamed from: f  reason: collision with root package name */
    public long f10395f;

    public void a(long j, e eVar, long j2) {
        this.f9099c = j;
        this.f10394e = eVar;
        if (j2 == RecyclerView.FOREVER_NS) {
            j2 = this.f9099c;
        }
        this.f10395f = j2;
    }

    @Override // e.j.a.a.s0.e
    public List<b> b(long j) {
        return this.f10394e.b(j - this.f10395f);
    }

    @Override // e.j.a.a.j0.a
    public void b() {
        super.b();
        this.f10394e = null;
    }

    @Override // e.j.a.a.s0.e
    public int a() {
        return this.f10394e.a();
    }

    @Override // e.j.a.a.s0.e
    public long a(int i2) {
        return this.f10394e.a(i2) + this.f10395f;
    }

    @Override // e.j.a.a.s0.e
    public int a(long j) {
        return this.f10394e.a(j - this.f10395f);
    }
}
