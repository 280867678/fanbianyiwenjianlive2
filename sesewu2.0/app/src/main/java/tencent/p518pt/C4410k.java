package tencent.p518pt;

import java.util.Objects;
import tencent.p363kt.NamedRunnable;
import tencent.p518pt.PushObserver;

/* compiled from: Http2Connection.java */
/* renamed from: tencent.pt.k */
/* loaded from: classes.dex */
public class C4410k extends NamedRunnable {

    /* renamed from: b */
    public final /* synthetic */ int f17471b;

    /* renamed from: c */
    public final /* synthetic */ ErrorCode f17472c;
    public final /* synthetic */ Http2Connection this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4410k(Http2Connection fVar, String str, Object[] objArr, int i, ErrorCode bVar) {
        super(str, objArr);
        this.this$0 = fVar;
        this.f17471b = i;
        this.f17472c = bVar;
    }

    @Override // tencent.p363kt.NamedRunnable
    /* renamed from: a */
    public void mo4855a() {
        Objects.requireNonNull((PushObserver.C4420a) this.this$0.f17432j);
        synchronized (this.this$0) {
            this.this$0.f17446x.remove(Integer.valueOf(this.f17471b));
        }
    }
}
