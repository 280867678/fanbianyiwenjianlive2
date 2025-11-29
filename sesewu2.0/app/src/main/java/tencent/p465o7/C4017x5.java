package tencent.p465o7;

import android.util.Log;
import javax.annotation.Nullable;
import tencent.p583s1.outline;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.o7.x5 */
/* loaded from: classes.dex */
public final class C4017x5 extends AbstractC3688b6 {
    public C4017x5(C4045z5 z5Var, Double d) {
        super(z5Var, "measurement.test.double_flag", d);
    }

    @Override // tencent.p465o7.AbstractC3688b6
    @Nullable
    /* renamed from: a */
    public final /* bridge */ /* synthetic */ Object mo5548a(Object obj) {
        try {
            return Double.valueOf(Double.parseDouble((String) obj));
        } catch (NumberFormatException unused) {
            StringBuilder W = outline.m3643W("Invalid double value for ", m6360c(), ": ");
            W.append((String) obj);
            Log.e("PhenotypeFlag", W.toString());
            return null;
        }
    }
}
