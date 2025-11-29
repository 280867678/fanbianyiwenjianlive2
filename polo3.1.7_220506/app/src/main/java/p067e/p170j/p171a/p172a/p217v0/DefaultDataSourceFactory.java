package p067e.p170j.p171a.p172a.p217v0;

import android.content.Context;
import android.support.annotation.Nullable;
import p067e.p170j.p171a.p172a.p217v0.AbstractC4625j;

/* renamed from: e.j.a.a.v0.p */
/* loaded from: classes.dex */
public final class DefaultDataSourceFactory implements AbstractC4625j.AbstractC4626a {

    /* renamed from: a */
    public final Context f16341a;
    @Nullable

    /* renamed from: b */
    public final AbstractC4617a0 f16342b;

    /* renamed from: c */
    public final AbstractC4625j.AbstractC4626a f16343c;

    public DefaultDataSourceFactory(Context context, @Nullable AbstractC4617a0 a0Var, AbstractC4625j.AbstractC4626a aVar) {
        this.f16341a = context.getApplicationContext();
        this.f16342b = a0Var;
        this.f16343c = aVar;
    }

    @Override // p067e.p170j.p171a.p172a.p217v0.AbstractC4625j.AbstractC4626a
    /* renamed from: a */
    public DefaultDataSource mo6417a() {
        DefaultDataSource oVar = new DefaultDataSource(this.f16341a, this.f16343c.mo6417a());
        AbstractC4617a0 a0Var = this.f16342b;
        if (a0Var != null) {
            oVar.mo6399a(a0Var);
        }
        return oVar;
    }
}
