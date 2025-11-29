package com.crashlytics.android.answers;

/* renamed from: com.crashlytics.android.answers.af */
/* loaded from: classes2.dex */
public class C4130af extends AbstractC4126ab<C4130af> {

    /* renamed from: a */
    static final String f12046a = "rating";

    /* renamed from: b */
    static final String f12047b = "contentId";

    /* renamed from: c */
    static final String f12048c = "contentName";

    /* renamed from: d */
    static final String f12049d = "contentType";

    /* renamed from: e */
    static final String f12050e = "rating";

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.crashlytics.android.answers.AbstractC4126ab
    /* renamed from: a */
    public String mo56724a() {
        return "rating";
    }

    /* renamed from: a */
    public C4130af m56850a(String str) {
        this.f12034l.m56797a("contentId", str);
        return this;
    }

    /* renamed from: b */
    public C4130af m56849b(String str) {
        this.f12034l.m56797a(f12048c, str);
        return this;
    }

    /* renamed from: c */
    public C4130af m56848c(String str) {
        this.f12034l.m56797a(f12049d, str);
        return this;
    }

    /* renamed from: a */
    public C4130af m56851a(int i) {
        this.f12034l.m56799a("rating", (Number) Integer.valueOf(i));
        return this;
    }
}
