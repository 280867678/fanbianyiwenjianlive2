package tencent.p594sc;

import android.util.Log;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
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
import tencent.p563rc.NaNaImgDecoder;

/* renamed from: tencent.sc.c */
/* loaded from: classes.dex */
public class NaNaStreamFetcher implements DataFetcher<ByteBuffer> {

    /* renamed from: a */
    public final AbstractC2791i.AbstractC2792a f20214a;

    /* renamed from: b */
    public final String f20215b;

    /* renamed from: c */
    public InputStream f20216c;

    /* renamed from: d */
    public AbstractC2797k0 f20217d;

    /* renamed from: e */
    public volatile AbstractC2791i f20218e;

    /* compiled from: NaNaStreamFetcher.java */
    /* renamed from: tencent.sc.c$a */
    /* loaded from: classes.dex */
    public class C5273a implements AbstractC2795j {

        /* renamed from: a */
        public final /* synthetic */ DataFetcher.AbstractC2222a f20219a;

        public C5273a(DataFetcher.AbstractC2222a aVar) {
            this.f20219a = aVar;
        }

        @Override // tencent.p332jt.AbstractC2795j
        /* renamed from: c */
        public void mo36c(AbstractC2791i iVar, C2793i0 i0Var) {
            NaNaStreamFetcher.this.f20217d = i0Var.f12177g;
            try {
                if (i0Var.m7642q()) {
                    long s = NaNaStreamFetcher.this.f20217d.mo5349s();
                    NaNaStreamFetcher cVar = NaNaStreamFetcher.this;
                    cVar.f20216c = new ContentLengthInputStream(cVar.f20217d.m7632q(), s);
                } else if (Log.isLoggable("OkHttpFetcher", 3)) {
                    Log.d("OkHttpFetcher", "OkHttp got error response: " + i0Var.f12173c + ", " + i0Var.f12174d);
                }
                byte[] F = OkHttpUtils.m3796F(NaNaStreamFetcher.this.f20216c);
                IvParameterSpec ivParameterSpec = NaNaImgDecoder.f19865a;
                Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
                cipher.init(2, NaNaImgDecoder.f19866b, NaNaImgDecoder.f19865a);
                this.f20219a.mo6886d(ByteBuffer.wrap(cipher.doFinal(F)));
            } catch (Exception e) {
                this.f20219a.mo6887c(e);
            }
        }

        @Override // tencent.p332jt.AbstractC2795j
        /* renamed from: d */
        public void mo35d(AbstractC2791i iVar, IOException iOException) {
            if (Log.isLoggable("OkHttpFetcher", 3)) {
                Log.d("OkHttpFetcher", "OkHttp failed to obtain result", iOException);
            }
            this.f20219a.mo6887c(iOException);
        }
    }

    public NaNaStreamFetcher(AbstractC2791i.AbstractC2792a aVar, String str) {
        this.f20214a = aVar;
        this.f20215b = str;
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
            InputStream inputStream = this.f20216c;
            if (inputStream != null) {
                inputStream.close();
            }
        } catch (IOException unused) {
        }
        AbstractC2797k0 k0Var = this.f20217d;
        if (k0Var != null) {
            k0Var.close();
        }
    }

    @Override // tencent.p243h2.DataFetcher
    public void cancel() {
        AbstractC2791i iVar = this.f20218e;
        if (iVar != null) {
            ((RealCall) iVar).f12091b.m6947b();
        }
    }

    @Override // tencent.p243h2.DataFetcher
    /* renamed from: e */
    public void mo100e(Priority gVar, DataFetcher.AbstractC2222a<? super ByteBuffer> aVar) {
        Request.C2780a aVar2 = new Request.C2780a();
        aVar2.m7657f(this.f20215b);
        this.f20218e = this.f20214a.mo7644a(aVar2.m7662a());
        ((RealCall) this.f20218e).m7668a(new C5273a(aVar));
    }

    @Override // tencent.p243h2.DataFetcher
    public DataSource getDataSource() {
        return DataSource.REMOTE;
    }
}
