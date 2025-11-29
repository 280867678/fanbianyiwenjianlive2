package tencent.p186f7;

import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import tencent.p681v6.C5817h0;

/* compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* renamed from: tencent.f7.u */
/* loaded from: classes.dex */
public final class BinderC1897u extends AbstractBinderC1888l {

    /* renamed from: a */
    public AbstractC1864b f9028a;

    /* renamed from: b */
    public final int f9029b;

    public BinderC1897u(AbstractC1864b bVar, int i) {
        this.f9028a = bVar;
        this.f9029b = i;
    }

    /* renamed from: B */
    public final void m8657B(int i, IBinder iBinder, Bundle bundle) {
        C5817h0.m2430p(this.f9028a, "onPostInitComplete can be called only once per call to getRemoteService");
        AbstractC1864b bVar = this.f9028a;
        int i2 = this.f9029b;
        Handler handler = bVar.f8949e;
        handler.sendMessage(handler.obtainMessage(1, i2, -1, new C1899w(bVar, i, iBinder, bundle)));
        this.f9028a = null;
    }
}
