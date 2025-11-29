package com.google.zxing.p253d.p254a.p255a.p256a;

import com.google.zxing.FormatException;

/* renamed from: com.google.zxing.d.a.a.a.p */
/* loaded from: classes2.dex */
final class DecodedNumeric extends DecodedObject {

    /* renamed from: a */
    static final int f26012a = 10;

    /* renamed from: b */
    private final int f26013b;

    /* renamed from: c */
    private final int f26014c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public DecodedNumeric(int i, int i2, int i3) throws FormatException {
        super(i);
        if (i2 < 0 || i2 > 10 || i3 < 0 || i3 > 10) {
            throw FormatException.getFormatInstance();
        }
        this.f26013b = i2;
        this.f26014c = i3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public int m15554a() {
        return this.f26013b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public int m15553b() {
        return this.f26014c;
    }

    /* renamed from: c */
    int m15552c() {
        return (this.f26013b * 10) + this.f26014c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public boolean m15551d() {
        return this.f26013b == 10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public boolean m15550e() {
        return this.f26014c == 10;
    }

    /* renamed from: f */
    boolean m15549f() {
        return this.f26013b == 10 || this.f26014c == 10;
    }
}
