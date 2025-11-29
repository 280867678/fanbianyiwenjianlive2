package com.google.zxing.p253d.p254a.p255a.p256a;

/* renamed from: com.google.zxing.d.a.a.a.o */
/* loaded from: classes2.dex */
final class DecodedInformation extends DecodedObject {

    /* renamed from: a */
    private final String f26009a;

    /* renamed from: b */
    private final int f26010b;

    /* renamed from: c */
    private final boolean f26011c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public DecodedInformation(int i, String str) {
        super(i);
        this.f26009a = str;
        this.f26011c = false;
        this.f26010b = 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public DecodedInformation(int i, String str, int i2) {
        super(i);
        this.f26011c = true;
        this.f26010b = i2;
        this.f26009a = str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public String m15557a() {
        return this.f26009a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public boolean m15556b() {
        return this.f26011c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public int m15555c() {
        return this.f26010b;
    }
}
