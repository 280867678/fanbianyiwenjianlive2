package tencent.p033ad;

import android.util.Base64;
import android.util.Log;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import tencent.p085c2.Priority;
import tencent.p127dc.C1515a1;
import tencent.p212g2.DataSource;
import tencent.p243h2.DataFetcher;
import tencent.p332jt.AbstractC2791i;
import tencent.p332jt.AbstractC2795j;
import tencent.p332jt.C2793i0;
import tencent.p332jt.RealCall;
import tencent.p332jt.Request;
import tencent.p421mp.YouShouDecryptUtil;

/* renamed from: tencent.ad.b */
/* loaded from: classes.dex */
public class YouShouStreamFetcher implements DataFetcher<ByteBuffer> {

    /* renamed from: a */
    public final AbstractC2791i.AbstractC2792a f5464a;

    /* renamed from: b */
    public final String f5465b;

    /* renamed from: c */
    public volatile AbstractC2791i f5466c;

    /* compiled from: YouShouStreamFetcher.java */
    /* renamed from: tencent.ad.b$a */
    /* loaded from: classes.dex */
    public class C0871a implements AbstractC2795j {

        /* renamed from: a */
        public final /* synthetic */ DataFetcher.AbstractC2222a f5467a;

        public C0871a(YouShouStreamFetcher bVar, DataFetcher.AbstractC2222a aVar) {
            this.f5467a = aVar;
        }

        @Override // tencent.p332jt.AbstractC2795j
        /* renamed from: c */
        public void mo36c(AbstractC2791i iVar, C2793i0 i0Var) {
            String W = i0Var.f12177g.m7634W();
            try {
                Charset charset = YouShouDecryptUtil.f13953a;
                String a = YouShouDecryptUtil.m6997a(C1515a1.f7521d, C1515a1.f7522e, W.substring(0, 1344));
                this.f5467a.mo6886d(ByteBuffer.wrap(Base64.decode((a + W.substring(1344)).getBytes(), 2)));
            } catch (Exception e) {
                this.f5467a.mo6887c(e);
            }
        }

        @Override // tencent.p332jt.AbstractC2795j
        /* renamed from: d */
        public void mo35d(AbstractC2791i iVar, IOException iOException) {
            if (Log.isLoggable("OkHttpFetcher", 3)) {
                Log.d("OkHttpFetcher", "OkHttp failed to obtain result", iOException);
            }
            this.f5467a.mo6887c(iOException);
        }
    }

    public YouShouStreamFetcher(AbstractC2791i.AbstractC2792a aVar, String str) {
        this.f5464a = aVar;
        this.f5465b = str;
    }

    @Override // tencent.p243h2.DataFetcher
    /* renamed from: a */
    public Class<ByteBuffer> mo102a() {
        return ByteBuffer.class;
    }

    @Override // tencent.p243h2.DataFetcher
    /* renamed from: b */
    public void mo101b() {
    }

    @Override // tencent.p243h2.DataFetcher
    public void cancel() {
        AbstractC2791i iVar = this.f5466c;
        if (iVar != null) {
            ((RealCall) iVar).f12091b.m6947b();
        }
    }

    @Override // tencent.p243h2.DataFetcher
    /* renamed from: e */
    public void mo100e(Priority gVar, DataFetcher.AbstractC2222a<? super ByteBuffer> aVar) {
        Request.C2780a aVar2 = new Request.C2780a();
        aVar2.m7657f(this.f5465b);
        this.f5466c = this.f5464a.mo7644a(aVar2.m7662a());
        ((RealCall) this.f5466c).m7668a(new C0871a(this, aVar));
    }

    @Override // tencent.p243h2.DataFetcher
    public DataSource getDataSource() {
        return DataSource.REMOTE;
    }
}
