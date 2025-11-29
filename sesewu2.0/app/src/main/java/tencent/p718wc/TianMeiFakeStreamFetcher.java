package tencent.p718wc;

import android.util.Log;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Map;
import tencent.p085c2.Priority;
import tencent.p105cm.TianMeiFakeHandler;
import tencent.p105cm.TianMeiFakeImgDecryptUtil;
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

/* renamed from: tencent.wc.c */
/* loaded from: classes.dex */
public class TianMeiFakeStreamFetcher implements DataFetcher<ByteBuffer> {

    /* renamed from: a */
    public final AbstractC2791i.AbstractC2792a f23695a;

    /* renamed from: b */
    public final String f23696b;

    /* renamed from: c */
    public InputStream f23697c;

    /* renamed from: d */
    public AbstractC2797k0 f23698d;

    /* renamed from: e */
    public volatile AbstractC2791i f23699e;

    /* compiled from: TianMeiFakeStreamFetcher.java */
    /* renamed from: tencent.wc.c$a */
    /* loaded from: classes.dex */
    public class C6186a implements AbstractC2795j {

        /* renamed from: a */
        public final /* synthetic */ DataFetcher.AbstractC2222a f23700a;

        public C6186a(DataFetcher.AbstractC2222a aVar) {
            this.f23700a = aVar;
        }

        @Override // tencent.p332jt.AbstractC2795j
        /* renamed from: c */
        public void mo36c(AbstractC2791i iVar, C2793i0 i0Var) {
            TianMeiFakeStreamFetcher.this.f23698d = i0Var.f12177g;
            try {
                if (i0Var.m7642q()) {
                    long s = TianMeiFakeStreamFetcher.this.f23698d.mo5349s();
                    TianMeiFakeStreamFetcher cVar = TianMeiFakeStreamFetcher.this;
                    cVar.f23697c = new ContentLengthInputStream(cVar.f23698d.m7632q(), s);
                } else if (Log.isLoggable("OkHttpFetcher", 3)) {
                    Log.d("OkHttpFetcher", "OkHttp got error response: " + i0Var.f12173c + ", " + i0Var.f12174d);
                }
                byte[] F = OkHttpUtils.m3796F(TianMeiFakeStreamFetcher.this.f23697c);
                byte[] bArr = TianMeiFakeImgDecryptUtil.f6989a;
                byte[] bArr2 = new byte[F.length];
                int length = TianMeiFakeImgDecryptUtil.f6989a.length;
                for (int i = 0; i < F.length; i++) {
                    bArr2[i] = (byte) (F[i] ^ TianMeiFakeImgDecryptUtil.f6989a[i % length]);
                }
                this.f23700a.mo6886d(ByteBuffer.wrap(bArr2));
            } catch (Exception e) {
                this.f23700a.mo6887c(e);
            }
        }

        @Override // tencent.p332jt.AbstractC2795j
        /* renamed from: d */
        public void mo35d(AbstractC2791i iVar, IOException iOException) {
            if (Log.isLoggable("OkHttpFetcher", 3)) {
                Log.d("OkHttpFetcher", "OkHttp failed to obtain result", iOException);
            }
            this.f23700a.mo6887c(iOException);
        }
    }

    public TianMeiFakeStreamFetcher(AbstractC2791i.AbstractC2792a aVar, String str) {
        this.f23695a = aVar;
        this.f23696b = str;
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
            InputStream inputStream = this.f23697c;
            if (inputStream != null) {
                inputStream.close();
            }
        } catch (IOException unused) {
        }
        AbstractC2797k0 k0Var = this.f23698d;
        if (k0Var != null) {
            k0Var.close();
        }
    }

    @Override // tencent.p243h2.DataFetcher
    public void cancel() {
        AbstractC2791i iVar = this.f23699e;
        if (iVar != null) {
            ((RealCall) iVar).f12091b.m6947b();
        }
    }

    @Override // tencent.p243h2.DataFetcher
    /* renamed from: e */
    public void mo100e(Priority gVar, DataFetcher.AbstractC2222a<? super ByteBuffer> aVar) {
        Request.C2780a aVar2 = new Request.C2780a();
        aVar2.m7657f(this.f23696b);
        for (Map.Entry entry : new HashMap(TianMeiFakeHandler.f6988a.m9340c()).entrySet()) {
            aVar2.f12106c.m7598a((String) entry.getKey(), (String) entry.getValue());
        }
        this.f23699e = this.f23695a.mo7644a(aVar2.m7662a());
        ((RealCall) this.f23699e).m7668a(new C6186a(aVar));
    }

    @Override // tencent.p243h2.DataFetcher
    public DataSource getDataSource() {
        return DataSource.REMOTE;
    }
}
