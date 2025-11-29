package com.amap.api.p213a.p214a;

import android.content.Context;
import java.lang.Thread;

/* renamed from: com.amap.api.a.a.gw */
/* loaded from: classes.dex */
public class BasicLogHandler {

    /* renamed from: a */
    protected static BasicLogHandler f9986a;

    /* renamed from: b */
    protected Thread.UncaughtExceptionHandler f9987b;

    /* renamed from: c */
    protected boolean f9988c = true;

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void mo14820a() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void mo14817a(Context context, SDKInfo glVar, boolean z) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void mo14815a(SDKInfo glVar, String str, String str2) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void mo14812a(Throwable th, int i, String str, String str2) {
    }

    /* renamed from: a */
    public static void m14831a(Throwable th, String str, String str2) {
        th.printStackTrace();
        BasicLogHandler gwVar = f9986a;
        if (gwVar != null) {
            gwVar.mo14812a(th, 1, str, str2);
        }
    }
}
