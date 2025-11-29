package tencent.p656uc;

import android.util.Log;
import java.io.IOException;
import java.nio.ByteBuffer;
import tencent.p085c2.Priority;
import tencent.p212g2.DataSource;
import tencent.p243h2.DataFetcher;
import tencent.p332jt.AbstractC2791i;
import tencent.p332jt.AbstractC2795j;
import tencent.p332jt.AbstractC2797k0;
import tencent.p332jt.C2793i0;
import tencent.p332jt.RealCall;
import tencent.p332jt.Request;

/* renamed from: tencent.uc.c */
/* loaded from: classes.dex */
public class QKStreamFetcher implements DataFetcher<ByteBuffer> {

    /* renamed from: a */
    public final AbstractC2791i.AbstractC2792a f21280a;

    /* renamed from: b */
    public final String f21281b;

    /* renamed from: c */
    public AbstractC2797k0 f21282c;

    /* renamed from: d */
    public volatile AbstractC2791i f21283d;

    /* compiled from: QKStreamFetcher.java */
    /* renamed from: tencent.uc.c$a */
    /* loaded from: classes.dex */
    public class C5587a implements AbstractC2795j {

        /* renamed from: a */
        public final /* synthetic */ DataFetcher.AbstractC2222a f21284a;

        public C5587a(DataFetcher.AbstractC2222a aVar) {
            this.f21284a = aVar;
        }

        @Override // tencent.p332jt.AbstractC2795j
        /* renamed from: c */
        public void mo36c(AbstractC2791i iVar, C2793i0 i0Var) {
            QKStreamFetcher.this.f21282c = i0Var.f12177g;
            byte[] bArr = null;
            try {
                if (i0Var.m7642q()) {
                    QKStreamFetcher.this.f21282c.mo5349s();
                    bArr = QKImageUtil.m3075a(QKStreamFetcher.this.f21282c.m7634W());
                } else if (Log.isLoggable("OkHttpFetcher", 3)) {
                    Log.d("OkHttpFetcher", "OkHttp got error response: " + i0Var.f12173c + ", " + i0Var.f12174d);
                }
                this.f21284a.mo6886d(ByteBuffer.wrap(bArr));
            } catch (Exception e) {
                this.f21284a.mo6887c(e);
            }
        }

        @Override // tencent.p332jt.AbstractC2795j
        /* renamed from: d */
        public void mo35d(AbstractC2791i iVar, IOException iOException) {
            if (Log.isLoggable("OkHttpFetcher", 3)) {
                Log.d("OkHttpFetcher", "OkHttp failed to obtain result", iOException);
            }
            this.f21284a.mo6887c(iOException);
        }
    }

    public QKStreamFetcher(AbstractC2791i.AbstractC2792a aVar, String str) {
        this.f21280a = aVar;
        this.f21281b = str;
    }

    @Override // tencent.p243h2.DataFetcher
    /* renamed from: a */
    public Class<ByteBuffer> mo102a() {
        return ByteBuffer.class;
    }

    @Override // tencent.p243h2.DataFetcher
    /* renamed from: b */
    public void mo101b() {
        AbstractC2797k0 k0Var = this.f21282c;
        if (k0Var != null) {
            k0Var.close();
        }
    }

    @Override // tencent.p243h2.DataFetcher
    public void cancel() {
        AbstractC2791i iVar = this.f21283d;
        if (iVar != null) {
            ((RealCall) iVar).f12091b.m6947b();
        }
    }

    @Override // tencent.p243h2.DataFetcher
    /* renamed from: e */
    public void mo100e(Priority gVar, DataFetcher.AbstractC2222a<? super ByteBuffer> aVar) {
        Request.C2780a aVar2 = new Request.C2780a();
        aVar2.m7657f(this.f21281b);
        this.f21283d = this.f21280a.mo7644a(aVar2.m7662a());
        ((RealCall) this.f21283d).m7668a(new C5587a(aVar));
    }

    @Override // tencent.p243h2.DataFetcher
    public DataSource getDataSource() {
        return DataSource.REMOTE;
    }
}
