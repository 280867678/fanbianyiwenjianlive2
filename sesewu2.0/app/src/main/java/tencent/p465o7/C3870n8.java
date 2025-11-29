package tencent.p465o7;

/* compiled from: com.google.android.gms:play-services-measurement-base@@20.1.2 */
/* renamed from: tencent.o7.n8 */
/* loaded from: classes.dex */
public final class C3870n8 implements AbstractC3975u8 {

    /* renamed from: a */
    public final AbstractC3975u8[] f15952a;

    public C3870n8(AbstractC3975u8... u8VarArr) {
        this.f15952a = u8VarArr;
    }

    @Override // tencent.p465o7.AbstractC3975u8
    /* renamed from: a */
    public final AbstractC3960t8 mo5660a(Class cls) {
        AbstractC3975u8[] u8VarArr = this.f15952a;
        for (int i = 0; i < 2; i++) {
            AbstractC3975u8 u8Var = u8VarArr[i];
            if (u8Var.mo5659b(cls)) {
                return u8Var.mo5660a(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }

    @Override // tencent.p465o7.AbstractC3975u8
    /* renamed from: b */
    public final boolean mo5659b(Class cls) {
        AbstractC3975u8[] u8VarArr = this.f15952a;
        for (int i = 0; i < 2; i++) {
            if (u8VarArr[i].mo5659b(cls)) {
                return true;
            }
        }
        return false;
    }
}
