package com.google.zxing.s.c0.g.e;

/* compiled from: DecodedInformation.java */
/* loaded from: classes2.dex */
final class o extends q {

    /* renamed from: b  reason: collision with root package name */
    private final String f7593b;

    /* renamed from: c  reason: collision with root package name */
    private final int f7594c;

    /* renamed from: d  reason: collision with root package name */
    private final boolean f7595d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public o(int i, String str) {
        super(i);
        this.f7593b = str;
        this.f7595d = false;
        this.f7594c = 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String b() {
        return this.f7593b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int c() {
        return this.f7594c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean d() {
        return this.f7595d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public o(int i, String str, int i2) {
        super(i);
        this.f7595d = true;
        this.f7594c = i2;
        this.f7593b = str;
    }
}
