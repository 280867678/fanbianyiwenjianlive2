package com.crashlytics.android.core;

import android.content.Context;
import io.fabric.sdk.android.services.common.CommonUtils;
import io.fabric.sdk.android.services.settings.p;

/* compiled from: DialogStringResolver.java */
/* loaded from: classes.dex */
class v {
    private final Context a;
    private final p b;

    public v(Context context, p pVar) {
        this.a = context;
        this.b = pVar;
    }

    public String a() {
        return a("com.crashlytics.CrashSubmissionAlwaysSendTitle", this.b.g);
    }

    public String b() {
        return a("com.crashlytics.CrashSubmissionCancelTitle", this.b.e);
    }

    public String c() {
        return a("com.crashlytics.CrashSubmissionPromptMessage", this.b.b);
    }

    public String d() {
        return a("com.crashlytics.CrashSubmissionSendTitle", this.b.c);
    }

    public String e() {
        return a("com.crashlytics.CrashSubmissionPromptTitle", this.b.a);
    }

    private String a(String str, String str2) {
        return b(CommonUtils.b(this.a, str), str2);
    }

    private String b(String str, String str2) {
        return a(str) ? str2 : str;
    }

    private boolean a(String str) {
        return str == null || str.length() == 0;
    }
}
