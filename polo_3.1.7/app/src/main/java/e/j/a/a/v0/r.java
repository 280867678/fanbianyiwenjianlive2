package e.j.a.a.v0;

import android.support.annotation.Nullable;
import com.google.android.exoplayer2.upstream.HttpDataSource;

/* compiled from: DefaultHttpDataSourceFactory.java */
/* loaded from: classes.dex */
public final class r extends HttpDataSource.a {

    /* renamed from: b  reason: collision with root package name */
    public final String f10798b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    public final a0 f10799c;

    /* renamed from: d  reason: collision with root package name */
    public final int f10800d;

    /* renamed from: e  reason: collision with root package name */
    public final int f10801e;

    /* renamed from: f  reason: collision with root package name */
    public final boolean f10802f;

    public r(String str, @Nullable a0 a0Var) {
        this(str, a0Var, 8000, 8000, false);
    }

    public r(String str, @Nullable a0 a0Var, int i2, int i3, boolean z) {
        this.f10798b = str;
        this.f10799c = a0Var;
        this.f10800d = i2;
        this.f10801e = i3;
        this.f10802f = z;
    }

    @Override // com.google.android.exoplayer2.upstream.HttpDataSource.a
    public q a(HttpDataSource.c cVar) {
        q qVar = new q(this.f10798b, null, this.f10800d, this.f10801e, this.f10802f, cVar);
        a0 a0Var = this.f10799c;
        if (a0Var != null) {
            qVar.a(a0Var);
        }
        return qVar;
    }
}
