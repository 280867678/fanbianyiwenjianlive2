package com.google.android.exoplayer2.util;

/* renamed from: com.google.android.exoplayer2.util.if */
/* loaded from: classes6.dex */
public final class C1498if extends AbstractC1395fg {
    public C1498if(AbstractC1465hg hgVar) {
        super(hgVar);
    }

    public static C1498if OooO0o0() {
        long OooO0o = C1318dc.OooO0o("frame.counter", 0L) + 1;
        C1318dc.OooO0OO("frame.counter", OooO0o);
        return new C1498if(new C1533jf(OooO0o));
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1499ig
    /* renamed from: a */
    public final EnumC1430gg mo938a() {
        return EnumC1430gg.FRAME_COUNTER;
    }
}
