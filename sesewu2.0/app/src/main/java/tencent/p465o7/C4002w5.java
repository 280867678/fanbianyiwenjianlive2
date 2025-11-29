package tencent.p465o7;

import android.util.Log;
import javax.annotation.Nullable;
import tencent.p583s1.outline;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.o7.w5 */
/* loaded from: classes.dex */
public final class C4002w5 extends AbstractC3688b6 {
    public C4002w5(C4045z5 z5Var, String str, Boolean bool) {
        super(z5Var, str, bool);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // tencent.p465o7.AbstractC3688b6
    @Nullable
    /* renamed from: a */
    public final /* bridge */ /* synthetic */ Object mo5548a(Object obj) {
        if (C3777h5.f15678c.matcher(obj).matches()) {
            return Boolean.TRUE;
        }
        if (C3777h5.f15679d.matcher(obj).matches()) {
            return Boolean.FALSE;
        }
        StringBuilder W = outline.m3643W("Invalid boolean value for ", m6360c(), ": ");
        W.append((String) obj);
        Log.e("PhenotypeFlag", W.toString());
        return null;
    }
}
