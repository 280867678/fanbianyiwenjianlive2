package e.j.a.a.v0;

import android.content.Context;
import android.support.annotation.Nullable;
import e.j.a.a.v0.j;

/* compiled from: DefaultDataSourceFactory.java */
/* loaded from: classes.dex */
public final class p implements j.a {

    /* renamed from: a  reason: collision with root package name */
    public final Context f10790a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    public final a0 f10791b;

    /* renamed from: c  reason: collision with root package name */
    public final j.a f10792c;

    public p(Context context, @Nullable a0 a0Var, j.a aVar) {
        this.f10790a = context.getApplicationContext();
        this.f10791b = a0Var;
        this.f10792c = aVar;
    }

    @Override // e.j.a.a.v0.j.a
    public o a() {
        o oVar = new o(this.f10790a, this.f10792c.a());
        a0 a0Var = this.f10791b;
        if (a0Var != null) {
            oVar.a(a0Var);
        }
        return oVar;
    }
}
