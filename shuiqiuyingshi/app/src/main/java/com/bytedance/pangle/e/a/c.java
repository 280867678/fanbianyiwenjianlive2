package com.bytedance.pangle.e.a;

/* loaded from: classes7.dex */
final class c {

    /* renamed from: a  reason: collision with root package name */
    int[] f917a = new int[32];

    /* renamed from: b  reason: collision with root package name */
    int f918b;
    int c;

    public final void a() {
        b();
        int i = this.f918b;
        int[] iArr = this.f917a;
        iArr[i] = 0;
        iArr[i + 1] = 0;
        this.f918b = i + 2;
        this.c++;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void b() {
        int[] iArr = this.f917a;
        int length = iArr.length;
        int i = this.f918b;
        int i2 = length - i;
        if (i2 <= 2) {
            int[] iArr2 = new int[(iArr.length + i2) * 2];
            System.arraycopy(iArr, 0, iArr2, 0, i);
            this.f917a = iArr2;
        }
    }
}
