package com.crashlytics.android.core;

/* renamed from: com.crashlytics.android.core.af */
/* loaded from: classes2.dex */
class C4195af implements AbstractC4217au {

    /* renamed from: a */
    private final int f12290a;

    public C4195af(int i) {
        this.f12290a = i;
    }

    @Override // com.crashlytics.android.core.AbstractC4217au
    /* renamed from: a */
    public StackTraceElement[] mo56505a(StackTraceElement[] stackTraceElementArr) {
        int length = stackTraceElementArr.length;
        int i = this.f12290a;
        if (length <= i) {
            return stackTraceElementArr;
        }
        int i2 = i / 2;
        int i3 = i - i2;
        StackTraceElement[] stackTraceElementArr2 = new StackTraceElement[i];
        System.arraycopy(stackTraceElementArr, 0, stackTraceElementArr2, 0, i3);
        System.arraycopy(stackTraceElementArr, stackTraceElementArr.length - i2, stackTraceElementArr2, i3, i2);
        return stackTraceElementArr2;
    }
}
