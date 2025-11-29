package com.google.zxing.oned.rss.expanded.decoders;

/* renamed from: com.google.zxing.oned.rss.expanded.decoders.n */
/* loaded from: classes4.dex */
final class C7158n extends AbstractC7160p {

    /* renamed from: a */
    private final String f23570a;

    /* renamed from: b */
    private final int f23571b;

    /* renamed from: c */
    private final boolean f23572c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7158n(int i, String str) {
        super(i);
        this.f23570a = str;
        this.f23572c = false;
        this.f23571b = 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7158n(int i, String str, int i2) {
        super(i);
        this.f23572c = true;
        this.f23571b = i2;
        this.f23570a = str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public String m46411a() {
        return this.f23570a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public boolean m46410b() {
        return this.f23572c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public int m46409c() {
        return this.f23571b;
    }
}
