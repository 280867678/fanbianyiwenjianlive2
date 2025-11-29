package tencent.p469ob;

import java.util.logging.Logger;
import tencent.p332jt.AbstractC2797k0;
import tencent.p332jt.MediaType;
import tencent.p704vt.BufferedSource;
import tencent.p704vt.Okio;
import tencent.p704vt.RealBufferedSource;

/* compiled from: DownloadResponseBody.java */
/* renamed from: tencent.ob.d */
/* loaded from: classes.dex */
public class C4103d extends AbstractC2797k0 {

    /* renamed from: b */
    public AbstractC2797k0 f16369b;

    /* renamed from: c */
    public DownloadProgressListener f16370c;

    /* renamed from: d */
    public BufferedSource f16371d;

    public C4103d(AbstractC2797k0 k0Var, DownloadProgressListener bVar) {
        this.f16369b = k0Var;
        this.f16370c = bVar;
    }

    @Override // tencent.p332jt.AbstractC2797k0
    /* renamed from: Q */
    public MediaType mo5351Q() {
        return this.f16369b.mo5351Q();
    }

    @Override // tencent.p332jt.AbstractC2797k0
    /* renamed from: T */
    public BufferedSource mo5350T() {
        if (this.f16371d == null) {
            DownloadResponseBody cVar = new DownloadResponseBody(this, this.f16369b.mo5350T());
            Logger logger = Okio.f22808a;
            this.f16371d = new RealBufferedSource(cVar);
        }
        return this.f16371d;
    }

    @Override // tencent.p332jt.AbstractC2797k0
    /* renamed from: s */
    public long mo5349s() {
        return this.f16369b.mo5349s();
    }
}
