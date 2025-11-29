package tencent.p518pt;

import java.io.IOException;
import java.util.Arrays;
import java.util.Objects;
import tencent.p363kt.NamedRunnable;
import tencent.p518pt.Http2Connection;

/* compiled from: Http2Connection.java */
/* renamed from: tencent.pt.m */
/* loaded from: classes.dex */
public class C4412m extends NamedRunnable {

    /* renamed from: b */
    public final /* synthetic */ boolean f17474b;

    /* renamed from: c */
    public final /* synthetic */ Settings f17475c;
    public final /* synthetic */ Http2Connection.C4405g this$1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4412m(Http2Connection.C4405g gVar, String str, Object[] objArr, boolean z, Settings uVar) {
        super(str, objArr);
        this.this$1 = gVar;
        this.f17474b = z;
        this.f17475c = uVar;
    }

    @Override // tencent.p363kt.NamedRunnable
    /* renamed from: a */
    public void mo4855a() {
        Http2Stream[] qVarArr;
        long j;
        Http2Connection.C4405g gVar = this.this$1;
        boolean z = this.f17474b;
        Settings uVar = this.f17475c;
        synchronized (Http2Connection.this.f17444v) {
            synchronized (Http2Connection.this) {
                int a = Http2Connection.this.f17442t.m4815a();
                if (z) {
                    Settings uVar2 = Http2Connection.this.f17442t;
                    uVar2.f17530a = 0;
                    Arrays.fill(uVar2.f17531b, 0);
                }
                Settings uVar3 = Http2Connection.this.f17442t;
                Objects.requireNonNull(uVar3);
                int i = 0;
                while (true) {
                    boolean z2 = true;
                    if (i >= 10) {
                        break;
                    }
                    if (((1 << i) & uVar.f17530a) == 0) {
                        z2 = false;
                    }
                    if (z2) {
                        uVar3.m4814b(i, uVar.f17531b[i]);
                    }
                    i++;
                }
                int a2 = Http2Connection.this.f17442t.m4815a();
                qVarArr = null;
                if (a2 == -1 || a2 == a) {
                    j = 0;
                } else {
                    j = a2 - a;
                    if (!Http2Connection.this.f17425c.isEmpty()) {
                        qVarArr = (Http2Stream[]) Http2Connection.this.f17425c.values().toArray(new Http2Stream[Http2Connection.this.f17425c.size()]);
                    }
                }
            }
            try {
                Http2Connection fVar = Http2Connection.this;
                fVar.f17444v.m4819b(fVar.f17442t);
            } catch (IOException e) {
                Http2Connection fVar2 = Http2Connection.this;
                ErrorCode bVar = ErrorCode.PROTOCOL_ERROR;
                fVar2.m4864b(bVar, bVar, e);
            }
        }
        if (qVarArr != null) {
            for (Http2Stream qVar : qVarArr) {
                synchronized (qVar) {
                    qVar.f17496b += j;
                    if (j > 0) {
                        qVar.notifyAll();
                    }
                }
            }
        }
        Http2Connection.f17422y.execute(new C4413n(gVar, "OkHttp %s settings", Http2Connection.this.f17426d));
    }
}
