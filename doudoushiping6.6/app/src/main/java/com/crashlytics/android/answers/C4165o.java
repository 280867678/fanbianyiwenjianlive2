package com.crashlytics.android.answers;

import com.alipay.sdk.util.C2794j;
import kotlin.text.C19749ac;

/* renamed from: com.crashlytics.android.answers.o */
/* loaded from: classes2.dex */
public class C4165o extends AbstractC4146d<C4165o> {

    /* renamed from: a */
    private final String f12188a;

    public C4165o(String str) {
        if (str != null) {
            this.f12188a = this.f12124j.m56791a(str);
            return;
        }
        throw new NullPointerException("eventName must not be null");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public String m56754a() {
        return this.f12188a;
    }

    public String toString() {
        return "{eventName:\"" + this.f12188a + C19749ac.f60351a + ", customAttributes:" + this.f12125k + C2794j.f5766d;
    }
}
