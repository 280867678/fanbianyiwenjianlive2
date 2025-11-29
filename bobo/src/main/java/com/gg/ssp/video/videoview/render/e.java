package com.gg.ssp.video.videoview.render;

import android.view.View;
import com.gg.ssp.video.videoview.d.a;

/* compiled from: RenderMeasure */
public final class e {
    private final String a = "RenderMeasure";
    private int b;
    private int c;
    private int d;
    private int e;
    private int f;
    private int g;
    private a h = a.AspectRatio_FIT_PARENT;
    private int i;

    /* JADX WARNING: Code restructure failed: missing block: B:51:0x00d8, code lost:
        if (r2 != false) goto L_0x00e1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x00db, code lost:
        if (r2 != false) goto L_0x00dd;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x00e1, code lost:
        r11 = (int) (r3 * r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:72:0x0121, code lost:
        if (r1 > r11) goto L_0x0141;
     */
    public void a(int i2, int i3) {
        int i4;
        float f2;
        int i5;
        int i6 = this.i;
        if (i6 == 90 || i6 == 270) {
            i3 = i2;
            i2 = i3;
        }
        int defaultSize = View.getDefaultSize(this.b, i2);
        int defaultSize2 = View.getDefaultSize(this.c, i3);
        if (this.h != a.AspectRatio_MATCH_PARENT) {
            if (this.b <= 0 || this.c <= 0) {
                i2 = defaultSize;
                i3 = defaultSize2;
            } else {
                int mode = View.MeasureSpec.getMode(i2);
                i2 = View.MeasureSpec.getSize(i2);
                int mode2 = View.MeasureSpec.getMode(i3);
                i3 = View.MeasureSpec.getSize(i3);
                if (mode == Integer.MIN_VALUE && mode2 == Integer.MIN_VALUE) {
                    float f3 = (float) i2;
                    float f4 = (float) i3;
                    float f5 = f3 / f4;
                    int i7 = f.a[this.h.ordinal()];
                    if (i7 == 1) {
                        int i8 = this.i;
                        f2 = (i8 == 90 || i8 == 270) ? 0.5625f : 1.7777778f;
                    } else if (i7 != 2) {
                        f2 = ((float) this.b) / ((float) this.c);
                        int i9 = this.d;
                        if (i9 > 0 && (i5 = this.e) > 0) {
                            f2 = (f2 * ((float) i9)) / ((float) i5);
                        }
                    } else {
                        int i10 = this.i;
                        f2 = (i10 == 90 || i10 == 270) ? 0.75f : 1.3333334f;
                    }
                    boolean z = f2 > f5;
                    int i11 = f.a[this.h.ordinal()];
                    if (i11 != 1 && i11 != 2 && i11 != 3) {
                        if (i11 != 4) {
                            if (i11 == 6) {
                                i3 = (this.c * i2) / this.b;
                            } else if (i11 == 7) {
                                i2 = (this.b * i3) / this.c;
                            } else if (z) {
                                i2 = Math.min(this.b, i2);
                                i3 = (int) (((float) i2) / f2);
                            } else {
                                int min = Math.min(this.c, i3);
                                i3 = min;
                                i2 = (int) (((float) min) * f2);
                            }
                        }
                    }
                    i3 = (int) (f3 / f2);
                } else if (mode == 1073741824 && mode2 == 1073741824) {
                    int i12 = this.b;
                    int i13 = i12 * i3;
                    int i14 = this.c;
                    if (i13 < i2 * i14) {
                        i2 = (i12 * i3) / i14;
                    } else if (i12 * i3 > i2 * i14) {
                        i3 = (i14 * i2) / i12;
                    }
                } else if (mode == 1073741824) {
                    int i15 = (this.c * i2) / this.b;
                    if (mode2 != Integer.MIN_VALUE || i15 <= i3) {
                        i3 = i15;
                    }
                } else {
                    if (mode2 == 1073741824) {
                        i4 = (this.b * i3) / this.c;
                        if (mode == Integer.MIN_VALUE) {
                        }
                    } else {
                        i4 = this.b;
                        int i16 = this.c;
                        if (mode2 != Integer.MIN_VALUE || i16 <= i3) {
                            i3 = i16;
                        } else {
                            i4 = (i4 * i3) / i16;
                        }
                        if (mode == Integer.MIN_VALUE && i4 > i2) {
                            i3 = (this.c * i2) / this.b;
                        }
                    }
                    i2 = i4;
                }
            }
        }
        this.f = i2;
        this.g = i3;
    }

    public void b(int i2, int i3) {
        this.d = i2;
        this.e = i3;
    }

    public void c(int i2, int i3) {
        a.a("RenderMeasure", "videoWidth = " + i2 + " videoHeight = " + i3);
        this.b = i2;
        this.c = i3;
    }

    public void a(int i2) {
        this.i = i2;
    }

    public void a(a aVar) {
        if (aVar == null) {
            aVar = a.AspectRatio_FIT_PARENT;
        }
        this.h = aVar;
    }

    public int a() {
        return this.f;
    }

    public int b() {
        return this.g;
    }
}
