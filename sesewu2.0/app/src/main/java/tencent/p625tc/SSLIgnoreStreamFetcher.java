package tencent.p625tc;

import android.util.Log;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import tencent.p085c2.Priority;
import tencent.p118d3.ContentLengthInputStream;
import tencent.p212g2.DataSource;
import tencent.p243h2.DataFetcher;
import tencent.p332jt.AbstractC2791i;
import tencent.p332jt.AbstractC2795j;
import tencent.p332jt.AbstractC2797k0;
import tencent.p332jt.C2793i0;
import tencent.p332jt.RealCall;
import tencent.p332jt.Request;
import tencent.p429n2.GlideUrl;
import tencent.p583s1.outline;

/* renamed from: tencent.tc.b */
/* loaded from: classes.dex */
public class SSLIgnoreStreamFetcher implements DataFetcher<InputStream> {

    /* renamed from: a */
    public final AbstractC2791i.AbstractC2792a f20604a;

    /* renamed from: b */
    public final GlideUrl f20605b;

    /* renamed from: c */
    public InputStream f20606c;

    /* renamed from: d */
    public AbstractC2797k0 f20607d;

    /* renamed from: e */
    public volatile AbstractC2791i f20608e;

    /* compiled from: SSLIgnoreStreamFetcher.java */
    /* renamed from: tencent.tc.b$a */
    /* loaded from: classes.dex */
    public class C5444a implements AbstractC2795j {

        /* renamed from: a */
        public final /* synthetic */ DataFetcher.AbstractC2222a f20609a;

        public C5444a(DataFetcher.AbstractC2222a aVar) {
            this.f20609a = aVar;
        }

        @Override // tencent.p332jt.AbstractC2795j
        /* renamed from: c */
        public void mo36c(AbstractC2791i iVar, C2793i0 i0Var) {
            SSLIgnoreStreamFetcher.this.f20607d = i0Var.f12177g;
            if (i0Var.m7642q()) {
                long s = SSLIgnoreStreamFetcher.this.f20607d.mo5349s();
                SSLIgnoreStreamFetcher bVar = SSLIgnoreStreamFetcher.this;
                bVar.f20606c = new ContentLengthInputStream(bVar.f20607d.m7632q(), s);
            } else if (Log.isLoggable("OkHttpFetcher", 3)) {
                StringBuilder T = outline.m3646T("OkHttp got error response: ");
                T.append(i0Var.f12173c);
                T.append(", ");
                T.append(i0Var.f12174d);
                Log.d("OkHttpFetcher", T.toString());
            }
            this.f20609a.mo6886d(SSLIgnoreStreamFetcher.this.f20606c);
        }

        @Override // tencent.p332jt.AbstractC2795j
        /* renamed from: d */
        public void mo35d(AbstractC2791i iVar, IOException iOException) {
            if (Log.isLoggable("OkHttpFetcher", 3)) {
                Log.d("OkHttpFetcher", "OkHttp failed to obtain result", iOException);
            }
            this.f20609a.mo6887c(iOException);
        }
    }

    public SSLIgnoreStreamFetcher(AbstractC2791i.AbstractC2792a aVar, GlideUrl gVar) {
        this.f20604a = aVar;
        this.f20605b = gVar;
    }

    @Override // tencent.p243h2.DataFetcher
    /* renamed from: a */
    public Class<InputStream> mo102a() {
        return InputStream.class;
    }

    @Override // tencent.p243h2.DataFetcher
    /* renamed from: b */
    public void mo101b() {
        try {
            InputStream inputStream = this.f20606c;
            if (inputStream != null) {
                inputStream.close();
            }
        } catch (IOException unused) {
        }
        AbstractC2797k0 k0Var = this.f20607d;
        if (k0Var != null) {
            k0Var.close();
        }
    }

    @Override // tencent.p243h2.DataFetcher
    public void cancel() {
        AbstractC2791i iVar = this.f20608e;
        if (iVar != null) {
            ((RealCall) iVar).f12091b.m6947b();
        }
    }

    @Override // tencent.p243h2.DataFetcher
    /* renamed from: e */
    public void mo100e(Priority gVar, DataFetcher.AbstractC2222a<? super InputStream> aVar) {
        Request.C2780a aVar2 = new Request.C2780a();
        aVar2.m7657f(this.f20605b.m6894e());
        for (Map.Entry<String, String> entry : this.f20605b.m6895d().entrySet()) {
            aVar2.f12106c.m7598a(entry.getKey(), entry.getValue());
        }
        this.f20608e = this.f20604a.mo7644a(aVar2.m7662a());
        ((RealCall) this.f20608e).m7668a(new C5444a(aVar));
    }

    @Override // tencent.p243h2.DataFetcher
    public DataSource getDataSource() {
        return DataSource.REMOTE;
    }
}
