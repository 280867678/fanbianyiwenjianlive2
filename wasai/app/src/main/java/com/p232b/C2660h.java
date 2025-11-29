package com.p232b;

import android.content.Context;
import java.lang.Thread;

/* compiled from: BasicLogHandler.java */
/* renamed from: com.b.h */
/* loaded from: classes.dex */
public class C2660h {

    /* renamed from: a */
    protected static C2660h f13269a;

    /* renamed from: b */
    protected Thread.UncaughtExceptionHandler f13270b;

    /* renamed from: c */
    protected boolean f13271c = true;

    /* renamed from: a */
    public static void m11693a(Throwable th, String str, String str2) {
        th.printStackTrace();
        C2660h hVar = f13269a;
        if (hVar != null) {
            hVar.mo11675a(th, 1, str, str2);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void mo11682a() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void mo11680a(Context context, C2651dn dnVar, boolean z) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void mo11678a(C2651dn dnVar, String str, String str2) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void mo11675a(Throwable th, int i, String str, String str2) {
    }
}
