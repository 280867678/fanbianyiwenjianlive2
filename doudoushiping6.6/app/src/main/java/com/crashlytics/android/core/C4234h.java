package com.crashlytics.android.core;

import com.crashlytics.android.core.Report;

/* renamed from: com.crashlytics.android.core.h */
/* loaded from: classes2.dex */
class C4234h implements AbstractC4303u {

    /* renamed from: a */
    private final C4306w f12378a;

    /* renamed from: b */
    private final C4196ag f12379b;

    public C4234h(C4306w wVar, C4196ag agVar) {
        this.f12378a = wVar;
        this.f12379b = agVar;
    }

    /* renamed from: com.crashlytics.android.core.h$1 */
    /* loaded from: classes2.dex */
    static /* synthetic */ class C42351 {

        /* renamed from: a */
        static final /* synthetic */ int[] f12380a = new int[Report.Type.values().length];

        static {
            try {
                f12380a[Report.Type.JAVA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f12380a[Report.Type.NATIVE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    @Override // com.crashlytics.android.core.AbstractC4303u
    /* renamed from: a */
    public boolean mo56259a(C4302t tVar) {
        int i = C42351.f12380a[tVar.f12582b.mo56507g().ordinal()];
        if (i == 1) {
            this.f12378a.mo56259a(tVar);
            return true;
        } else if (i != 2) {
            return false;
        } else {
            this.f12379b.mo56259a(tVar);
            return true;
        }
    }
}
