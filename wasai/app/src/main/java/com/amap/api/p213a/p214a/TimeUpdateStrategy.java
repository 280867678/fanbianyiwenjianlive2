package com.amap.api.p213a.p214a;

import android.content.Context;
import android.text.TextUtils;

/* renamed from: com.amap.api.a.a.jz */
/* loaded from: classes.dex */
public class TimeUpdateStrategy extends UpdateStrategy {

    /* renamed from: b */
    private int f10386b;

    /* renamed from: c */
    private long f10387c;

    /* renamed from: d */
    private String f10388d;

    /* renamed from: e */
    private Context f10389e;

    public TimeUpdateStrategy(Context context, int i, String str, UpdateStrategy kaVar) {
        super(kaVar);
        this.f10386b = i;
        this.f10388d = str;
        this.f10389e = context;
    }

    @Override // com.amap.api.p213a.p214a.UpdateStrategy
    /* renamed from: a */
    protected boolean mo14320a() {
        if (this.f10387c == 0) {
            this.f10387c = m14327a(this.f10388d);
        }
        return System.currentTimeMillis() - this.f10387c >= ((long) this.f10386b);
    }

    @Override // com.amap.api.p213a.p214a.UpdateStrategy
    /* renamed from: a */
    public void mo14324a(boolean z) {
        super.mo14324a(z);
        if (z) {
            m14326a(this.f10388d, System.currentTimeMillis());
        }
    }

    /* renamed from: a */
    private void m14326a(String str, long j) {
        this.f10387c = j;
        Log.m14828a(this.f10389e, str, String.valueOf(j));
    }

    /* renamed from: a */
    private long m14327a(String str) {
        String a = Log.m14829a(this.f10389e, str);
        if (TextUtils.isEmpty(a)) {
            return 0L;
        }
        return Long.parseLong(a);
    }
}
