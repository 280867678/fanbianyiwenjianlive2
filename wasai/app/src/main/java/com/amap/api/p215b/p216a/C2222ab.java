package com.amap.api.p215b.p216a;

import android.content.Context;
import java.lang.Thread;

/* compiled from: BasicLogHandler.java */
/* renamed from: com.amap.api.b.a.ab */
/* loaded from: classes.dex */
public class C2222ab {

    /* renamed from: a */
    protected static C2222ab f10954a;

    /* renamed from: b */
    protected Thread.UncaughtExceptionHandler f10955b;

    /* renamed from: c */
    protected boolean f10956c = true;

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void mo13676a() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void mo13674a(Context context, C2366r rVar, boolean z) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void mo13671a(C2366r rVar, String str, String str2) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void mo13669a(Throwable th, int i, String str, String str2) {
    }

    /* renamed from: a */
    public static void m13687a(Throwable th, String str, String str2) {
        th.printStackTrace();
        C2222ab abVar = f10954a;
        if (abVar != null) {
            abVar.mo13669a(th, 1, str, str2);
        }
    }
}
