package tencent.p518pt;

import java.io.IOException;
import java.util.Objects;
import tencent.p363kt.NamedRunnable;
import tencent.p518pt.PushObserver;
import tencent.p704vt.C5969f;

/* compiled from: Http2Connection.java */
/* renamed from: tencent.pt.j */
/* loaded from: classes.dex */
public class C4409j extends NamedRunnable {

    /* renamed from: b */
    public final /* synthetic */ int f17467b;

    /* renamed from: c */
    public final /* synthetic */ C5969f f17468c;

    /* renamed from: d */
    public final /* synthetic */ int f17469d;

    /* renamed from: e */
    public final /* synthetic */ boolean f17470e;
    public final /* synthetic */ Http2Connection this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4409j(Http2Connection fVar, String str, Object[] objArr, int i, C5969f fVar2, int i2, boolean z) {
        super(str, objArr);
        this.this$0 = fVar;
        this.f17467b = i;
        this.f17468c = fVar2;
        this.f17469d = i2;
        this.f17470e = z;
    }

    @Override // tencent.p363kt.NamedRunnable
    /* renamed from: a */
    public void mo4855a() {
        try {
            PushObserver tVar = this.this$0.f17432j;
            C5969f fVar = this.f17468c;
            int i = this.f17469d;
            Objects.requireNonNull((PushObserver.C4420a) tVar);
            fVar.mo2077a(i);
            this.this$0.f17444v.m4821W(this.f17467b, ErrorCode.CANCEL);
            synchronized (this.this$0) {
                this.this$0.f17446x.remove(Integer.valueOf(this.f17467b));
            }
        } catch (IOException unused) {
        }
    }
}
