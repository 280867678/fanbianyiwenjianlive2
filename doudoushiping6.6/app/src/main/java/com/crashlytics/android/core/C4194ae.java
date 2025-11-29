package com.crashlytics.android.core;

/* renamed from: com.crashlytics.android.core.ae */
/* loaded from: classes2.dex */
class C4194ae implements AbstractC4217au {

    /* renamed from: a */
    private final int f12287a;

    /* renamed from: b */
    private final AbstractC4217au[] f12288b;

    /* renamed from: c */
    private final C4195af f12289c;

    public C4194ae(int i, AbstractC4217au... auVarArr) {
        this.f12287a = i;
        this.f12288b = auVarArr;
        this.f12289c = new C4195af(i);
    }

    @Override // com.crashlytics.android.core.AbstractC4217au
    /* renamed from: a */
    public StackTraceElement[] mo56505a(StackTraceElement[] stackTraceElementArr) {
        AbstractC4217au[] auVarArr;
        if (stackTraceElementArr.length <= this.f12287a) {
            return stackTraceElementArr;
        }
        StackTraceElement[] stackTraceElementArr2 = stackTraceElementArr;
        for (AbstractC4217au auVar : this.f12288b) {
            if (stackTraceElementArr2.length <= this.f12287a) {
                break;
            }
            stackTraceElementArr2 = auVar.mo56505a(stackTraceElementArr);
        }
        return stackTraceElementArr2.length > this.f12287a ? this.f12289c.mo56505a(stackTraceElementArr2) : stackTraceElementArr2;
    }
}
