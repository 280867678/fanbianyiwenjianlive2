package tencent.p563rc;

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

/* renamed from: tencent.rc.b */
/* loaded from: classes.dex */
public class MeiMengStreamFetcher implements DataFetcher<ByteBuffer> {

    /* renamed from: a */
    public final AbstractC2791i.AbstractC2792a f19859a;

    /* renamed from: b */
    public final String f19860b;

    /* renamed from: c */
    public InputStream f19861c;

    /* renamed from: d */
    public AbstractC2797k0 f19862d;

    /* renamed from: e */
    public volatile AbstractC2791i f19863e;

    /* compiled from: MeiMengStreamFetcher.java */
    /* renamed from: tencent.rc.b$a */
    /* loaded from: classes.dex */
    public class C5148a implements AbstractC2795j {

        /* renamed from: a */
        public final /* synthetic */ DataFetcher.AbstractC2222a f19864a;

        public C5148a(DataFetcher.AbstractC2222a aVar) {
            this.f19864a = aVar;
        }

        @Override // tencent.p332jt.AbstractC2795j
        /* renamed from: c */
        public void mo36c(AbstractC2791i iVar, C2793i0 i0Var) {
            byte[] bArr;
            MeiMengStreamFetcher.this.f19862d = i0Var.f12177g;
            try {
                if (i0Var.m7642q()) {
                    long s = MeiMengStreamFetcher.this.f19862d.mo5349s();
                    MeiMengStreamFetcher bVar = MeiMengStreamFetcher.this;
                    bVar.f19861c = new ContentLengthInputStream(bVar.f19862d.m7632q(), s);
                } else if (Log.isLoggable("OkHttpFetcher", 3)) {
                    Log.d("OkHttpFetcher", "OkHttp got error response: " + i0Var.f12173c + ", " + i0Var.f12174d);
                }
                byte[] F = OkHttpUtils.m3796F(MeiMengStreamFetcher.this.f19861c);
                try {
                    bArr = new byte[F.length];
                    byte[] bytes = "s48d5155xxx@2xx222".getBytes("UTF-8");
                    int length = F.length;
                    for (int i = 0; i < length; i++) {
                        bArr[i] = (byte) (bytes[i % bytes.length] ^ F[i]);
                    }
                } catch (Exception e) {
                    e.getMessage();
                    bArr = null;
                }
                this.f19864a.mo6886d(ByteBuffer.wrap(bArr));
            } catch (Exception e2) {
                this.f19864a.mo6887c(e2);
            }
        }

        @Override // tencent.p332jt.AbstractC2795j
        /* renamed from: d */
        public void mo35d(AbstractC2791i iVar, IOException iOException) {
            if (Log.isLoggable("OkHttpFetcher", 3)) {
                Log.d("OkHttpFetcher", "OkHttp failed to obtain result", iOException);
            }
            this.f19864a.mo6887c(iOException);
        }
    }

    public MeiMengStreamFetcher(AbstractC2791i.AbstractC2792a aVar, String str) {
        this.f19859a = aVar;
        this.f19860b = str;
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
            InputStream inputStream = this.f19861c;
            if (inputStream != null) {
                inputStream.close();
            }
        } catch (IOException unused) {
        }
        AbstractC2797k0 k0Var = this.f19862d;
        if (k0Var != null) {
            k0Var.close();
        }
    }

    @Override // tencent.p243h2.DataFetcher
    public void cancel() {
        AbstractC2791i iVar = this.f19863e;
        if (iVar != null) {
            ((RealCall) iVar).f12091b.m6947b();
        }
    }

    @Override // tencent.p243h2.DataFetcher
    /* renamed from: e */
    public void mo100e(Priority gVar, DataFetcher.AbstractC2222a<? super ByteBuffer> aVar) {
        Request.C2780a aVar2 = new Request.C2780a();
        aVar2.m7657f(this.f19860b);
        this.f19863e = this.f19859a.mo7644a(aVar2.m7662a());
        ((RealCall) this.f19863e).m7668a(new C5148a(aVar));
    }

    @Override // tencent.p243h2.DataFetcher
    public DataSource getDataSource() {
        return DataSource.REMOTE;
    }
}
