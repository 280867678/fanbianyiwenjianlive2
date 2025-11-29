package com.crashlytics.android.answers;

import com.tencent.bugly.Bugly;

/* renamed from: com.crashlytics.android.answers.y */
/* loaded from: classes2.dex */
public class C4175y extends AbstractC4126ab<C4175y> {

    /* renamed from: a */
    static final String f12218a = "levelEnd";

    /* renamed from: b */
    static final String f12219b = "levelName";

    /* renamed from: c */
    static final String f12220c = "score";

    /* renamed from: d */
    static final String f12221d = "success";

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.crashlytics.android.answers.AbstractC4126ab
    /* renamed from: a */
    public String mo56724a() {
        return f12218a;
    }

    /* renamed from: a */
    public C4175y m56726a(String str) {
        this.f12034l.m56797a(f12219b, str);
        return this;
    }

    /* renamed from: a */
    public C4175y m56727a(Number number) {
        this.f12034l.m56799a(f12220c, number);
        return this;
    }

    /* renamed from: a */
    public C4175y m56725a(boolean z) {
        this.f12034l.m56797a("success", z ? "true" : Bugly.SDK_IS_DEV);
        return this;
    }
}
