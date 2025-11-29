package tencent.p532qc;

import android.util.Log;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import tencent.p085c2.Priority;
import tencent.p118d3.ContentLengthInputStream;
import tencent.p127dc.C1553s;
import tencent.p212g2.DataSource;
import tencent.p243h2.DataFetcher;
import tencent.p332jt.AbstractC2791i;
import tencent.p332jt.AbstractC2795j;
import tencent.p332jt.AbstractC2797k0;
import tencent.p332jt.C2793i0;
import tencent.p332jt.RealCall;
import tencent.p332jt.Request;
import tencent.p562rb.OkHttpUtils;

/* renamed from: tencent.qc.b */
/* loaded from: classes.dex */
public class MDStreamFetcher implements DataFetcher<ByteBuffer> {

    /* renamed from: a */
    public final AbstractC2791i.AbstractC2792a f18108a;

    /* renamed from: b */
    public final String f18109b;

    /* renamed from: c */
    public InputStream f18110c;

    /* renamed from: d */
    public AbstractC2797k0 f18111d;

    /* renamed from: e */
    public volatile AbstractC2791i f18112e;

    /* compiled from: MDStreamFetcher.java */
    /* renamed from: tencent.qc.b$a */
    /* loaded from: classes.dex */
    public class C4592a implements AbstractC2795j {

        /* renamed from: a */
        public final /* synthetic */ DataFetcher.AbstractC2222a f18113a;

        public C4592a(DataFetcher.AbstractC2222a aVar) {
            this.f18113a = aVar;
        }

        @Override // tencent.p332jt.AbstractC2795j
        /* renamed from: c */
        public void mo36c(AbstractC2791i iVar, C2793i0 i0Var) {
            MDStreamFetcher.this.f18111d = i0Var.f12177g;
            try {
                if (i0Var.m7642q()) {
                    long s = MDStreamFetcher.this.f18111d.mo5349s();
                    MDStreamFetcher bVar = MDStreamFetcher.this;
                    bVar.f18110c = new ContentLengthInputStream(bVar.f18111d.m7632q(), s);
                } else if (Log.isLoggable("OkHttpFetcher", 3)) {
                    Log.d("OkHttpFetcher", "OkHttp got error response: " + i0Var.f12173c + ", " + i0Var.f12174d);
                }
                byte[] F = OkHttpUtils.m3796F(MDStreamFetcher.this.f18110c);
                byte[] bytes = C1553s.f7707b.getBytes();
                if (!(F == null || F.length == 0 || bytes == null || bytes.length == 0)) {
                    int i = 0;
                    for (int i2 = 0; i2 < F.length; i2++) {
                        F[i2] = (byte) (F[i2] ^ bytes[i]);
                        i++;
                        if (i == bytes.length) {
                            i = 0;
                        }
                    }
                }
                this.f18113a.mo6886d(ByteBuffer.wrap(F));
            } catch (Exception e) {
                this.f18113a.mo6887c(e);
            }
        }

        @Override // tencent.p332jt.AbstractC2795j
        /* renamed from: d */
        public void mo35d(AbstractC2791i iVar, IOException iOException) {
            if (Log.isLoggable("OkHttpFetcher", 3)) {
                Log.d("OkHttpFetcher", "OkHttp failed to obtain result", iOException);
            }
            this.f18113a.mo6887c(iOException);
        }
    }

    public MDStreamFetcher(AbstractC2791i.AbstractC2792a aVar, String str) {
        this.f18108a = aVar;
        this.f18109b = str;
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
            InputStream inputStream = this.f18110c;
            if (inputStream != null) {
                inputStream.close();
            }
        } catch (IOException unused) {
        }
        AbstractC2797k0 k0Var = this.f18111d;
        if (k0Var != null) {
            k0Var.close();
        }
    }

    @Override // tencent.p243h2.DataFetcher
    public void cancel() {
        AbstractC2791i iVar = this.f18112e;
        if (iVar != null) {
            ((RealCall) iVar).f12091b.m6947b();
        }
    }

    @Override // tencent.p243h2.DataFetcher
    /* renamed from: e */
    public void mo100e(Priority gVar, DataFetcher.AbstractC2222a<? super ByteBuffer> aVar) {
        Request.C2780a aVar2 = new Request.C2780a();
        aVar2.m7657f(this.f18109b);
        this.f18112e = this.f18108a.mo7644a(aVar2.m7662a());
        ((RealCall) this.f18112e).m7668a(new C4592a(aVar));
    }

    @Override // tencent.p243h2.DataFetcher
    public DataSource getDataSource() {
        return DataSource.REMOTE;
    }
}
