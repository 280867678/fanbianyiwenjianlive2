package tencent.p804z5;

import android.net.Uri;
import com.shuyu.gsyvideoplayer.utils.NeuQuant;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import tencent.p120d5.TrackOutput;
import tencent.p681v6.C5817h0;
import tencent.p712w6.AbstractC6127k;
import tencent.p712w6.DataSpec;
import tencent.p712w6.TransferListener;
import tencent.p774y6.ParsableByteArray;
import tencent.p804z5.ProgressiveMediaPeriod;

/* renamed from: tencent.z5.w */
/* loaded from: classes.dex */
public final class IcyDataSource implements AbstractC6127k {

    /* renamed from: a */
    public final AbstractC6127k f27217a;

    /* renamed from: b */
    public final int f27218b;

    /* renamed from: c */
    public final AbstractC7167a f27219c;

    /* renamed from: d */
    public final byte[] f27220d;

    /* renamed from: e */
    public int f27221e;

    /* compiled from: IcyDataSource.java */
    /* renamed from: tencent.z5.w$a */
    /* loaded from: classes.dex */
    public interface AbstractC7167a {
    }

    public IcyDataSource(AbstractC6127k kVar, int i, AbstractC7167a aVar) {
        C5817h0.m2460f(i > 0);
        this.f27217a = kVar;
        this.f27218b = i;
        this.f27219c = aVar;
        this.f27220d = new byte[1];
        this.f27221e = i;
    }

    @Override // tencent.p712w6.AbstractC6127k
    /* renamed from: a */
    public long mo226a(DataSpec mVar) {
        throw new UnsupportedOperationException();
    }

    @Override // tencent.p712w6.DataReader
    /* renamed from: c */
    public int mo225c(byte[] bArr, int i, int i2) {
        long j;
        if (this.f27221e == 0) {
            boolean z = false;
            if (this.f27217a.mo225c(this.f27220d, 0, 1) != -1) {
                int i3 = (this.f27220d[0] & NeuQuant.maxnetpos) << 4;
                if (i3 != 0) {
                    byte[] bArr2 = new byte[i3];
                    int i4 = i3;
                    int i5 = 0;
                    while (i4 > 0) {
                        int c = this.f27217a.mo225c(bArr2, i5, i4);
                        if (c == -1) {
                            break;
                        }
                        i5 += c;
                        i4 -= c;
                    }
                    while (i3 > 0) {
                        int i6 = i3 - 1;
                        if (bArr2[i6] != 0) {
                            break;
                        }
                        i3 = i6;
                    }
                    if (i3 > 0) {
                        AbstractC7167a aVar = this.f27219c;
                        ParsableByteArray b0Var = new ParsableByteArray(bArr2, i3);
                        ProgressiveMediaPeriod.C7144a aVar2 = (ProgressiveMediaPeriod.C7144a) aVar;
                        if (!aVar2.f27079n) {
                            j = aVar2.f27075j;
                        } else {
                            ProgressiveMediaPeriod h0Var = ProgressiveMediaPeriod.this;
                            Map<String, String> map = ProgressiveMediaPeriod.f27026W;
                            j = Math.max(h0Var.m324x(), aVar2.f27075j);
                        }
                        int a = b0Var.m730a();
                        TrackOutput tVar = aVar2.f27078m;
                        Objects.requireNonNull(tVar);
                        tVar.m9212a(b0Var, a);
                        tVar.mo298c(j, 1, a, 0, null);
                        aVar2.f27079n = true;
                    }
                }
                z = true;
            }
            if (!z) {
                return -1;
            }
            this.f27221e = this.f27218b;
        }
        int c2 = this.f27217a.mo225c(bArr, i, Math.min(this.f27221e, i2));
        if (c2 != -1) {
            this.f27221e -= c2;
        }
        return c2;
    }

    @Override // tencent.p712w6.AbstractC6127k
    public void close() {
        throw new UnsupportedOperationException();
    }

    @Override // tencent.p712w6.AbstractC6127k
    /* renamed from: i */
    public Map<String, List<String>> mo224i() {
        return this.f27217a.mo224i();
    }

    @Override // tencent.p712w6.AbstractC6127k
    /* renamed from: m */
    public void mo223m(TransferListener d0Var) {
        Objects.requireNonNull(d0Var);
        this.f27217a.mo223m(d0Var);
    }

    @Override // tencent.p712w6.AbstractC6127k
    /* renamed from: n */
    public Uri mo222n() {
        return this.f27217a.mo222n();
    }
}
