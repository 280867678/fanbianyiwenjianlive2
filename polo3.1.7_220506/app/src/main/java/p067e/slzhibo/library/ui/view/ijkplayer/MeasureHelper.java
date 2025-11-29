package p067e.slzhibo.library.ui.view.ijkplayer;

import android.view.View;
import java.lang.ref.WeakReference;

/* renamed from: e.t.a.h.f.f.c */
/* loaded from: classes2.dex */
public final class MeasureHelper {

    /* renamed from: a */
    public int f18977a;

    /* renamed from: b */
    public int f18978b;

    /* renamed from: c */
    public int f18979c;

    /* renamed from: d */
    public int f18980d;

    /* renamed from: e */
    public int f18981e;

    /* renamed from: f */
    public int f18982f;

    /* renamed from: g */
    public int f18983g;

    /* renamed from: h */
    public int f18984h = 0;

    public MeasureHelper(View view) {
        new WeakReference(view);
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x00ae, code lost:
        if (r4 != false) goto L_0x00b7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00b1, code lost:
        if (r4 != false) goto L_0x00b3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00b3, code lost:
        r12 = (int) (r0 / r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00b7, code lost:
        r11 = (int) (r3 * r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00f7, code lost:
        if (r1 > r11) goto L_0x0117;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m3183a(int i, int i2) {
        float f;
        int i3;
        int i4 = this.f18981e;
        if (i4 == 90 || i4 == 270) {
            i2 = i;
            i = i2;
        }
        i = View.getDefaultSize(this.f18977a, i);
        i2 = View.getDefaultSize(this.f18978b, i2);
        if (this.f18984h != 3) {
            if (this.f18977a > 0 && this.f18978b > 0) {
                int mode = View.MeasureSpec.getMode(i);
                i = View.MeasureSpec.getSize(i);
                int mode2 = View.MeasureSpec.getMode(i2);
                i2 = View.MeasureSpec.getSize(i2);
                if (mode == Integer.MIN_VALUE && mode2 == Integer.MIN_VALUE) {
                    float f2 = i;
                    float f3 = i2;
                    float f4 = f2 / f3;
                    int i5 = this.f18984h;
                    if (i5 == 4) {
                        int i6 = this.f18981e;
                        f = (i6 == 90 || i6 == 270) ? 0.5625f : 1.7777778f;
                    } else if (i5 != 5) {
                        f = this.f18977a / this.f18978b;
                        int i7 = this.f18979c;
                        if (i7 > 0 && (i3 = this.f18980d) > 0) {
                            f = (f * i7) / i3;
                        }
                    } else {
                        int i8 = this.f18981e;
                        f = (i8 == 90 || i8 == 270) ? 0.75f : 1.3333334f;
                    }
                    boolean z = f > f4;
                    int i9 = this.f18984h;
                    if (i9 != 0) {
                        if (i9 != 1) {
                            if (!(i9 == 4 || i9 == 5)) {
                                if (z) {
                                    i = Math.min(this.f18977a, i);
                                    i2 = (int) (i / f);
                                } else {
                                    int min = Math.min(this.f18978b, i2);
                                    i = (int) (min * f);
                                    i2 = min;
                                }
                            }
                        }
                    }
                } else if (mode == 1073741824 && mode2 == 1073741824) {
                    int i10 = this.f18977a;
                    int i11 = i10 * i2;
                    int i12 = this.f18978b;
                    if (i11 < i * i12) {
                        i = (i10 * i2) / i12;
                    } else if (i10 * i2 > i * i12) {
                        i2 = (i12 * i) / i10;
                    }
                } else if (mode == 1073741824) {
                    int i13 = (this.f18978b * i) / this.f18977a;
                    if (mode2 != Integer.MIN_VALUE || i13 <= i2) {
                        i2 = i13;
                    }
                } else if (mode2 == 1073741824) {
                    i = (this.f18977a * i2) / this.f18978b;
                    if (mode == Integer.MIN_VALUE) {
                    }
                } else {
                    i = this.f18977a;
                    int i14 = this.f18978b;
                    if (mode2 != Integer.MIN_VALUE || i14 <= i2) {
                        i2 = i14;
                    } else {
                        i = (i * i2) / i14;
                    }
                    if (mode == Integer.MIN_VALUE && i > i) {
                        i2 = (this.f18978b * i) / this.f18977a;
                    }
                }
            }
        }
        this.f18982f = i;
        this.f18983g = i2;
    }

    /* renamed from: b */
    public void m3180b(int i, int i2) {
        this.f18979c = i;
        this.f18980d = i2;
    }

    /* renamed from: c */
    public void m3179c(int i, int i2) {
        this.f18977a = i;
        this.f18978b = i2;
    }

    /* renamed from: b */
    public void m3181b(int i) {
        this.f18981e = i;
    }

    /* renamed from: b */
    public int m3182b() {
        return this.f18982f;
    }

    /* renamed from: a */
    public int m3185a() {
        return this.f18983g;
    }

    /* renamed from: a */
    public void m3184a(int i) {
        this.f18984h = i;
    }
}
