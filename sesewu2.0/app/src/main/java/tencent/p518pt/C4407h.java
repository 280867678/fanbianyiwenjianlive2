package tencent.p518pt;

import java.io.IOException;
import java.util.List;
import java.util.Objects;
import tencent.p363kt.NamedRunnable;

/* compiled from: Http2Connection.java */
/* renamed from: tencent.pt.h */
/* loaded from: classes.dex */
public class C4407h extends NamedRunnable {

    /* renamed from: b */
    public final /* synthetic */ int f17462b;

    /* renamed from: c */
    public final /* synthetic */ List f17463c;
    public final /* synthetic */ Http2Connection this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4407h(Http2Connection fVar, String str, Object[] objArr, int i, List list) {
        super(str, objArr);
        this.this$0 = fVar;
        this.f17462b = i;
        this.f17463c = list;
    }

    @Override // tencent.p363kt.NamedRunnable
    /* renamed from: a */
    public void mo4855a() {
        Objects.requireNonNull(this.this$0.f17432j);
        try {
            this.this$0.f17444v.m4821W(this.f17462b, ErrorCode.CANCEL);
            synchronized (this.this$0) {
                this.this$0.f17446x.remove(Integer.valueOf(this.f17462b));
            }
        } catch (IOException unused) {
        }
    }
}
