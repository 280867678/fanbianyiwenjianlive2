package com.huawei.hms.support.p344d;

import android.util.Log;
import com.huawei.hms.support.p344d.p345a.LogCatNode;

/* renamed from: com.huawei.hms.support.d.b */
/* loaded from: classes.dex */
public class LogAdaptor {

    /* renamed from: a */
    private static final LogNode f16284a = new LogCatNode();

    /* renamed from: b */
    private int f16285b = 4;

    /* renamed from: c */
    private String f16286c;

    /* renamed from: a */
    public boolean m7974a(int i) {
        return i >= this.f16285b;
    }

    /* renamed from: a */
    public void m7972a(int i, String str, String str2, Throwable th) {
        if (m7974a(i)) {
            LogRecord b = m7971b(i, str, str2, th);
            LogNode cVar = f16284a;
            cVar.mo7966a(b.m7965a() + b.m7960b(), i, str, str2 + '\n' + Log.getStackTraceString(th));
        }
    }

    /* renamed from: a */
    public void m7973a(int i, String str, String str2) {
        if (m7974a(i)) {
            LogRecord b = m7971b(i, str, str2, null);
            f16284a.mo7966a(b.m7965a() + b.m7960b(), i, str, str2);
        }
    }

    /* renamed from: b */
    private LogRecord m7971b(int i, String str, String str2, Throwable th) {
        LogRecord dVar = new LogRecord(8, this.f16286c, i, str);
        dVar.m7963a((LogRecord) str2);
        dVar.m7961a(th);
        return dVar;
    }
}
