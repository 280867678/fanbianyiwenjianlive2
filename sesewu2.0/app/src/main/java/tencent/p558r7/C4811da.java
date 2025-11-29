package tencent.p558r7;

import android.os.Bundle;
import android.text.TextUtils;

/* compiled from: com.google.android.gms:play-services-measurement@@20.1.2 */
/* renamed from: tencent.r7.da */
/* loaded from: classes.dex */
public final class C4811da implements AbstractC4931na {

    /* renamed from: a */
    public final /* synthetic */ C4859ha f18796a;

    public C4811da(C4859ha haVar) {
        this.f18796a = haVar;
    }

    @Override // tencent.p558r7.AbstractC4931na
    /* renamed from: a */
    public final void mo4044a(String str, String str2, Bundle bundle) {
        if (TextUtils.isEmpty(str)) {
            C4866i5 i5Var = this.f18796a.f18915l;
            if (i5Var != null) {
                i5Var.mo4174d().f19578f.m3908b("AppId not known when logging event", "_err");
                return;
            }
            return;
        }
        this.f18796a.mo4177a().m4262r(new RunnableC4799ca(this, str, bundle));
    }
}
