package tencent.p518pt;

import java.io.IOException;
import java.util.List;
import java.util.Objects;
import tencent.p363kt.NamedRunnable;

/* compiled from: Http2Connection.java */
/* renamed from: tencent.pt.i */
/* loaded from: classes.dex */
public class C4408i extends NamedRunnable {

    /* renamed from: b */
    public final /* synthetic */ int f17464b;

    /* renamed from: c */
    public final /* synthetic */ List f17465c;

    /* renamed from: d */
    public final /* synthetic */ boolean f17466d;
    public final /* synthetic */ Http2Connection this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4408i(Http2Connection fVar, String str, Object[] objArr, int i, List list, boolean z) {
        super(str, objArr);
        this.this$0 = fVar;
        this.f17464b = i;
        this.f17465c = list;
        this.f17466d = z;
    }

    @Override // tencent.p363kt.NamedRunnable
    /* renamed from: a */
    public void mo4855a() {
        Objects.requireNonNull(this.this$0.f17432j);
        try {
            this.this$0.f17444v.m4821W(this.f17464b, ErrorCode.CANCEL);
            synchronized (this.this$0) {
                this.this$0.f17446x.remove(Integer.valueOf(this.f17464b));
            }
        } catch (IOException unused) {
        }
    }
}
