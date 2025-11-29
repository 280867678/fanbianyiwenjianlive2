package tencent.p315jc;

import android.util.Base64;
import android.util.Log;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import tencent.p085c2.Priority;
import tencent.p118d3.ContentLengthInputStream;
import tencent.p127dc.C1558u0;
import tencent.p212g2.DataSource;
import tencent.p243h2.DataFetcher;
import tencent.p332jt.AbstractC2791i;
import tencent.p332jt.AbstractC2795j;
import tencent.p332jt.AbstractC2797k0;
import tencent.p332jt.C2793i0;
import tencent.p332jt.RealCall;
import tencent.p332jt.Request;
import tencent.p562rb.OkHttpUtils;

/* renamed from: tencent.jc.c */
/* loaded from: classes.dex */
public class Base64StreamFetcher implements DataFetcher<ByteBuffer> {

    /* renamed from: a */
    public final AbstractC2791i.AbstractC2792a f11768a;

    /* renamed from: b */
    public final String f11769b;

    /* renamed from: c */
    public InputStream f11770c;

    /* renamed from: d */
    public AbstractC2797k0 f11771d;

    /* renamed from: e */
    public volatile AbstractC2791i f11772e;

    /* compiled from: Base64StreamFetcher.java */
    /* renamed from: tencent.jc.c$a */
    /* loaded from: classes.dex */
    public class C2642a implements AbstractC2795j {

        /* renamed from: a */
        public final /* synthetic */ DataFetcher.AbstractC2222a f11773a;

        public C2642a(DataFetcher.AbstractC2222a aVar) {
            this.f11773a = aVar;
        }

        @Override // tencent.p332jt.AbstractC2795j
        /* renamed from: c */
        public void mo36c(AbstractC2791i iVar, C2793i0 i0Var) {
            Base64StreamFetcher.this.f11771d = i0Var.f12177g;
            try {
                if (i0Var.m7642q()) {
                    long s = Base64StreamFetcher.this.f11771d.mo5349s();
                    Base64StreamFetcher cVar = Base64StreamFetcher.this;
                    cVar.f11770c = new ContentLengthInputStream(cVar.f11771d.m7632q(), s);
                } else if (Log.isLoggable("OkHttpFetcher", 3)) {
                    Log.d("OkHttpFetcher", "OkHttp got error response: " + i0Var.f12173c + ", " + i0Var.f12174d);
                }
                this.f11773a.mo6886d(ByteBuffer.wrap(Base64.decode(OkHttpUtils.m3796F(Base64StreamFetcher.this.f11770c), 0)));
            } catch (Exception e) {
                this.f11773a.mo6887c(e);
            }
        }

        @Override // tencent.p332jt.AbstractC2795j
        /* renamed from: d */
        public void mo35d(AbstractC2791i iVar, IOException iOException) {
            if (Log.isLoggable("OkHttpFetcher", 3)) {
                Log.d("OkHttpFetcher", "OkHttp failed to obtain result", iOException);
            }
            this.f11773a.mo6887c(iOException);
        }
    }

    public Base64StreamFetcher(AbstractC2791i.AbstractC2792a aVar, String str) {
        this.f11768a = aVar;
        this.f11769b = str;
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
            InputStream inputStream = this.f11770c;
            if (inputStream != null) {
                inputStream.close();
            }
        } catch (IOException unused) {
        }
        AbstractC2797k0 k0Var = this.f11771d;
        if (k0Var != null) {
            k0Var.close();
        }
    }

    @Override // tencent.p243h2.DataFetcher
    public void cancel() {
        AbstractC2791i iVar = this.f11772e;
        if (iVar != null) {
            ((RealCall) iVar).f12091b.m6947b();
        }
    }

    @Override // tencent.p243h2.DataFetcher
    /* renamed from: e */
    public void mo100e(Priority gVar, DataFetcher.AbstractC2222a<? super ByteBuffer> aVar) {
        Request.C2780a aVar2 = new Request.C2780a();
        aVar2.m7657f(this.f11769b);
        aVar2.f12106c.m7598a("Origin", C1558u0.f7740b);
        aVar2.f12106c.m7598a("Referer", C1558u0.f7740b);
        aVar2.f12106c.m7598a("pvpv", C1558u0.f7743e);
        this.f11772e = this.f11768a.mo7644a(aVar2.m7662a());
        ((RealCall) this.f11772e).m7668a(new C2642a(aVar));
    }

    @Override // tencent.p243h2.DataFetcher
    public DataSource getDataSource() {
        return DataSource.REMOTE;
    }
}
