package e.j.a.a.v0;

import android.support.annotation.Nullable;
import e.j.a.a.w0.i0;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: BaseDataSource.java */
/* loaded from: classes.dex */
public abstract class f implements j {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f10737a;

    /* renamed from: b  reason: collision with root package name */
    public final ArrayList<a0> f10738b = new ArrayList<>(1);

    /* renamed from: c  reason: collision with root package name */
    public int f10739c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    public l f10740d;

    public f(boolean z) {
        this.f10737a = z;
    }

    @Override // e.j.a.a.v0.j
    public /* synthetic */ Map<String, List<String>> a() {
        return i.a(this);
    }

    @Override // e.j.a.a.v0.j
    public final void a(a0 a0Var) {
        if (!this.f10738b.contains(a0Var)) {
            this.f10738b.add(a0Var);
            this.f10739c++;
        }
    }

    public final void b(l lVar) {
        for (int i2 = 0; i2 < this.f10739c; i2++) {
            this.f10738b.get(i2).c(this, lVar, this.f10737a);
        }
    }

    public final void c(l lVar) {
        this.f10740d = lVar;
        for (int i2 = 0; i2 < this.f10739c; i2++) {
            this.f10738b.get(i2).b(this, lVar, this.f10737a);
        }
    }

    public final void a(int i2) {
        l lVar = this.f10740d;
        i0.a(lVar);
        l lVar2 = lVar;
        for (int i3 = 0; i3 < this.f10739c; i3++) {
            this.f10738b.get(i3).a(this, lVar2, this.f10737a, i2);
        }
    }

    public final void c() {
        l lVar = this.f10740d;
        i0.a(lVar);
        l lVar2 = lVar;
        for (int i2 = 0; i2 < this.f10739c; i2++) {
            this.f10738b.get(i2).a(this, lVar2, this.f10737a);
        }
        this.f10740d = null;
    }
}
