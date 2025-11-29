package tencent.p470oc;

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
import tencent.p722wg.KuaiGouDecryptUtil;

/* renamed from: tencent.oc.c */
/* loaded from: classes.dex */
public class KuaiGouStreamFetcher implements DataFetcher<ByteBuffer> {

    /* renamed from: a */
    public final AbstractC2791i.AbstractC2792a f16375a;

    /* renamed from: b */
    public final String f16376b;

    /* renamed from: c */
    public InputStream f16377c;

    /* renamed from: d */
    public AbstractC2797k0 f16378d;

    /* renamed from: e */
    public volatile AbstractC2791i f16379e;

    /* compiled from: KuaiGouStreamFetcher.java */
    /* renamed from: tencent.oc.c$a */
    /* loaded from: classes.dex */
    public class C4105a implements AbstractC2795j {

        /* renamed from: a */
        public final /* synthetic */ DataFetcher.AbstractC2222a f16380a;

        public C4105a(DataFetcher.AbstractC2222a aVar) {
            this.f16380a = aVar;
        }

        @Override // tencent.p332jt.AbstractC2795j
        /* renamed from: c */
        public void mo36c(AbstractC2791i iVar, C2793i0 i0Var) {
            byte[] bArr;
            KuaiGouStreamFetcher.this.f16378d = i0Var.f12177g;
            try {
                if (i0Var.m7642q()) {
                    long s = KuaiGouStreamFetcher.this.f16378d.mo5349s();
                    KuaiGouStreamFetcher cVar = KuaiGouStreamFetcher.this;
                    cVar.f16377c = new ContentLengthInputStream(cVar.f16378d.m7632q(), s);
                } else if (Log.isLoggable("OkHttpFetcher", 3)) {
                    Log.d("OkHttpFetcher", "OkHttp got error response: " + i0Var.f12173c + ", " + i0Var.f12174d);
                }
                if (KuaiGouStreamFetcher.this.f16376b.contains(".dat")) {
                    bArr = OkHttpUtils.m3779p(OkHttpUtils.m3796F(KuaiGouStreamFetcher.this.f16377c));
                } else {
                    bArr = KuaiGouDecryptUtil.m1788a(OkHttpUtils.m3796F(KuaiGouStreamFetcher.this.f16377c));
                }
                this.f16380a.mo6886d(ByteBuffer.wrap(bArr));
            } catch (Exception e) {
                this.f16380a.mo6887c(e);
            }
        }

        @Override // tencent.p332jt.AbstractC2795j
        /* renamed from: d */
        public void mo35d(AbstractC2791i iVar, IOException iOException) {
            if (Log.isLoggable("OkHttpFetcher", 3)) {
                Log.d("OkHttpFetcher", "OkHttp failed to obtain result", iOException);
            }
            this.f16380a.mo6887c(iOException);
        }
    }

    public KuaiGouStreamFetcher(AbstractC2791i.AbstractC2792a aVar, String str) {
        this.f16375a = aVar;
        this.f16376b = str;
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
            InputStream inputStream = this.f16377c;
            if (inputStream != null) {
                inputStream.close();
            }
        } catch (IOException unused) {
        }
        AbstractC2797k0 k0Var = this.f16378d;
        if (k0Var != null) {
            k0Var.close();
        }
    }

    @Override // tencent.p243h2.DataFetcher
    public void cancel() {
        AbstractC2791i iVar = this.f16379e;
        if (iVar != null) {
            ((RealCall) iVar).f12091b.m6947b();
        }
    }

    @Override // tencent.p243h2.DataFetcher
    /* renamed from: e */
    public void mo100e(Priority gVar, DataFetcher.AbstractC2222a<? super ByteBuffer> aVar) {
        Request.C2780a aVar2 = new Request.C2780a();
        aVar2.m7657f(this.f16376b);
        this.f16379e = this.f16375a.mo7644a(aVar2.m7662a());
        ((RealCall) this.f16379e).m7668a(new C4105a(aVar));
    }

    @Override // tencent.p243h2.DataFetcher
    public DataSource getDataSource() {
        return DataSource.REMOTE;
    }
}
