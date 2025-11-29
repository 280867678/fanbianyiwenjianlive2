package tencent.p439nc;

import android.util.Log;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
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
import tencent.p562rb.OkHttpUtils;

/* renamed from: tencent.nc.b */
/* loaded from: classes.dex */
public class KSStreamFetcher implements DataFetcher<ByteBuffer> {

    /* renamed from: a */
    public final AbstractC2791i.AbstractC2792a f14782a;

    /* renamed from: b */
    public final String f14783b;

    /* renamed from: c */
    public InputStream f14784c;

    /* renamed from: d */
    public AbstractC2797k0 f14785d;

    /* renamed from: e */
    public volatile AbstractC2791i f14786e;

    /* compiled from: KSStreamFetcher.java */
    /* renamed from: tencent.nc.b$a */
    /* loaded from: classes.dex */
    public class C3432a implements AbstractC2795j {

        /* renamed from: a */
        public final /* synthetic */ DataFetcher.AbstractC2222a f14787a;

        public C3432a(DataFetcher.AbstractC2222a aVar) {
            this.f14787a = aVar;
        }

        @Override // tencent.p332jt.AbstractC2795j
        /* renamed from: c */
        public void mo36c(AbstractC2791i iVar, C2793i0 i0Var) {
            KSStreamFetcher.this.f14785d = i0Var.f12177g;
            try {
                if (i0Var.m7642q()) {
                    long s = KSStreamFetcher.this.f14785d.mo5349s();
                    KSStreamFetcher bVar = KSStreamFetcher.this;
                    bVar.f14784c = new ContentLengthInputStream(bVar.f14785d.m7632q(), s);
                } else if (Log.isLoggable("OkHttpFetcher", 3)) {
                    Log.d("OkHttpFetcher", "OkHttp got error response: " + i0Var.f12173c + ", " + i0Var.f12174d);
                }
                this.f14787a.mo6886d(ByteBuffer.wrap(OkHttpUtils.m3780o(OkHttpUtils.m3796F(KSStreamFetcher.this.f14784c))));
            } catch (Exception e) {
                this.f14787a.mo6887c(e);
            }
        }

        @Override // tencent.p332jt.AbstractC2795j
        /* renamed from: d */
        public void mo35d(AbstractC2791i iVar, IOException iOException) {
            if (Log.isLoggable("OkHttpFetcher", 3)) {
                Log.d("OkHttpFetcher", "OkHttp failed to obtain result", iOException);
            }
            this.f14787a.mo6887c(iOException);
        }
    }

    public KSStreamFetcher(AbstractC2791i.AbstractC2792a aVar, String str) {
        this.f14782a = aVar;
        this.f14783b = str;
    }

    @Override // tencent.p243h2.DataFetcher
    /* renamed from: a */
    public Class<ByteBuffer> mo102a() {
        return ByteBuffer.class;
    }

    @Override // tencent.p243h2.DataFetcher
    /* renamed from: b */
    public void mo101b() {
        try {
            InputStream inputStream = this.f14784c;
            if (inputStream != null) {
                inputStream.close();
            }
        } catch (IOException unused) {
        }
        AbstractC2797k0 k0Var = this.f14785d;
        if (k0Var != null) {
            k0Var.close();
        }
    }

    @Override // tencent.p243h2.DataFetcher
    public void cancel() {
        AbstractC2791i iVar = this.f14786e;
        if (iVar != null) {
            ((RealCall) iVar).f12091b.m6947b();
        }
    }

    @Override // tencent.p243h2.DataFetcher
    /* renamed from: e */
    public void mo100e(Priority gVar, DataFetcher.AbstractC2222a<? super ByteBuffer> aVar) {
        Request.C2780a aVar2 = new Request.C2780a();
        aVar2.m7657f(this.f14783b);
        this.f14786e = this.f14782a.mo7644a(aVar2.m7662a());
        ((RealCall) this.f14786e).m7668a(new C3432a(aVar));
    }

    @Override // tencent.p243h2.DataFetcher
    public DataSource getDataSource() {
        return DataSource.REMOTE;
    }
}
