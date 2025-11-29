package com.crashlytics.android.answers;

/* renamed from: com.crashlytics.android.answers.aa */
/* loaded from: classes2.dex */
public class C4125aa extends AbstractC4126ab<C4125aa> {

    /* renamed from: a */
    static final String f12031a = "login";

    /* renamed from: b */
    static final String f12032b = "method";

    /* renamed from: c */
    static final String f12033c = "success";

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.crashlytics.android.answers.AbstractC4126ab
    /* renamed from: a */
    public String mo56724a() {
        return f12031a;
    }

    /* renamed from: a */
    public C4125aa m56862a(String str) {
        this.f12034l.m56797a("method", str);
        return this;
    }

    /* renamed from: a */
    public C4125aa m56861a(boolean z) {
        this.f12034l.m56797a("success", Boolean.toString(z));
        return this;
    }
}
