package tencent.p558r7;

import android.content.Context;
import android.content.Intent;

/* compiled from: com.google.android.gms:play-services-measurement@@20.1.2 */
/* renamed from: tencent.r7.h9 */
/* loaded from: classes.dex */
public final class C4858h9 {

    /* renamed from: a */
    public final Context f18897a;

    public C4858h9(Context context) {
        this.f18897a = context;
    }

    /* renamed from: a */
    public final void m4232a(Intent intent) {
        if (intent == null) {
            m4230c().f19578f.m3909a("onRebind called with null intent");
            return;
        }
        m4230c().f19586n.m3908b("onRebind called. action", intent.getAction());
    }

    /* renamed from: b */
    public final boolean m4231b(Intent intent) {
        if (intent == null) {
            m4230c().f19578f.m3909a("onUnbind called with null intent");
            return true;
        }
        m4230c().f19586n.m3908b("onUnbind called for intent. action", intent.getAction());
        return true;
    }

    /* renamed from: c */
    public final C5068z3 m4230c() {
        return C4866i5.m4157u(this.f18897a, null, null).mo4174d();
    }
}
