package tencent.p811zc;

import android.util.Log;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.security.AlgorithmParameters;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import tencent.p085c2.Priority;
import tencent.p118d3.ContentLengthInputStream;
import tencent.p127dc.C1566y0;
import tencent.p212g2.DataSource;
import tencent.p243h2.DataFetcher;
import tencent.p332jt.AbstractC2791i;
import tencent.p332jt.AbstractC2795j;
import tencent.p332jt.AbstractC2797k0;
import tencent.p332jt.C2793i0;
import tencent.p332jt.RealCall;
import tencent.p332jt.Request;
import tencent.p562rb.OkHttpUtils;

/* renamed from: tencent.zc.b */
/* loaded from: classes.dex */
public class YaBoStreamFetcher implements DataFetcher<ByteBuffer> {

    /* renamed from: a */
    public final AbstractC2791i.AbstractC2792a f27447a;

    /* renamed from: b */
    public final String f27448b;

    /* renamed from: c */
    public final String f27449c;

    /* renamed from: d */
    public final String f27450d;

    /* renamed from: e */
    public InputStream f27451e;

    /* renamed from: f */
    public AbstractC2797k0 f27452f;

    /* renamed from: g */
    public volatile AbstractC2791i f27453g;

    /* compiled from: YaBoStreamFetcher.java */
    /* renamed from: tencent.zc.b$a */
    /* loaded from: classes.dex */
    public class C7205a implements AbstractC2795j {

        /* renamed from: a */
        public final /* synthetic */ DataFetcher.AbstractC2222a f27454a;

        public C7205a(DataFetcher.AbstractC2222a aVar) {
            this.f27454a = aVar;
        }

        @Override // tencent.p332jt.AbstractC2795j
        /* renamed from: c */
        public void mo36c(AbstractC2791i iVar, C2793i0 i0Var) {
            YaBoStreamFetcher.this.f27452f = i0Var.f12177g;
            try {
                if (i0Var.m7642q()) {
                    long s = YaBoStreamFetcher.this.f27452f.mo5349s();
                    YaBoStreamFetcher bVar = YaBoStreamFetcher.this;
                    bVar.f27451e = new ContentLengthInputStream(bVar.f27452f.m7632q(), s);
                } else if (Log.isLoggable("OkHttpFetcher", 3)) {
                    Log.d("OkHttpFetcher", "OkHttp got error response: " + i0Var.f12173c + ", " + i0Var.f12174d);
                }
                YaBoStreamFetcher bVar2 = YaBoStreamFetcher.this;
                String str = bVar2.f27449c;
                String str2 = bVar2.f27450d;
                byte[] F = OkHttpUtils.m3796F(bVar2.f27451e);
                byte[] a = YaBoPicDecoder.m103a(str);
                byte[] a2 = YaBoPicDecoder.m103a(str2);
                SecretKeySpec secretKeySpec = new SecretKeySpec(a, "AES");
                AlgorithmParameters algorithmParameters = AlgorithmParameters.getInstance("AES");
                algorithmParameters.init(new IvParameterSpec(a2));
                YaBoPicDecoder.f27446a.init(2, secretKeySpec, algorithmParameters);
                this.f27454a.mo6886d(ByteBuffer.wrap(YaBoPicDecoder.f27446a.doFinal(F)));
            } catch (Exception e) {
                this.f27454a.mo6887c(e);
            }
        }

        @Override // tencent.p332jt.AbstractC2795j
        /* renamed from: d */
        public void mo35d(AbstractC2791i iVar, IOException iOException) {
            if (Log.isLoggable("OkHttpFetcher", 3)) {
                Log.d("OkHttpFetcher", "OkHttp failed to obtain result", iOException);
            }
            this.f27454a.mo6887c(iOException);
        }
    }

    public YaBoStreamFetcher(AbstractC2791i.AbstractC2792a aVar, String str) {
        this.f27447a = aVar;
        String[] split = str.split("@");
        this.f27448b = split[0];
        this.f27449c = split[1];
        this.f27450d = split[2];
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
            InputStream inputStream = this.f27451e;
            if (inputStream != null) {
                inputStream.close();
            }
        } catch (IOException unused) {
        }
        AbstractC2797k0 k0Var = this.f27452f;
        if (k0Var != null) {
            k0Var.close();
        }
    }

    @Override // tencent.p243h2.DataFetcher
    public void cancel() {
        AbstractC2791i iVar = this.f27453g;
        if (iVar != null) {
            ((RealCall) iVar).f12091b.m6947b();
        }
    }

    @Override // tencent.p243h2.DataFetcher
    /* renamed from: e */
    public void mo100e(Priority gVar, DataFetcher.AbstractC2222a<? super ByteBuffer> aVar) {
        Request.C2780a aVar2 = new Request.C2780a();
        aVar2.m7657f(this.f27448b);
        aVar2.f12106c.m7598a("Referer", C1566y0.f7794e);
        this.f27453g = this.f27447a.mo7644a(aVar2.m7662a());
        ((RealCall) this.f27453g).m7668a(new C7205a(aVar));
    }

    @Override // tencent.p243h2.DataFetcher
    public DataSource getDataSource() {
        return DataSource.REMOTE;
    }
}
