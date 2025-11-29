package tencent.p346kc;

import android.util.Base64;
import android.util.Log;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import tencent.p049at.Charsets;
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

/* renamed from: tencent.kc.b */
/* loaded from: classes.dex */
public class BLStreamFetcher implements DataFetcher<ByteBuffer> {

    /* renamed from: a */
    public final AbstractC2791i.AbstractC2792a f12781a;

    /* renamed from: b */
    public final String f12782b;

    /* renamed from: c */
    public InputStream f12783c;

    /* renamed from: d */
    public AbstractC2797k0 f12784d;

    /* renamed from: e */
    public volatile AbstractC2791i f12785e;

    /* compiled from: BLStreamFetcher.java */
    /* renamed from: tencent.kc.b$a */
    /* loaded from: classes.dex */
    public class C2887a implements AbstractC2795j {

        /* renamed from: a */
        public final /* synthetic */ DataFetcher.AbstractC2222a f12786a;

        public C2887a(DataFetcher.AbstractC2222a aVar) {
            this.f12786a = aVar;
        }

        @Override // tencent.p332jt.AbstractC2795j
        /* renamed from: c */
        public void mo36c(AbstractC2791i iVar, C2793i0 i0Var) {
            BLStreamFetcher.this.f12784d = i0Var.f12177g;
            try {
                if (i0Var.m7642q()) {
                    long s = BLStreamFetcher.this.f12784d.mo5349s();
                    BLStreamFetcher bVar = BLStreamFetcher.this;
                    bVar.f12783c = new ContentLengthInputStream(bVar.f12784d.m7632q(), s);
                } else if (Log.isLoggable("OkHttpFetcher", 3)) {
                    Log.d("OkHttpFetcher", "OkHttp got error response: " + i0Var.f12173c + ", " + i0Var.f12174d);
                }
                InputStream inputStream = BLStreamFetcher.this.f12783c;
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                byte[] bArr = new byte[100];
                while (true) {
                    int read = inputStream.read(bArr, 0, 100);
                    if (read <= 0) {
                        String str = new String(byteArrayOutputStream.toByteArray(), Charsets.f5648a);
                        this.f12786a.mo6886d(ByteBuffer.wrap(Base64.decode(str.substring(32, str.length()), 16)));
                        return;
                    }
                    byteArrayOutputStream.write(bArr, 0, read);
                }
            } catch (Exception e) {
                this.f12786a.mo6887c(e);
            }
        }

        @Override // tencent.p332jt.AbstractC2795j
        /* renamed from: d */
        public void mo35d(AbstractC2791i iVar, IOException iOException) {
            if (Log.isLoggable("OkHttpFetcher", 3)) {
                Log.d("OkHttpFetcher", "OkHttp failed to obtain result", iOException);
            }
            this.f12786a.mo6887c(iOException);
        }
    }

    public BLStreamFetcher(AbstractC2791i.AbstractC2792a aVar, String str) {
        this.f12781a = aVar;
        this.f12782b = str;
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
            InputStream inputStream = this.f12783c;
            if (inputStream != null) {
                inputStream.close();
            }
        } catch (IOException unused) {
        }
        AbstractC2797k0 k0Var = this.f12784d;
        if (k0Var != null) {
            k0Var.close();
        }
    }

    @Override // tencent.p243h2.DataFetcher
    public void cancel() {
        AbstractC2791i iVar = this.f12785e;
        if (iVar != null) {
            ((RealCall) iVar).f12091b.m6947b();
        }
    }

    @Override // tencent.p243h2.DataFetcher
    /* renamed from: e */
    public void mo100e(Priority gVar, DataFetcher.AbstractC2222a<? super ByteBuffer> aVar) {
        Request.C2780a aVar2 = new Request.C2780a();
        aVar2.m7657f(this.f12782b);
        this.f12785e = this.f12781a.mo7644a(aVar2.m7662a());
        ((RealCall) this.f12785e).m7668a(new C2887a(aVar));
    }

    @Override // tencent.p243h2.DataFetcher
    public DataSource getDataSource() {
        return DataSource.REMOTE;
    }
}
