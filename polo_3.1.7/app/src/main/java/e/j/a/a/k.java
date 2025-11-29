package e.j.a.a;

import android.content.Context;
import android.os.Looper;
import android.support.annotation.Nullable;
import e.j.a.a.h0.a;
import e.j.a.a.k0.j;
import e.j.a.a.k0.n;
import e.j.a.a.t0.h;
import e.j.a.a.v0.e;
import e.j.a.a.v0.n;

/* compiled from: ExoPlayerFactory.java */
/* loaded from: classes.dex */
public final class k {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    public static e f9111a;

    public static f0 a(Context context, d0 d0Var, h hVar, p pVar, @Nullable j<n> jVar, Looper looper) {
        return a(context, d0Var, hVar, pVar, jVar, new a.C0089a(), looper);
    }

    public static f0 a(Context context, d0 d0Var, h hVar, p pVar, @Nullable j<n> jVar, a.C0089a aVar, Looper looper) {
        return a(context, d0Var, hVar, pVar, jVar, a(), aVar, looper);
    }

    public static f0 a(Context context, d0 d0Var, h hVar, p pVar, @Nullable j<n> jVar, e eVar, a.C0089a aVar, Looper looper) {
        return new f0(context, d0Var, hVar, pVar, jVar, eVar, aVar, looper);
    }

    public static synchronized e a() {
        e eVar;
        synchronized (k.class) {
            if (f9111a == null) {
                f9111a = new n.b().a();
            }
            eVar = f9111a;
        }
        return eVar;
    }
}
