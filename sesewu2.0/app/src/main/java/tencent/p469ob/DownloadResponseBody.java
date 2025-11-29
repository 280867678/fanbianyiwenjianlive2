package tencent.p469ob;

import java.util.Objects;
import tencent.p111cs.ObservableJust;
import tencent.p438nb.C3430f;
import tencent.p438nb.DownInfo;
import tencent.p438nb.ProgressDownSubscriber;
import tencent.p609sr.AndroidSchedulers;
import tencent.p704vt.AbstractC5977y;
import tencent.p704vt.C5969f;
import tencent.p704vt.ForwardingSource;
import tencent.p764xr.C6840a;

/* renamed from: tencent.ob.c */
/* loaded from: classes.dex */
public class DownloadResponseBody extends ForwardingSource {

    /* renamed from: b */
    public long f16368b = 0;
    public final /* synthetic */ C4103d this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DownloadResponseBody(C4103d dVar, AbstractC5977y yVar) {
        super(yVar);
        this.this$0 = dVar;
    }

    @Override // tencent.p704vt.ForwardingSource, tencent.p704vt.AbstractC5977y
    /* renamed from: L */
    public long mo2041L(C5969f fVar, long j) {
        long L = this.f22797a.mo2041L(fVar, j);
        long j2 = this.f16368b + (L != -1 ? L : 0L);
        this.f16368b = j2;
        C4103d dVar = this.this$0;
        DownloadProgressListener bVar = dVar.f16370c;
        if (bVar != null) {
            long s = dVar.f16369b.mo5349s();
            C3430f fVar2 = (C3430f) bVar;
            DownInfo aVar = fVar2.f14777b;
            long j3 = aVar.f14758e;
            if (j3 > s) {
                j2 += j3 - s;
            } else {
                aVar.f14758e = s;
            }
            aVar.f14759f = j2;
            if (fVar2.f14776a.get() != null) {
                Long valueOf = Long.valueOf(j2);
                Objects.requireNonNull(valueOf, "item is null");
                new ObservableJust(valueOf).m3722i(AndroidSchedulers.m3436a()).m3721j(new ProgressDownSubscriber(fVar2), C6840a.f25597d, C6840a.f25595b, C6840a.f25596c);
            }
        }
        return L;
    }
}
