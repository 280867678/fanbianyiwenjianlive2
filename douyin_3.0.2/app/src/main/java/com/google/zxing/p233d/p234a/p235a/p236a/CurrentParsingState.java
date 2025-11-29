package com.google.zxing.p233d.p234a.p235a.p236a;

/* renamed from: com.google.zxing.d.a.a.a.m */
/* loaded from: classes.dex */
final class CurrentParsingState {

    /* renamed from: a */
    private int f23975a = 0;

    /* renamed from: b */
    private EnumC4268a f23976b = EnumC4268a.NUMERIC;

    /* compiled from: CurrentParsingState.java */
    /* renamed from: com.google.zxing.d.a.a.a.m$a */
    /* loaded from: classes.dex */
    private enum EnumC4268a {
        NUMERIC,
        ALPHA,
        ISO_IEC_646
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public int m12983a() {
        return this.f23975a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m12982a(int i) {
        this.f23975a = i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m12980b(int i) {
        this.f23975a += i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public boolean m12981b() {
        return this.f23976b == EnumC4268a.ALPHA;
    }

    /* renamed from: c */
    boolean m12979c() {
        return this.f23976b == EnumC4268a.NUMERIC;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public boolean m12978d() {
        return this.f23976b == EnumC4268a.ISO_IEC_646;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public void m12977e() {
        this.f23976b = EnumC4268a.NUMERIC;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public void m12976f() {
        this.f23976b = EnumC4268a.ALPHA;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public void m12975g() {
        this.f23976b = EnumC4268a.ISO_IEC_646;
    }
}
