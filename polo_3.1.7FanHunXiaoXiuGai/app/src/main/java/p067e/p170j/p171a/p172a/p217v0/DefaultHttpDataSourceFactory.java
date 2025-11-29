package p067e.p170j.p171a.p172a.p217v0;

import android.support.annotation.Nullable;
import com.google.android.exoplayer2.upstream.HttpDataSource;

/* renamed from: e.j.a.a.v0.r */
/* loaded from: classes.dex */
public final class DefaultHttpDataSourceFactory extends HttpDataSource.AbstractC1506a {

    /* renamed from: b */
    public final String f16361b;
    @Nullable

    /* renamed from: c */
    public final AbstractC4617a0 f16362c;

    /* renamed from: d */
    public final int f16363d;

    /* renamed from: e */
    public final int f16364e;

    /* renamed from: f */
    public final boolean f16365f;

    public DefaultHttpDataSourceFactory(String str, @Nullable AbstractC4617a0 a0Var) {
        this(str, a0Var, 8000, 8000, false);
    }

    public DefaultHttpDataSourceFactory(String str, @Nullable AbstractC4617a0 a0Var, int i, int i2, boolean z) {
        this.f16361b = str;
        this.f16362c = a0Var;
        this.f16363d = i;
        this.f16364e = i2;
        this.f16365f = z;
    }

    @Override // com.google.android.exoplayer2.upstream.HttpDataSource.AbstractC1506a
    /* renamed from: a */
    public DefaultHttpDataSource mo6418a(HttpDataSource.C1508c cVar) {
        DefaultHttpDataSource qVar = new DefaultHttpDataSource(this.f16361b, null, this.f16363d, this.f16364e, this.f16365f, cVar);
        AbstractC4617a0 a0Var = this.f16362c;
        if (a0Var != null) {
            qVar.mo6399a(a0Var);
        }
        return qVar;
    }
}
