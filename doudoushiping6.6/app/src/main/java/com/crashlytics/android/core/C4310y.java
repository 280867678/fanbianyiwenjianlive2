package com.crashlytics.android.core;

import android.content.Context;
import io.fabric.sdk.android.services.common.CommonUtils;
import io.fabric.sdk.android.services.settings.C17712p;

/* renamed from: com.crashlytics.android.core.y */
/* loaded from: classes2.dex */
class C4310y {

    /* renamed from: a */
    private static final String f12606a = "com.crashlytics.CrashSubmissionPromptTitle";

    /* renamed from: b */
    private static final String f12607b = "com.crashlytics.CrashSubmissionPromptMessage";

    /* renamed from: c */
    private static final String f12608c = "com.crashlytics.CrashSubmissionSendTitle";

    /* renamed from: d */
    private static final String f12609d = "com.crashlytics.CrashSubmissionAlwaysSendTitle";

    /* renamed from: e */
    private static final String f12610e = "com.crashlytics.CrashSubmissionCancelTitle";

    /* renamed from: f */
    private final Context f12611f;

    /* renamed from: g */
    private final C17712p f12612g;

    public C4310y(Context context, C17712p pVar) {
        this.f12611f = context;
        this.f12612g = pVar;
    }

    /* renamed from: a */
    public String m56252a() {
        return m56250a(f12606a, this.f12612g.f56237a);
    }

    /* renamed from: b */
    public String m56249b() {
        return m56250a(f12607b, this.f12612g.f56238b);
    }

    /* renamed from: c */
    public String m56247c() {
        return m56250a(f12608c, this.f12612g.f56239c);
    }

    /* renamed from: d */
    public String m56246d() {
        return m56250a(f12609d, this.f12612g.f56243g);
    }

    /* renamed from: e */
    public String m56245e() {
        return m56250a(f12610e, this.f12612g.f56241e);
    }

    /* renamed from: a */
    private String m56250a(String str, String str2) {
        return m56248b(CommonUtils.m17891b(this.f12611f, str), str2);
    }

    /* renamed from: b */
    private String m56248b(String str, String str2) {
        return m56251a(str) ? str2 : str;
    }

    /* renamed from: a */
    private boolean m56251a(String str) {
        return str == null || str.length() == 0;
    }
}
