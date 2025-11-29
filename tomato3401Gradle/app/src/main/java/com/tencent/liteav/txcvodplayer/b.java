package com.tencent.liteav.txcvodplayer;

import android.view.View;
import java.lang.ref.WeakReference;

/* compiled from: MeasureHelper.java */
/* loaded from: classes3.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    private WeakReference<View> f1485a;

    /* renamed from: b  reason: collision with root package name */
    private int f1486b;
    private int c;
    private int d;
    private int e;
    private int f;
    private int g;
    private int h;
    private int i = 0;

    public b(View view) {
        this.f1485a = new WeakReference<>(view);
    }

    public void a(int i, int i2) {
        this.f1486b = i;
        this.c = i2;
    }

    public void b(int i, int i2) {
        this.d = i;
        this.e = i2;
    }

    public void a(int i) {
        this.f = i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x00ae, code lost:
        if (r4 != false) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00b1, code lost:
        if (r4 != false) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00b3, code lost:
        r12 = (int) (r0 / r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00b7, code lost:
        r11 = (int) (r3 * r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00f7, code lost:
        if (r1 > r11) goto L77;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void c(int i, int i2) {
        int i3;
        float f;
        int i4;
        int i5 = this.f;
        if (i5 == 90 || i5 == 270) {
            i2 = i;
            i = i2;
        }
        i = View.getDefaultSize(this.f1486b, i);
        i2 = View.getDefaultSize(this.c, i2);
        if (this.i != 3) {
            if (this.f1486b > 0 && this.c > 0) {
                int mode = View.MeasureSpec.getMode(i);
                i = View.MeasureSpec.getSize(i);
                int mode2 = View.MeasureSpec.getMode(i2);
                i2 = View.MeasureSpec.getSize(i2);
                if (mode == Integer.MIN_VALUE && mode2 == Integer.MIN_VALUE) {
                    float f2 = i;
                    float f3 = i2;
                    float f4 = f2 / f3;
                    int i6 = this.i;
                    if (i6 == 4) {
                        int i7 = this.f;
                        f = (i7 == 90 || i7 == 270) ? 0.5625f : 1.7777778f;
                    } else if (i6 != 5) {
                        f = this.f1486b / this.c;
                        int i8 = this.d;
                        if (i8 > 0 && (i4 = this.e) > 0) {
                            f = (f * i8) / i4;
                        }
                    } else {
                        int i9 = this.f;
                        f = (i9 == 90 || i9 == 270) ? 0.75f : 1.3333334f;
                    }
                    boolean z = f > f4;
                    int i10 = this.i;
                    if (i10 != 0) {
                        if (i10 != 1) {
                            if (!(i10 == 4 || i10 == 5)) {
                                if (z) {
                                    i = Math.min(this.f1486b, i);
                                    i2 = (int) (i / f);
                                } else {
                                    int min = Math.min(this.c, i2);
                                    i = (int) (min * f);
                                    i2 = min;
                                }
                            }
                        }
                    }
                } else if (mode == 1073741824 && mode2 == 1073741824) {
                    int i11 = this.f1486b;
                    int i12 = i11 * i2;
                    int i13 = this.c;
                    if (i12 < i * i13) {
                        i = (i11 * i2) / i13;
                    } else if (i11 * i2 > i * i13) {
                        i2 = (i13 * i) / i11;
                    }
                } else if (mode == 1073741824) {
                    int i14 = (this.c * i) / this.f1486b;
                    if (mode2 != Integer.MIN_VALUE || i14 <= i2) {
                        i2 = i14;
                    }
                } else if (mode2 == 1073741824) {
                    i3 = (this.f1486b * i2) / this.c;
                    if (mode == Integer.MIN_VALUE) {
                    }
                    i = i3;
                } else {
                    i3 = this.f1486b;
                    int i15 = this.c;
                    if (mode2 != Integer.MIN_VALUE || i15 <= i2) {
                        i2 = i15;
                    } else {
                        i3 = (i3 * i2) / i15;
                    }
                    if (mode == Integer.MIN_VALUE && i3 > i) {
                        i2 = (this.c * i) / this.f1486b;
                    }
                    i = i3;
                }
            }
        }
        this.g = i;
        this.h = i2;
    }

    public int a() {
        return this.g;
    }

    public int b() {
        return this.h;
    }

    public void b(int i) {
        this.i = i;
    }
}
