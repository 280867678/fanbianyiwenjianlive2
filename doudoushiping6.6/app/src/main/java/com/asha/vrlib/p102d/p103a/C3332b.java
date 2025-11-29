package com.asha.vrlib.p102d.p103a;

import com.asha.vrlib.common.C3324c;
import com.asha.vrlib.p099b.C3287a;
import com.asha.vrlib.p102d.AbstractC3336b;

/* renamed from: com.asha.vrlib.d.a.b */
/* loaded from: classes2.dex */
public class C3332b extends AbstractC3336b<AbstractC3331a> implements AbstractC3334d {

    /* renamed from: a */
    public static int[] f9934a = {101, 102};

    /* renamed from: b */
    private boolean f9935b;

    /* renamed from: c */
    private C3287a f9936c;

    public C3332b(int i, C3324c cVar) {
        super(i, cVar);
    }

    @Override // com.asha.vrlib.p102d.AbstractC3336b
    /* renamed from: a */
    protected int[] mo60784a() {
        return f9934a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public AbstractC3331a mo60783a(int i) {
        if (i != 102) {
            return new C3335e();
        }
        return new C3333c();
    }

    @Override // com.asha.vrlib.p102d.p103a.AbstractC3334d
    /* renamed from: e */
    public int mo60834e() {
        return m60826m_().mo60834e();
    }

    /* renamed from: a */
    public void m60838a(boolean z) {
        this.f9935b = z;
    }

    /* renamed from: f */
    public boolean m60836f() {
        return this.f9935b;
    }

    /* renamed from: a */
    public void m60839a(C3287a aVar) {
        this.f9936c = aVar;
    }

    /* renamed from: g */
    public C3287a m60835g() {
        return this.f9936c;
    }
}
