package com.google.zxing.oned.rss.expanded.decoders;

import com.google.zxing.FormatException;

/* renamed from: com.google.zxing.oned.rss.expanded.decoders.o */
/* loaded from: classes4.dex */
final class C7159o extends AbstractC7160p {

    /* renamed from: a */
    static final int f23573a = 10;

    /* renamed from: b */
    private final int f23574b;

    /* renamed from: c */
    private final int f23575c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7159o(int i, int i2, int i3) throws FormatException {
        super(i);
        if (i2 < 0 || i2 > 10 || i3 < 0 || i3 > 10) {
            throw FormatException.getFormatInstance();
        }
        this.f23574b = i2;
        this.f23575c = i3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public int m46408a() {
        return this.f23574b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public int m46407b() {
        return this.f23575c;
    }

    /* renamed from: c */
    int m46406c() {
        return (this.f23574b * 10) + this.f23575c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public boolean m46405d() {
        return this.f23574b == 10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public boolean m46404e() {
        return this.f23575c == 10;
    }
}
