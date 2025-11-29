package tencent.p284ic;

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

/* renamed from: tencent.ic.b */
/* loaded from: classes.dex */
public class BangbangTangStreamFetcher implements DataFetcher<ByteBuffer> {

    /* renamed from: a */
    public final AbstractC2791i.AbstractC2792a f10811a;

    /* renamed from: b */
    public final String f10812b;

    /* renamed from: c */
    public InputStream f10813c;

    /* renamed from: d */
    public AbstractC2797k0 f10814d;

    /* renamed from: e */
    public volatile AbstractC2791i f10815e;

    /* compiled from: BangbangTangStreamFetcher.java */
    /* renamed from: tencent.ic.b$a */
    /* loaded from: classes.dex */
    public class C2390a implements AbstractC2795j {

        /* renamed from: a */
        public final /* synthetic */ DataFetcher.AbstractC2222a f10816a;

        public C2390a(DataFetcher.AbstractC2222a aVar) {
            this.f10816a = aVar;
        }

        @Override // tencent.p332jt.AbstractC2795j
        /* renamed from: c */
        public void mo36c(AbstractC2791i iVar, C2793i0 i0Var) {
            BangbangTangStreamFetcher.this.f10814d = i0Var.f12177g;
            try {
                if (i0Var.m7642q()) {
                    long s = BangbangTangStreamFetcher.this.f10814d.mo5349s();
                    BangbangTangStreamFetcher bVar = BangbangTangStreamFetcher.this;
                    bVar.f10813c = new ContentLengthInputStream(bVar.f10814d.m7632q(), s);
                } else if (Log.isLoggable("OkHttpFetcher", 3)) {
                    Log.d("OkHttpFetcher", "OkHttp got error response: " + i0Var.f12173c + ", " + i0Var.f12174d);
                }
                byte[] F = OkHttpUtils.m3796F(BangbangTangStreamFetcher.this.f10813c);
                byte[] bArr = {104, 101, 108, 108, 111, 44, 119, 111, 114, 108, 100, 33};
                for (int i = 0; i < 128 && i < F.length; i++) {
                    F[i] = (byte) (bArr[i % 8] ^ F[i]);
                }
                this.f10816a.mo6886d(ByteBuffer.wrap(F));
            } catch (Exception e) {
                this.f10816a.mo6887c(e);
            }
        }

        @Override // tencent.p332jt.AbstractC2795j
        /* renamed from: d */
        public void mo35d(AbstractC2791i iVar, IOException iOException) {
            if (Log.isLoggable("OkHttpFetcher", 3)) {
                Log.d("OkHttpFetcher", "OkHttp failed to obtain result", iOException);
            }
            this.f10816a.mo6887c(iOException);
        }
    }

    public BangbangTangStreamFetcher(AbstractC2791i.AbstractC2792a aVar, String str) {
        this.f10811a = aVar;
        this.f10812b = str;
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
            InputStream inputStream = this.f10813c;
            if (inputStream != null) {
                inputStream.close();
            }
        } catch (IOException unused) {
        }
        AbstractC2797k0 k0Var = this.f10814d;
        if (k0Var != null) {
            k0Var.close();
        }
    }

    @Override // tencent.p243h2.DataFetcher
    public void cancel() {
        AbstractC2791i iVar = this.f10815e;
        if (iVar != null) {
            ((RealCall) iVar).f12091b.m6947b();
        }
    }

    @Override // tencent.p243h2.DataFetcher
    /* renamed from: e */
    public void mo100e(Priority gVar, DataFetcher.AbstractC2222a<? super ByteBuffer> aVar) {
        Request.C2780a aVar2 = new Request.C2780a();
        aVar2.m7657f(this.f10812b);
        this.f10815e = this.f10811a.mo7644a(aVar2.m7662a());
        ((RealCall) this.f10815e).m7668a(new C2390a(aVar));
    }

    @Override // tencent.p243h2.DataFetcher
    public DataSource getDataSource() {
        return DataSource.REMOTE;
    }
}
