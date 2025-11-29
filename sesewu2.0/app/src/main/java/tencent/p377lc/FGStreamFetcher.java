package tencent.p377lc;

import android.util.Log;
import com.qq.lib.EncryptUtil;
import java.io.ByteArrayOutputStream;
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

/* renamed from: tencent.lc.b */
/* loaded from: classes.dex */
public class FGStreamFetcher implements DataFetcher<ByteBuffer> {

    /* renamed from: a */
    public final AbstractC2791i.AbstractC2792a f13265a;

    /* renamed from: b */
    public final String f13266b;

    /* renamed from: c */
    public InputStream f13267c;

    /* renamed from: d */
    public AbstractC2797k0 f13268d;

    /* renamed from: e */
    public volatile AbstractC2791i f13269e;

    /* compiled from: FGStreamFetcher.java */
    /* renamed from: tencent.lc.b$a */
    /* loaded from: classes.dex */
    public class C3075a implements AbstractC2795j {

        /* renamed from: a */
        public final /* synthetic */ DataFetcher.AbstractC2222a f13270a;

        public C3075a(DataFetcher.AbstractC2222a aVar) {
            this.f13270a = aVar;
        }

        @Override // tencent.p332jt.AbstractC2795j
        /* renamed from: c */
        public void mo36c(AbstractC2791i iVar, C2793i0 i0Var) {
            FGStreamFetcher.this.f13268d = i0Var.f12177g;
            try {
                if (i0Var.m7642q()) {
                    long s = FGStreamFetcher.this.f13268d.mo5349s();
                    FGStreamFetcher bVar = FGStreamFetcher.this;
                    bVar.f13267c = new ContentLengthInputStream(bVar.f13268d.m7632q(), s);
                } else if (Log.isLoggable("OkHttpFetcher", 3)) {
                    Log.d("OkHttpFetcher", "OkHttp got error response: " + i0Var.f12173c + ", " + i0Var.f12174d);
                }
                InputStream inputStream = FGStreamFetcher.this.f13267c;
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(1024);
                byte[] bArr = new byte[1024];
                while (true) {
                    int read = inputStream.read(bArr);
                    if (read == -1) {
                        byteArrayOutputStream.flush();
                        byteArrayOutputStream.close();
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        this.f13270a.mo6886d(ByteBuffer.wrap(EncryptUtil.decryptImg2(byteArray, byteArray.length, "DQ0dDWk4aT5rOzs4OD00Pms/OjoyCjAhITEJKjIl")));
                        return;
                    }
                    byteArrayOutputStream.write(bArr, 0, read);
                }
            } catch (Exception e) {
                this.f13270a.mo6887c(e);
            }
        }

        @Override // tencent.p332jt.AbstractC2795j
        /* renamed from: d */
        public void mo35d(AbstractC2791i iVar, IOException iOException) {
            if (Log.isLoggable("OkHttpFetcher", 3)) {
                Log.d("OkHttpFetcher", "OkHttp failed to obtain result", iOException);
            }
            this.f13270a.mo6887c(iOException);
        }
    }

    public FGStreamFetcher(AbstractC2791i.AbstractC2792a aVar, String str) {
        this.f13265a = aVar;
        this.f13266b = str;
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
            InputStream inputStream = this.f13267c;
            if (inputStream != null) {
                inputStream.close();
            }
        } catch (IOException unused) {
        }
        AbstractC2797k0 k0Var = this.f13268d;
        if (k0Var != null) {
            k0Var.close();
        }
    }

    @Override // tencent.p243h2.DataFetcher
    public void cancel() {
        AbstractC2791i iVar = this.f13269e;
        if (iVar != null) {
            ((RealCall) iVar).f12091b.m6947b();
        }
    }

    @Override // tencent.p243h2.DataFetcher
    /* renamed from: e */
    public void mo100e(Priority gVar, DataFetcher.AbstractC2222a<? super ByteBuffer> aVar) {
        Request.C2780a aVar2 = new Request.C2780a();
        aVar2.m7657f(this.f13266b);
        this.f13269e = this.f13265a.mo7644a(aVar2.m7662a());
        ((RealCall) this.f13269e).m7668a(new C3075a(aVar));
    }

    @Override // tencent.p243h2.DataFetcher
    public DataSource getDataSource() {
        return DataSource.REMOTE;
    }
}
