package tencent.p465o7;

import android.util.Log;
import javax.annotation.Nullable;
import tencent.p583s1.outline;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.o7.v5 */
/* loaded from: classes.dex */
public final class C3987v5 extends AbstractC3688b6 {
    public C3987v5(C4045z5 z5Var, String str, Long l) {
        super(z5Var, str, l);
    }

    @Override // tencent.p465o7.AbstractC3688b6
    @Nullable
    /* renamed from: a */
    public final /* bridge */ /* synthetic */ Object mo5548a(Object obj) {
        try {
            return Long.valueOf(Long.parseLong((String) obj));
        } catch (NumberFormatException unused) {
            StringBuilder W = outline.m3643W("Invalid long value for ", m6360c(), ": ");
            W.append((String) obj);
            Log.e("PhenotypeFlag", W.toString());
            return null;
        }
    }
}
