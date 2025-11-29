package tencent.p780yc;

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
import tencent.p605sn.XJUtil;

/* renamed from: tencent.yc.b */
/* loaded from: classes.dex */
public class XiongMaoStreamFetcher implements DataFetcher<ByteBuffer> {

    /* renamed from: a */
    public final AbstractC2791i.AbstractC2792a f26456a;

    /* renamed from: b */
    public final String f26457b;

    /* renamed from: c */
    public InputStream f26458c;

    /* renamed from: d */
    public AbstractC2797k0 f26459d;

    /* renamed from: e */
    public volatile AbstractC2791i f26460e;

    /* compiled from: XiongMaoStreamFetcher.java */
    /* renamed from: tencent.yc.b$a */
    /* loaded from: classes.dex */
    public class C6983a implements AbstractC2795j {

        /* renamed from: a */
        public final /* synthetic */ DataFetcher.AbstractC2222a f26461a;

        public C6983a(DataFetcher.AbstractC2222a aVar) {
            this.f26461a = aVar;
        }

        @Override // tencent.p332jt.AbstractC2795j
        /* renamed from: c */
        public void mo36c(AbstractC2791i iVar, C2793i0 i0Var) {
            XiongMaoStreamFetcher.this.f26459d = i0Var.f12177g;
            try {
                if (i0Var.m7642q()) {
                    long s = XiongMaoStreamFetcher.this.f26459d.mo5349s();
                    XiongMaoStreamFetcher bVar = XiongMaoStreamFetcher.this;
                    bVar.f26458c = new ContentLengthInputStream(bVar.f26459d.m7632q(), s);
                } else if (Log.isLoggable("OkHttpFetcher", 3)) {
                    Log.d("OkHttpFetcher", "OkHttp got error response: " + i0Var.f12173c + ", " + i0Var.f12174d);
                }
                this.f26461a.mo6886d(ByteBuffer.wrap(XJUtil.m3468j(OkHttpUtils.m3796F(XiongMaoStreamFetcher.this.f26458c))));
            } catch (Exception e) {
                this.f26461a.mo6887c(e);
            }
        }

        @Override // tencent.p332jt.AbstractC2795j
        /* renamed from: d */
        public void mo35d(AbstractC2791i iVar, IOException iOException) {
            if (Log.isLoggable("OkHttpFetcher", 3)) {
                Log.d("OkHttpFetcher", "OkHttp failed to obtain result", iOException);
            }
            this.f26461a.mo6887c(iOException);
        }
    }

    public XiongMaoStreamFetcher(AbstractC2791i.AbstractC2792a aVar, String str) {
        this.f26456a = aVar;
        this.f26457b = str;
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
            InputStream inputStream = this.f26458c;
            if (inputStream != null) {
                inputStream.close();
            }
        } catch (IOException unused) {
        }
        AbstractC2797k0 k0Var = this.f26459d;
        if (k0Var != null) {
            k0Var.close();
        }
    }

    @Override // tencent.p243h2.DataFetcher
    public void cancel() {
        AbstractC2791i iVar = this.f26460e;
        if (iVar != null) {
            ((RealCall) iVar).f12091b.m6947b();
        }
    }

    @Override // tencent.p243h2.DataFetcher
    /* renamed from: e */
    public void mo100e(Priority gVar, DataFetcher.AbstractC2222a<? super ByteBuffer> aVar) {
        Request.C2780a aVar2 = new Request.C2780a();
        aVar2.m7657f(this.f26457b);
        this.f26460e = this.f26456a.mo7644a(aVar2.m7662a());
        ((RealCall) this.f26460e).m7668a(new C6983a(aVar));
    }

    @Override // tencent.p243h2.DataFetcher
    public DataSource getDataSource() {
        return DataSource.REMOTE;
    }
}
