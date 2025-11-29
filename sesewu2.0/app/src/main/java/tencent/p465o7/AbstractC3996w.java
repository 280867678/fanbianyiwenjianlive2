package tencent.p465o7;

import java.util.ArrayList;
import java.util.List;
import tencent.p681v6.C5817h0;

/* compiled from: com.google.android.gms:play-services-measurement@@20.1.2 */
/* renamed from: tencent.o7.w */
/* loaded from: classes.dex */
public abstract class AbstractC3996w {

    /* renamed from: a */
    public final List f16117a = new ArrayList();

    /* renamed from: a */
    public abstract AbstractC3891p mo5510a(String str, C3806j4 j4Var, List list);

    /* renamed from: b */
    public final AbstractC3891p m5608b(String str) {
        if (this.f16117a.contains(C5817h0.m2480X0(str))) {
            throw new UnsupportedOperationException("Command not implemented: ".concat(String.valueOf(str)));
        }
        throw new IllegalArgumentException("Command not supported");
    }
}
