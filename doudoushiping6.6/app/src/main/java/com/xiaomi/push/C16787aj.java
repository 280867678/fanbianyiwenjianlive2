package com.xiaomi.push;

/* renamed from: com.xiaomi.push.aj */
/* loaded from: classes5.dex */
public class C16787aj implements AbstractC16789al {

    /* renamed from: a */
    private final String f52746a;

    /* renamed from: b */
    private final String f52747b;

    public C16787aj(String str, String str2) {
        if (str != null) {
            this.f52746a = str;
            this.f52747b = str2;
            return;
        }
        throw new IllegalArgumentException("Name may not be null");
    }

    @Override // com.xiaomi.push.AbstractC16789al
    /* renamed from: a */
    public String mo21413a() {
        return this.f52746a;
    }

    @Override // com.xiaomi.push.AbstractC16789al
    /* renamed from: b */
    public String mo21412b() {
        return this.f52747b;
    }
}
