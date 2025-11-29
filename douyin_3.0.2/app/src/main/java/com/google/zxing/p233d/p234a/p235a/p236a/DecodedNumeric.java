package com.google.zxing.p233d.p234a.p235a.p236a;

import com.google.zxing.FormatException;

/* renamed from: com.google.zxing.d.a.a.a.p */
/* loaded from: classes.dex */
final class DecodedNumeric extends DecodedObject {

    /* renamed from: a */
    static final int f23986a = 10;

    /* renamed from: b */
    private final int f23987b;

    /* renamed from: c */
    private final int f23988c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public DecodedNumeric(int i, int i2, int i3) throws FormatException {
        super(i);
        if (i2 < 0 || i2 > 10 || i3 < 0 || i3 > 10) {
            throw FormatException.getFormatInstance();
        }
        this.f23987b = i2;
        this.f23988c = i3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public int m12969a() {
        return this.f23987b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public int m12968b() {
        return this.f23988c;
    }

    /* renamed from: c */
    int m12967c() {
        return (this.f23987b * 10) + this.f23988c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public boolean m12966d() {
        return this.f23987b == 10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public boolean m12965e() {
        return this.f23988c == 10;
    }

    /* renamed from: f */
    boolean m12964f() {
        return this.f23987b == 10 || this.f23988c == 10;
    }
}
