package tencent.p465o7;

/* compiled from: com.google.android.gms:play-services-measurement-base@@20.1.2 */
/* renamed from: tencent.o7.i8 */
/* loaded from: classes.dex */
public final class C3795i8 extends AbstractC3810j8 {
    @Override // tencent.p465o7.AbstractC3810j8
    /* renamed from: a */
    public final void mo6101a(Object obj, long j) {
        ((AbstractC4047z7) C3737ea.m6259j(obj, j)).mo5462d();
    }

    @Override // tencent.p465o7.AbstractC3810j8
    /* renamed from: b */
    public final void mo6100b(Object obj, Object obj2, long j) {
        AbstractC4047z7 z7Var = (AbstractC4047z7) C3737ea.m6259j(obj, j);
        AbstractC4047z7 z7Var2 = (AbstractC4047z7) C3737ea.m6259j(obj2, j);
        int size = z7Var.size();
        int size2 = z7Var2.size();
        if (size > 0 && size2 > 0) {
            if (!z7Var.mo5461e()) {
                z7Var = z7Var.mo5463c(size2 + size);
            }
            z7Var.addAll(z7Var2);
        }
        if (size > 0) {
            z7Var2 = z7Var;
        }
        C3737ea.f15636d.m6282p(obj, j, z7Var2);
    }
}
