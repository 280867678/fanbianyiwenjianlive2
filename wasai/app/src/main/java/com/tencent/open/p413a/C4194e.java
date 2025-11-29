package com.tencent.open.p413a;

import android.util.Log;

/* compiled from: ProGuard */
/* renamed from: com.tencent.open.a.e */
/* loaded from: classes.dex */
public final class C4194e extends AbstractC4198i {

    /* renamed from: a */
    public static final C4194e f18896a = new C4194e();

    @Override // com.tencent.open.p413a.AbstractC4198i
    /* renamed from: a */
    protected void mo5580a(int i, Thread thread, long j, String str, String str2, Throwable th) {
        if (i == 4) {
            Log.i(str, str2, th);
        } else if (i == 8) {
            Log.w(str, str2, th);
        } else if (i == 16) {
            Log.e(str, str2, th);
        } else if (i != 32) {
            switch (i) {
                case 1:
                    Log.v(str, str2, th);
                    return;
                case 2:
                    Log.d(str, str2, th);
                    return;
                default:
                    return;
            }
        } else {
            Log.e(str, str2, th);
        }
    }
}
