package com;

/* compiled from: ۢۢۢۖۢۢۢۢۖۖۢۖۢۖۖۖۢۢۢۢۖۢۖۢۢۖۢۖۢۖ */
/* renamed from: com.aK */
/* loaded from: classes6.dex */
public class C2391aK extends AbstractC2388aH {
    @Override // com.AbstractC2388aH
    /* renamed from: a */
    public EnumC2393aM mo67805a(int i, int i2, int i3, int i4) {
        return AbstractC2388aH.f4497g ? EnumC2393aM.QUALITY : EnumC2393aM.MEMORY;
    }

    @Override // com.AbstractC2388aH
    /* renamed from: b */
    public float mo67804b(int i, int i2, int i3, int i4) {
        if (AbstractC2388aH.f4497g) {
            return Math.min(i3 / i, i4 / i2);
        }
        int max = Math.max(i2 / i4, i / i3);
        if (max == 0) {
            return 1.0f;
        }
        return 1.0f / Integer.highestOneBit(max);
    }
}
