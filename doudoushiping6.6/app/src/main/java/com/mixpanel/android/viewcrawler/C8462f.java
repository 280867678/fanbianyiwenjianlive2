package com.mixpanel.android.viewcrawler;

import com.xiaomi.mipush.sdk.C16737c;

/* renamed from: com.mixpanel.android.viewcrawler.f */
/* loaded from: classes3.dex */
class C8462f {

    /* renamed from: a */
    public final String f27332a;

    /* renamed from: b */
    public final Class<?> f27333b;

    /* renamed from: c */
    public final C8447a f27334c;

    /* renamed from: d */
    private final String f27335d;

    public C8462f(String str, Class<?> cls, C8447a aVar, String str2) {
        this.f27332a = str;
        this.f27333b = cls;
        this.f27334c = aVar;
        this.f27335d = str2;
    }

    /* renamed from: a */
    public C8447a m42326a(Object[] objArr) throws NoSuchMethodException {
        String str = this.f27335d;
        if (str == null) {
            return null;
        }
        return new C8447a(this.f27333b, str, objArr, Void.TYPE);
    }

    public String toString() {
        return "[PropertyDescription " + this.f27332a + C16737c.f52602r + this.f27333b + ", " + this.f27334c + "/" + this.f27335d + "]";
    }
}
