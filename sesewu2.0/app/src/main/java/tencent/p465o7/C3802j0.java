package tencent.p465o7;

import java.util.List;

/* compiled from: com.google.android.gms:play-services-measurement@@20.1.2 */
/* renamed from: tencent.o7.j0 */
/* loaded from: classes.dex */
public final class C3802j0 extends AbstractC3996w {
    @Override // tencent.p465o7.AbstractC3996w
    /* renamed from: a */
    public final AbstractC3891p mo5510a(String str, C3806j4 j4Var, List list) {
        if (str == null || str.isEmpty() || !j4Var.m6102g(str)) {
            throw new IllegalArgumentException(String.format("Command not found: %s", str));
        }
        AbstractC3891p d = j4Var.m6105d(str);
        if (d instanceof AbstractC3801j) {
            return ((AbstractC3801j) d).mo5609a(j4Var, list);
        }
        throw new IllegalArgumentException(String.format("Function %s is not defined", str));
    }
}
