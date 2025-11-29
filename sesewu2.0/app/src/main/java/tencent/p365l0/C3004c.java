package tencent.p365l0;

import android.os.Handler;
import tencent.p365l0.C3009j;

/* compiled from: CallbackWithHandler.java */
/* renamed from: tencent.l0.c */
/* loaded from: classes.dex */
public class C3004c {

    /* renamed from: a */
    public final C3012m f12991a;

    /* renamed from: b */
    public final Handler f12992b;

    public C3004c(C3012m mVar, Handler handler) {
        this.f12991a = mVar;
        this.f12992b = handler;
    }

    /* renamed from: a */
    public void m7282a(C3009j.C3010a aVar) {
        int i = aVar.f13014b;
        if (i == 0) {
            this.f12992b.post(new CallbackWithHandler(this, this.f12991a, aVar.f13013a));
            return;
        }
        this.f12992b.post(new RunnableC3003b(this, this.f12991a, i));
    }
}
