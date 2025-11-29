package com.xiaomi.push;

/* renamed from: com.xiaomi.push.bd */
/* loaded from: classes2.dex */
public class C6334bd implements AbstractC6336bf {

    /* renamed from: a */
    private final String f24085a;

    /* renamed from: b */
    private final String f24086b;

    public C6334bd(String str, String str2) {
        if (str != null) {
            this.f24085a = str;
            this.f24086b = str2;
            return;
        }
        throw new IllegalArgumentException("Name may not be null");
    }

    @Override // com.xiaomi.push.AbstractC6336bf
    /* renamed from: a */
    public String mo2580a() {
        return this.f24085a;
    }

    @Override // com.xiaomi.push.AbstractC6336bf
    /* renamed from: b */
    public String mo2579b() {
        return this.f24086b;
    }
}
