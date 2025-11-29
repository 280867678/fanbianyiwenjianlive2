package tencent.p712w6;

import android.content.Context;
import com.google.android.exoplayer2.upstream.DefaultHttpDataSource;
import tencent.p712w6.AbstractC6127k;

/* renamed from: tencent.w6.q */
/* loaded from: classes.dex */
public final class DefaultDataSourceFactory implements AbstractC6127k.AbstractC6128a {

    /* renamed from: a */
    public final Context f23538a;

    /* renamed from: b */
    public final TransferListener f23539b;

    /* renamed from: c */
    public final AbstractC6127k.AbstractC6128a f23540c;

    public DefaultDataSourceFactory(Context context, String str, TransferListener d0Var) {
        DefaultHttpDataSource.Factory userAgent = new DefaultHttpDataSource.Factory().setUserAgent(str);
        this.f23538a = context.getApplicationContext();
        this.f23539b = null;
        this.f23540c = userAgent;
    }

    @Override // tencent.p712w6.AbstractC6127k.AbstractC6128a
    public AbstractC6127k createDataSource() {
        DefaultDataSource pVar = new DefaultDataSource(this.f23538a, this.f23540c.createDataSource());
        TransferListener d0Var = this.f23539b;
        if (d0Var != null) {
            pVar.mo223m(d0Var);
        }
        return pVar;
    }

    public DefaultDataSourceFactory(Context context, AbstractC6127k.AbstractC6128a aVar) {
        this.f23538a = context.getApplicationContext();
        this.f23539b = null;
        this.f23540c = aVar;
    }

    public DefaultDataSourceFactory(Context context, TransferListener d0Var, AbstractC6127k.AbstractC6128a aVar) {
        this.f23538a = context.getApplicationContext();
        this.f23539b = d0Var;
        this.f23540c = aVar;
    }
}
