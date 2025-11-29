package tencent.p712w6;

import android.net.Uri;
import com.google.android.exoplayer2.upstream.DataSourceInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Collections;
import java.util.Map;
import java.util.Objects;
import tencent.p681v6.C5817h0;
import tencent.p712w6.Loader;
import tencent.p774y6.C6958m0;
import tencent.p804z5.LoadEventInfo;

/* renamed from: tencent.w6.z */
/* loaded from: classes.dex */
public final class ParsingLoadable<T> implements Loader.AbstractC6146e {

    /* renamed from: a */
    public final long f23569a = LoadEventInfo.m221a();

    /* renamed from: b */
    public final DataSpec f23570b;

    /* renamed from: c */
    public final int f23571c;

    /* renamed from: d */
    public final StatsDataSource f23572d;

    /* renamed from: e */
    public final AbstractC6151a<? extends T> f23573e;

    /* renamed from: f */
    public volatile T f23574f;

    /* compiled from: ParsingLoadable.java */
    /* renamed from: tencent.w6.z$a */
    /* loaded from: classes.dex */
    public interface AbstractC6151a<T> {
        /* renamed from: a */
        T mo752a(Uri uri, InputStream inputStream);
    }

    public ParsingLoadable(AbstractC6127k kVar, Uri uri, int i, AbstractC6151a<? extends T> aVar) {
        Map emptyMap = Collections.emptyMap();
        C5817h0.m2416w(uri, "The uri must be set.");
        DataSpec mVar = new DataSpec(uri, 0L, 1, null, emptyMap, 0L, -1L, null, 1, null);
        this.f23572d = new StatsDataSource(kVar);
        this.f23570b = mVar;
        this.f23571c = i;
        this.f23573e = aVar;
    }

    @Override // tencent.p712w6.Loader.AbstractC6146e
    /* renamed from: a */
    public final void mo321a() {
        this.f23572d.f23432b = 0L;
        DataSourceInputStream dataSourceInputStream = new DataSourceInputStream(this.f23572d, this.f23570b);
        try {
            dataSourceInputStream.open();
            Uri n = this.f23572d.mo222n();
            Objects.requireNonNull(n);
            this.f23574f = this.f23573e.mo752a(n, dataSourceInputStream);
        } finally {
            int i = C6958m0.f26345a;
            try {
                dataSourceInputStream.close();
            } catch (IOException unused) {
            }
        }
    }

    @Override // tencent.p712w6.Loader.AbstractC6146e
    /* renamed from: b */
    public final void mo320b() {
    }
}
