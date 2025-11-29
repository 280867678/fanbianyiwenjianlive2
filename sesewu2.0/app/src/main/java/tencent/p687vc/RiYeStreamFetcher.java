package tencent.p687vc;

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

/* renamed from: tencent.vc.b */
/* loaded from: classes.dex */
public class RiYeStreamFetcher implements DataFetcher<ByteBuffer> {

    /* renamed from: a */
    public final AbstractC2791i.AbstractC2792a f22566a;

    /* renamed from: b */
    public final String f22567b;

    /* renamed from: c */
    public InputStream f22568c;

    /* renamed from: d */
    public AbstractC2797k0 f22569d;

    /* renamed from: e */
    public volatile AbstractC2791i f22570e;

    /* compiled from: RiYeStreamFetcher.java */
    /* renamed from: tencent.vc.b$a */
    /* loaded from: classes.dex */
    public class C5856a implements AbstractC2795j {

        /* renamed from: a */
        public final /* synthetic */ DataFetcher.AbstractC2222a f22571a;

        public C5856a(DataFetcher.AbstractC2222a aVar) {
            this.f22571a = aVar;
        }

        @Override // tencent.p332jt.AbstractC2795j
        /* renamed from: c */
        public void mo36c(AbstractC2791i iVar, C2793i0 i0Var) {
            RiYeStreamFetcher.this.f22569d = i0Var.f12177g;
            try {
                if (i0Var.m7642q()) {
                    long s = RiYeStreamFetcher.this.f22569d.mo5349s();
                    RiYeStreamFetcher bVar = RiYeStreamFetcher.this;
                    bVar.f22568c = new ContentLengthInputStream(bVar.f22569d.m7632q(), s);
                } else if (Log.isLoggable("OkHttpFetcher", 3)) {
                    Log.d("OkHttpFetcher", "OkHttp got error response: " + i0Var.f12173c + ", " + i0Var.f12174d);
                }
                byte[] F = OkHttpUtils.m3796F(RiYeStreamFetcher.this.f22568c);
                byte[] bArr = new byte[F.length];
                for (int i = 0; i < F.length; i++) {
                    bArr[i] = (byte) (F[i] ^ ((byte) "s48d5155xxx@2xx222".charAt(i % 18)));
                }
                this.f22571a.mo6886d(ByteBuffer.wrap(bArr));
            } catch (Exception e) {
                this.f22571a.mo6887c(e);
            }
        }

        @Override // tencent.p332jt.AbstractC2795j
        /* renamed from: d */
        public void mo35d(AbstractC2791i iVar, IOException iOException) {
            if (Log.isLoggable("OkHttpFetcher", 3)) {
                Log.d("OkHttpFetcher", "OkHttp failed to obtain result", iOException);
            }
            this.f22571a.mo6887c(iOException);
        }
    }

    public RiYeStreamFetcher(AbstractC2791i.AbstractC2792a aVar, String str) {
        this.f22566a = aVar;
        this.f22567b = str;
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
            InputStream inputStream = this.f22568c;
            if (inputStream != null) {
                inputStream.close();
            }
        } catch (IOException unused) {
        }
        AbstractC2797k0 k0Var = this.f22569d;
        if (k0Var != null) {
            k0Var.close();
        }
    }

    @Override // tencent.p243h2.DataFetcher
    public void cancel() {
        AbstractC2791i iVar = this.f22570e;
        if (iVar != null) {
            ((RealCall) iVar).f12091b.m6947b();
        }
    }

    @Override // tencent.p243h2.DataFetcher
    /* renamed from: e */
    public void mo100e(Priority gVar, DataFetcher.AbstractC2222a<? super ByteBuffer> aVar) {
        Request.C2780a aVar2 = new Request.C2780a();
        aVar2.m7657f(this.f22567b);
        this.f22570e = this.f22566a.mo7644a(aVar2.m7662a());
        ((RealCall) this.f22570e).m7668a(new C5856a(aVar));
    }

    @Override // tencent.p243h2.DataFetcher
    public DataSource getDataSource() {
        return DataSource.REMOTE;
    }
}
