package e.j.a.a.r0;

import android.os.Handler;
import android.support.annotation.Nullable;
import e.j.a.a.g0;
import e.j.a.a.j;
import e.j.a.a.r0.a0;
import e.j.a.a.r0.z;
import e.j.a.a.w0.e;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: BaseMediaSource.java */
/* loaded from: classes.dex */
public abstract class n implements z {

    /* renamed from: b  reason: collision with root package name */
    public final ArrayList<z.b> f10297b = new ArrayList<>(1);

    /* renamed from: c  reason: collision with root package name */
    public final a0.a f10298c = new a0.a();
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    public j f10299d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    public g0 f10300e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    public Object f10301f;

    public final void a(g0 g0Var, @Nullable Object obj) {
        this.f10300e = g0Var;
        this.f10301f = obj;
        Iterator<z.b> it = this.f10297b.iterator();
        while (it.hasNext()) {
            it.next().a(this, g0Var, obj);
        }
    }

    public abstract void a(j jVar, boolean z, @Nullable e.j.a.a.v0.a0 a0Var);

    public abstract void b();

    public final a0.a a(@Nullable z.a aVar) {
        return this.f10298c.a(0, aVar, 0L);
    }

    public final a0.a a(z.a aVar, long j) {
        e.a(aVar != null);
        return this.f10298c.a(0, aVar, j);
    }

    public final a0.a a(int i2, @Nullable z.a aVar, long j) {
        return this.f10298c.a(i2, aVar, j);
    }

    @Override // e.j.a.a.r0.z
    public final void a(Handler handler, a0 a0Var) {
        this.f10298c.a(handler, a0Var);
    }

    @Override // e.j.a.a.r0.z
    public final void a(a0 a0Var) {
        this.f10298c.a(a0Var);
    }

    @Override // e.j.a.a.r0.z
    public final void a(j jVar, boolean z, z.b bVar, @Nullable e.j.a.a.v0.a0 a0Var) {
        j jVar2 = this.f10299d;
        e.a(jVar2 == null || jVar2 == jVar);
        this.f10297b.add(bVar);
        if (this.f10299d == null) {
            this.f10299d = jVar;
            a(jVar, z, a0Var);
            return;
        }
        g0 g0Var = this.f10300e;
        if (g0Var != null) {
            bVar.a(this, g0Var, this.f10301f);
        }
    }

    @Override // e.j.a.a.r0.z
    public final void a(z.b bVar) {
        this.f10297b.remove(bVar);
        if (this.f10297b.isEmpty()) {
            this.f10299d = null;
            this.f10300e = null;
            this.f10301f = null;
            b();
        }
    }
}
