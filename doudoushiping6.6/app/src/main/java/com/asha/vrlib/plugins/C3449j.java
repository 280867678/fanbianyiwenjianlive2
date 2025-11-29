package com.asha.vrlib.plugins;

import com.asha.vrlib.p099b.C3292e;
import com.asha.vrlib.p099b.C3296g;

/* renamed from: com.asha.vrlib.plugins.j */
/* loaded from: classes2.dex */
public class C3449j extends C3434e {

    /* renamed from: b */
    private static final int f10298b = 0;

    /* renamed from: c */
    private static final int f10299c = 1;

    /* renamed from: d */
    private boolean f10300d;

    /* renamed from: e */
    private int[] f10301e;

    /* renamed from: f */
    private int[] f10302f;

    /* renamed from: g */
    private int f10303g = 0;

    public C3449j(C3296g gVar) {
        super(gVar);
        this.f10301e = gVar.f9862c;
        this.f10302f = gVar.f9863d;
        if (this.f10301e == null) {
            this.f10301e = new int[]{0, 0, 0};
        }
    }

    /* renamed from: a */
    public void m60419a(boolean z) {
        this.f10300d = z;
        m60417g();
    }

    /* renamed from: d */
    public boolean m60418d() {
        return this.f10300d;
    }

    @Override // com.asha.vrlib.plugins.hotspot.AbstractC3441b, com.asha.vrlib.plugins.hotspot.AbstractC3440a
    /* renamed from: a */
    public void mo60420a(C3292e eVar) {
        super.mo60420a(eVar);
        this.f10303g = 1;
        m60417g();
    }

    @Override // com.asha.vrlib.plugins.hotspot.AbstractC3441b, com.asha.vrlib.plugins.hotspot.AbstractC3440a
    /* renamed from: a */
    public void mo60421a(long j) {
        super.mo60421a(j);
        this.f10303g = 0;
        m60417g();
    }

    /* renamed from: g */
    private void m60417g() {
        int i;
        int[] iArr = this.f10300d ? this.f10302f : this.f10301e;
        if (iArr == null) {
            iArr = this.f10301e;
        }
        if (iArr != null && (i = this.f10303g) < iArr.length) {
            m60434a(iArr[i]);
        }
    }
}
