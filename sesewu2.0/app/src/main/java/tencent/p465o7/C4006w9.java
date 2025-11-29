package tencent.p465o7;

import java.util.Arrays;

/* compiled from: com.google.android.gms:play-services-measurement-base@@20.1.2 */
/* renamed from: tencent.o7.w9 */
/* loaded from: classes.dex */
public final class C4006w9 extends AbstractC3976u9 {
    @Override // tencent.p465o7.AbstractC3976u9
    /* renamed from: a */
    public final /* synthetic */ int mo5601a(Object obj) {
        return ((C3991v9) obj).m5615a();
    }

    @Override // tencent.p465o7.AbstractC3976u9
    /* renamed from: b */
    public final int mo5600b(Object obj) {
        C3991v9 v9Var = (C3991v9) obj;
        int i = v9Var.f16113d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < v9Var.f16110a; i3++) {
            int i4 = v9Var.f16111b[i3];
            int a = AbstractC3704c7.m6319a(8);
            int h = ((AbstractC4018x6) v9Var.f16112c[i3]).mo5563h();
            i2 += AbstractC3704c7.m6319a(h) + h + AbstractC3704c7.m6319a(24) + AbstractC3704c7.m6319a(i4 >>> 3) + AbstractC3704c7.m6319a(16) + a + a;
        }
        v9Var.f16113d = i2;
        return i2;
    }

    @Override // tencent.p465o7.AbstractC3976u9
    /* renamed from: c */
    public final /* synthetic */ Object mo5599c(Object obj) {
        return ((AbstractC3974u7) obj).zzc;
    }

    @Override // tencent.p465o7.AbstractC3976u9
    /* renamed from: d */
    public final Object mo5598d(Object obj, Object obj2) {
        C3991v9 v9Var = (C3991v9) obj2;
        if (v9Var.equals(C3991v9.f16109f)) {
            return obj;
        }
        C3991v9 v9Var2 = (C3991v9) obj;
        int i = v9Var2.f16110a + v9Var.f16110a;
        int[] copyOf = Arrays.copyOf(v9Var2.f16111b, i);
        System.arraycopy(v9Var.f16111b, 0, copyOf, v9Var2.f16110a, v9Var.f16110a);
        Object[] copyOf2 = Arrays.copyOf(v9Var2.f16112c, i);
        System.arraycopy(v9Var.f16112c, 0, copyOf2, v9Var2.f16110a, v9Var.f16110a);
        return new C3991v9(i, copyOf, copyOf2, true);
    }

    @Override // tencent.p465o7.AbstractC3976u9
    /* renamed from: e */
    public final /* synthetic */ Object mo5597e() {
        return C3991v9.m5614b();
    }

    @Override // tencent.p465o7.AbstractC3976u9
    /* renamed from: f */
    public final /* bridge */ /* synthetic */ void mo5596f(Object obj, int i, long j) {
        ((C3991v9) obj).m5613c(i << 3, Long.valueOf(j));
    }

    @Override // tencent.p465o7.AbstractC3976u9
    /* renamed from: g */
    public final void mo5595g(Object obj) {
        ((AbstractC3974u7) obj).zzc.f16114e = false;
    }

    @Override // tencent.p465o7.AbstractC3976u9
    /* renamed from: h */
    public final /* synthetic */ void mo5594h(Object obj, Object obj2) {
        ((AbstractC3974u7) obj).zzc = (C3991v9) obj2;
    }

    @Override // tencent.p465o7.AbstractC3976u9
    /* renamed from: i */
    public final /* synthetic */ void mo5593i(Object obj, AbstractC3857ma maVar) {
        ((C3991v9) obj).m5612d(maVar);
    }
}
