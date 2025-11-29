package com.google.firebase.crashlytics.internal.stacktrace;

/* loaded from: classes2.dex */
public class MiddleOutFallbackStrategy implements StackTraceTrimmingStrategy {

    /* renamed from: a */
    public final int f27469a;

    /* renamed from: b */
    public final StackTraceTrimmingStrategy[] f27470b;

    /* renamed from: c */
    public final MiddleOutStrategy f27471c;

    public MiddleOutFallbackStrategy(int i, StackTraceTrimmingStrategy... stackTraceTrimmingStrategyArr) {
        this.f27469a = i;
        this.f27470b = stackTraceTrimmingStrategyArr;
        this.f27471c = new MiddleOutStrategy(i);
    }

    @Override // com.google.firebase.crashlytics.internal.stacktrace.StackTraceTrimmingStrategy
    /* renamed from: a */
    public StackTraceElement[] mo15653a(StackTraceElement[] stackTraceElementArr) {
        StackTraceTrimmingStrategy[] stackTraceTrimmingStrategyArr;
        if (stackTraceElementArr.length <= this.f27469a) {
            return stackTraceElementArr;
        }
        StackTraceElement[] stackTraceElementArr2 = stackTraceElementArr;
        for (StackTraceTrimmingStrategy stackTraceTrimmingStrategy : this.f27470b) {
            if (stackTraceElementArr2.length <= this.f27469a) {
                break;
            }
            stackTraceElementArr2 = stackTraceTrimmingStrategy.mo15653a(stackTraceElementArr);
        }
        return stackTraceElementArr2.length > this.f27469a ? this.f27471c.mo15653a(stackTraceElementArr2) : stackTraceElementArr2;
    }
}
