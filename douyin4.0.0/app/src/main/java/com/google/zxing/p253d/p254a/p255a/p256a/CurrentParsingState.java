package com.google.zxing.p253d.p254a.p255a.p256a;

/* renamed from: com.google.zxing.d.a.a.a.m */
/* loaded from: classes2.dex */
final class CurrentParsingState {

    /* renamed from: a */
    private int f26001a = 0;

    /* renamed from: b */
    private EnumC4631a f26002b = EnumC4631a.NUMERIC;

    /* compiled from: CurrentParsingState.java */
    /* renamed from: com.google.zxing.d.a.a.a.m$a */
    /* loaded from: classes2.dex */
    private enum EnumC4631a {
        NUMERIC,
        ALPHA,
        ISO_IEC_646
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public int m15568a() {
        return this.f26001a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m15567a(int i) {
        this.f26001a = i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m15565b(int i) {
        this.f26001a += i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public boolean m15566b() {
        return this.f26002b == EnumC4631a.ALPHA;
    }

    /* renamed from: c */
    boolean m15564c() {
        return this.f26002b == EnumC4631a.NUMERIC;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public boolean m15563d() {
        return this.f26002b == EnumC4631a.ISO_IEC_646;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public void m15562e() {
        this.f26002b = EnumC4631a.NUMERIC;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public void m15561f() {
        this.f26002b = EnumC4631a.ALPHA;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public void m15560g() {
        this.f26002b = EnumC4631a.ISO_IEC_646;
    }
}
