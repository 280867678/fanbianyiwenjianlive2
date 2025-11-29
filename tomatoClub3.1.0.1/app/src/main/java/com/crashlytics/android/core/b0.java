package com.crashlytics.android.core;

/* compiled from: MiddleOutFallbackStrategy.java */
/* loaded from: classes.dex */
class b0 implements r0 {
    private final int a;
    private final r0[] b;
    private final c0 c;

    public b0(int i, r0... r0VarArr) {
        this.a = i;
        this.b = r0VarArr;
        this.c = new c0(i);
    }

    @Override // com.crashlytics.android.core.r0
    public StackTraceElement[] a(StackTraceElement[] stackTraceElementArr) {
        r0[] r0VarArr;
        if (stackTraceElementArr.length <= this.a) {
            return stackTraceElementArr;
        }
        StackTraceElement[] stackTraceElementArr2 = stackTraceElementArr;
        for (r0 r0Var : this.b) {
            if (stackTraceElementArr2.length <= this.a) {
                break;
            }
            stackTraceElementArr2 = r0Var.a(stackTraceElementArr);
        }
        return stackTraceElementArr2.length > this.a ? this.c.a(stackTraceElementArr2) : stackTraceElementArr2;
    }
}
