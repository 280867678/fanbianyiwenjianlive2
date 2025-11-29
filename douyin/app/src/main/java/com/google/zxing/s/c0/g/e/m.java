package com.google.zxing.s.c0.g.e;

/* compiled from: CurrentParsingState.java */
/* loaded from: classes2.dex */
final class m {

    /* renamed from: a  reason: collision with root package name */
    private int f7589a = 0;

    /* renamed from: b  reason: collision with root package name */
    private a f7590b = a.NUMERIC;

    /* compiled from: CurrentParsingState.java */
    /* loaded from: classes2.dex */
    private enum a {
        NUMERIC,
        ALPHA,
        ISO_IEC_646
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int a() {
        return this.f7589a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(int i) {
        this.f7589a = i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean c() {
        return this.f7590b == a.ISO_IEC_646;
    }

    boolean d() {
        return this.f7590b == a.NUMERIC;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void e() {
        this.f7590b = a.ALPHA;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void f() {
        this.f7590b = a.ISO_IEC_646;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void g() {
        this.f7590b = a.NUMERIC;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(int i) {
        this.f7589a += i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean b() {
        return this.f7590b == a.ALPHA;
    }
}
