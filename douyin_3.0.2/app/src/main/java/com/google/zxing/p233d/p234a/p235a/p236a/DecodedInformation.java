package com.google.zxing.p233d.p234a.p235a.p236a;

/* renamed from: com.google.zxing.d.a.a.a.o */
/* loaded from: classes.dex */
final class DecodedInformation extends DecodedObject {

    /* renamed from: a */
    private final String f23983a;

    /* renamed from: b */
    private final int f23984b;

    /* renamed from: c */
    private final boolean f23985c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public DecodedInformation(int i, String str) {
        super(i);
        this.f23983a = str;
        this.f23985c = false;
        this.f23984b = 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public DecodedInformation(int i, String str, int i2) {
        super(i);
        this.f23985c = true;
        this.f23984b = i2;
        this.f23983a = str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public String m12972a() {
        return this.f23983a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public boolean m12971b() {
        return this.f23985c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public int m12970c() {
        return this.f23984b;
    }
}
