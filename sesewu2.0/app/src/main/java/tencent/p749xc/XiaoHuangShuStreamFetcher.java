package tencent.p749xc;

import android.util.Log;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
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

/* renamed from: tencent.xc.c */
/* loaded from: classes.dex */
public class XiaoHuangShuStreamFetcher implements DataFetcher<ByteBuffer> {

    /* renamed from: a */
    public final AbstractC2791i.AbstractC2792a f25397a;

    /* renamed from: b */
    public final String f25398b;

    /* renamed from: c */
    public InputStream f25399c;

    /* renamed from: d */
    public AbstractC2797k0 f25400d;

    /* renamed from: e */
    public volatile AbstractC2791i f25401e;

    /* compiled from: XiaoHuangShuStreamFetcher.java */
    /* renamed from: tencent.xc.c$a */
    /* loaded from: classes.dex */
    public class C6753a implements AbstractC2795j {

        /* renamed from: a */
        public final /* synthetic */ DataFetcher.AbstractC2222a f25402a;

        public C6753a(DataFetcher.AbstractC2222a aVar) {
            this.f25402a = aVar;
        }

        @Override // tencent.p332jt.AbstractC2795j
        /* renamed from: c */
        public void mo36c(AbstractC2791i iVar, C2793i0 i0Var) {
            byte[] bArr;
            XiaoHuangShuStreamFetcher.this.f25400d = i0Var.f12177g;
            try {
                if (i0Var.m7642q()) {
                    long s = XiaoHuangShuStreamFetcher.this.f25400d.mo5349s();
                    XiaoHuangShuStreamFetcher cVar = XiaoHuangShuStreamFetcher.this;
                    cVar.f25399c = new ContentLengthInputStream(cVar.f25400d.m7632q(), s);
                } else if (Log.isLoggable("OkHttpFetcher", 3)) {
                    Log.d("OkHttpFetcher", "OkHttp got error response: " + i0Var.f12173c + ", " + i0Var.f12174d);
                }
                byte[] F = OkHttpUtils.m3796F(XiaoHuangShuStreamFetcher.this.f25399c);
                try {
                    SecretKeySpec secretKeySpec = new SecretKeySpec("525202f9149e061d".getBytes("ASCII"), "AES");
                    Cipher cipher = Cipher.getInstance("AES/ECB/NoPadding");
                    cipher.init(2, secretKeySpec);
                    bArr = cipher.doFinal(F);
                } catch (Exception e) {
                    e.printStackTrace();
                    bArr = null;
                }
                this.f25402a.mo6886d(ByteBuffer.wrap(bArr));
            } catch (Exception e2) {
                this.f25402a.mo6887c(e2);
            }
        }

        @Override // tencent.p332jt.AbstractC2795j
        /* renamed from: d */
        public void mo35d(AbstractC2791i iVar, IOException iOException) {
            if (Log.isLoggable("OkHttpFetcher", 3)) {
                Log.d("OkHttpFetcher", "OkHttp failed to obtain result", iOException);
            }
            this.f25402a.mo6887c(iOException);
        }
    }

    public XiaoHuangShuStreamFetcher(AbstractC2791i.AbstractC2792a aVar, String str) {
        this.f25397a = aVar;
        this.f25398b = str;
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
            InputStream inputStream = this.f25399c;
            if (inputStream != null) {
                inputStream.close();
            }
        } catch (IOException unused) {
        }
        AbstractC2797k0 k0Var = this.f25400d;
        if (k0Var != null) {
            k0Var.close();
        }
    }

    @Override // tencent.p243h2.DataFetcher
    public void cancel() {
        AbstractC2791i iVar = this.f25401e;
        if (iVar != null) {
            ((RealCall) iVar).f12091b.m6947b();
        }
    }

    @Override // tencent.p243h2.DataFetcher
    /* renamed from: e */
    public void mo100e(Priority gVar, DataFetcher.AbstractC2222a<? super ByteBuffer> aVar) {
        Request.C2780a aVar2 = new Request.C2780a();
        aVar2.m7657f(this.f25398b);
        this.f25401e = this.f25397a.mo7644a(aVar2.m7662a());
        ((RealCall) this.f25401e).m7668a(new C6753a(aVar));
    }

    @Override // tencent.p243h2.DataFetcher
    public DataSource getDataSource() {
        return DataSource.REMOTE;
    }
}
