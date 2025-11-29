package org.greenrobot.eventbus.p581a;

import org.greenrobot.eventbus.C21113n;

/* renamed from: org.greenrobot.eventbus.a.b */
/* loaded from: classes.dex */
public class C21089b extends AbstractC21088a {

    /* renamed from: a */
    private final C21092e[] f65476a;

    public C21089b(Class cls, boolean z, C21092e[] eVarArr) {
        super(cls, null, z);
        this.f65476a = eVarArr;
    }

    @Override // org.greenrobot.eventbus.p581a.AbstractC21090c
    /* renamed from: d */
    public synchronized C21113n[] mo2909d() {
        C21113n[] nVarArr;
        int length = this.f65476a.length;
        nVarArr = new C21113n[length];
        for (int i = 0; i < length; i++) {
            C21092e eVar = this.f65476a[i];
            nVarArr[i] = m2913a(eVar.f65477a, eVar.f65479c, eVar.f65478b, eVar.f65480d, eVar.f65481e);
        }
        return nVarArr;
    }
}
