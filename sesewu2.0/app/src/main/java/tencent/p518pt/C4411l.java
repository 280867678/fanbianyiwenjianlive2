package tencent.p518pt;

import java.io.IOException;
import tencent.p363kt.NamedRunnable;
import tencent.p518pt.Http2Connection;
import tencent.p580rt.C5248f;
import tencent.p583s1.outline;

/* compiled from: Http2Connection.java */
/* renamed from: tencent.pt.l */
/* loaded from: classes.dex */
public class C4411l extends NamedRunnable {

    /* renamed from: b */
    public final /* synthetic */ Http2Stream f17473b;
    public final /* synthetic */ Http2Connection.C4405g this$1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4411l(Http2Connection.C4405g gVar, String str, Object[] objArr, Http2Stream qVar) {
        super(str, objArr);
        this.this$1 = gVar;
        this.f17473b = qVar;
    }

    @Override // tencent.p363kt.NamedRunnable
    /* renamed from: a */
    public void mo4855a() {
        try {
            Http2Connection.this.f17424b.mo4856b(this.f17473b);
        } catch (IOException e) {
            C5248f fVar = C5248f.f20090a;
            StringBuilder T = outline.m3646T("Http2Connection.Listener failure for ");
            T.append(Http2Connection.this.f17426d);
            fVar.mo3678n(4, T.toString(), e);
            try {
                this.f17473b.m4835c(ErrorCode.PROTOCOL_ERROR, e);
            } catch (IOException unused) {
            }
        }
    }
}
