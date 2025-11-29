package tencent.p408mc;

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
import tencent.p659uf.HXImgUtil;

/* renamed from: tencent.mc.b */
/* loaded from: classes.dex */
public class HXStreamFetcher implements DataFetcher<ByteBuffer> {

    /* renamed from: a */
    public final AbstractC2791i.AbstractC2792a f13727a;

    /* renamed from: b */
    public final String f13728b;

    /* renamed from: c */
    public String f13729c;

    /* renamed from: d */
    public AbstractC2797k0 f13730d;

    /* renamed from: e */
    public volatile AbstractC2791i f13731e;

    /* compiled from: HXStreamFetcher.java */
    /* renamed from: tencent.mc.b$a */
    /* loaded from: classes.dex */
    public class C3230a implements AbstractC2795j {

        /* renamed from: a */
        public final /* synthetic */ DataFetcher.AbstractC2222a f13732a;

        public C3230a(DataFetcher.AbstractC2222a aVar) {
            this.f13732a = aVar;
        }

        @Override // tencent.p332jt.AbstractC2795j
        /* renamed from: c */
        public void mo36c(AbstractC2791i iVar, C2793i0 i0Var) {
            HXStreamFetcher.this.f13730d = i0Var.f12177g;
            try {
                if (i0Var.m7642q()) {
                    HXStreamFetcher bVar = HXStreamFetcher.this;
                    bVar.f13729c = bVar.f13730d.m7634W();
                } else if (Log.isLoggable("OkHttpFetcher", 3)) {
                    Log.d("OkHttpFetcher", "OkHttp got error response: " + i0Var.f12173c + ", " + i0Var.f12174d);
                }
                this.f13732a.mo6886d(ByteBuffer.wrap(HXImgUtil.m3047a(HXStreamFetcher.this.f13729c)));
            } catch (Exception e) {
                this.f13732a.mo6887c(e);
            }
        }

        @Override // tencent.p332jt.AbstractC2795j
        /* renamed from: d */
        public void mo35d(AbstractC2791i iVar, IOException iOException) {
            if (Log.isLoggable("OkHttpFetcher", 3)) {
                Log.d("OkHttpFetcher", "OkHttp failed to obtain result", iOException);
            }
            this.f13732a.mo6887c(iOException);
        }
    }

    public HXStreamFetcher(AbstractC2791i.AbstractC2792a aVar, String str) {
        this.f13727a = aVar;
        this.f13728b = str;
    }

    @Override // tencent.p243h2.DataFetcher
    /* renamed from: a */
    public Class<ByteBuffer> mo102a() {
        return ByteBuffer.class;
    }

    @Override // tencent.p243h2.DataFetcher
    /* renamed from: b */
    public void mo101b() {
        AbstractC2797k0 k0Var = this.f13730d;
        if (k0Var != null) {
            k0Var.close();
        }
    }

    @Override // tencent.p243h2.DataFetcher
    public void cancel() {
        AbstractC2791i iVar = this.f13731e;
        if (iVar != null) {
            ((RealCall) iVar).f12091b.m6947b();
        }
    }

    @Override // tencent.p243h2.DataFetcher
    /* renamed from: e */
    public void mo100e(Priority gVar, DataFetcher.AbstractC2222a<? super ByteBuffer> aVar) {
        Request.C2780a aVar2 = new Request.C2780a();
        aVar2.m7657f(this.f13728b);
        this.f13731e = this.f13727a.mo7644a(aVar2.m7662a());
        ((RealCall) this.f13731e).m7668a(new C3230a(aVar));
    }

    @Override // tencent.p243h2.DataFetcher
    public DataSource getDataSource() {
        return DataSource.REMOTE;
    }
}
