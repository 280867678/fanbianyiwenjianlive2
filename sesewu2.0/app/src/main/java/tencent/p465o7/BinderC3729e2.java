package tencent.p465o7;

import android.os.Bundle;
import tencent.p558r7.AbstractC4867i6;

/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@20.1.2 */
/* renamed from: tencent.o7.e2 */
/* loaded from: classes.dex */
public final class BinderC3729e2 extends AbstractBinderC3728e1 {

    /* renamed from: a */
    public final AbstractC4867i6 f15624a;

    public BinderC3729e2(AbstractC4867i6 i6Var) {
        this.f15624a = i6Var;
    }

    @Override // tencent.p465o7.AbstractC3743f1
    /* renamed from: f */
    public final int mo6239f() {
        return System.identityHashCode(this.f15624a);
    }

    @Override // tencent.p465o7.AbstractC3743f1
    /* renamed from: i */
    public final void mo6238i(String str, String str2, Bundle bundle, long j) {
        this.f15624a.mo3944a(str, str2, bundle, j);
    }
}
