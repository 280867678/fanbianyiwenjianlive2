package tencent.p181f2;

import android.util.Log;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import java.util.Objects;
import tencent.p085c2.Priority;
import tencent.p118d3.ContentLengthInputStream;
import tencent.p212g2.C2087e;
import tencent.p212g2.DataSource;
import tencent.p243h2.DataFetcher;
import tencent.p332jt.AbstractC2791i;
import tencent.p332jt.AbstractC2795j;
import tencent.p332jt.AbstractC2797k0;
import tencent.p332jt.C2793i0;
import tencent.p332jt.RealCall;
import tencent.p332jt.Request;
import tencent.p429n2.GlideUrl;

/* renamed from: tencent.f2.b */
/* loaded from: classes.dex */
public class OkHttpStreamFetcher implements DataFetcher<InputStream>, AbstractC2795j {

    /* renamed from: a */
    public final AbstractC2791i.AbstractC2792a f8741a;

    /* renamed from: b */
    public final GlideUrl f8742b;

    /* renamed from: c */
    public InputStream f8743c;

    /* renamed from: d */
    public AbstractC2797k0 f8744d;

    /* renamed from: e */
    public DataFetcher.AbstractC2222a<? super InputStream> f8745e;

    /* renamed from: f */
    public volatile AbstractC2791i f8746f;

    public OkHttpStreamFetcher(AbstractC2791i.AbstractC2792a aVar, GlideUrl gVar) {
        this.f8741a = aVar;
        this.f8742b = gVar;
    }

    @Override // tencent.p243h2.DataFetcher
    /* renamed from: a */
    public Class<InputStream> mo102a() {
        return InputStream.class;
    }

    @Override // tencent.p243h2.DataFetcher
    /* renamed from: b */
    public void mo101b() {
        try {
            InputStream inputStream = this.f8743c;
            if (inputStream != null) {
                inputStream.close();
            }
        } catch (IOException unused) {
        }
        AbstractC2797k0 k0Var = this.f8744d;
        if (k0Var != null) {
            k0Var.close();
        }
        this.f8745e = null;
    }

    @Override // tencent.p332jt.AbstractC2795j
    /* renamed from: c */
    public void mo36c(AbstractC2791i iVar, C2793i0 i0Var) {
        this.f8744d = i0Var.f12177g;
        if (i0Var.m7642q()) {
            AbstractC2797k0 k0Var = this.f8744d;
            Objects.requireNonNull(k0Var, "Argument must not be null");
            ContentLengthInputStream cVar = new ContentLengthInputStream(this.f8744d.m7632q(), k0Var.mo5349s());
            this.f8743c = cVar;
            this.f8745e.mo6886d(cVar);
            return;
        }
        this.f8745e.mo6887c(new C2087e(i0Var.f12174d, i0Var.f12173c, null));
    }

    @Override // tencent.p243h2.DataFetcher
    public void cancel() {
        AbstractC2791i iVar = this.f8746f;
        if (iVar != null) {
            ((RealCall) iVar).f12091b.m6947b();
        }
    }

    @Override // tencent.p332jt.AbstractC2795j
    /* renamed from: d */
    public void mo35d(AbstractC2791i iVar, IOException iOException) {
        if (Log.isLoggable("OkHttpFetcher", 3)) {
            Log.d("OkHttpFetcher", "OkHttp failed to obtain result", iOException);
        }
        this.f8745e.mo6887c(iOException);
    }

    @Override // tencent.p243h2.DataFetcher
    /* renamed from: e */
    public void mo100e(Priority gVar, DataFetcher.AbstractC2222a<? super InputStream> aVar) {
        Request.C2780a aVar2 = new Request.C2780a();
        aVar2.m7657f(this.f8742b.m6894e());
        for (Map.Entry<String, String> entry : this.f8742b.m6895d().entrySet()) {
            aVar2.f12106c.m7598a(entry.getKey(), entry.getValue());
        }
        Request a = aVar2.m7662a();
        this.f8745e = aVar;
        this.f8746f = this.f8741a.mo7644a(a);
        ((RealCall) this.f8746f).m7668a(this);
    }

    @Override // tencent.p243h2.DataFetcher
    public DataSource getDataSource() {
        return DataSource.REMOTE;
    }
}
