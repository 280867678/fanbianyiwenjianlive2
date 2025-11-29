package p067e.p170j.p222b.p229p.p231d;

import java.util.Arrays;

/* renamed from: e.j.b.p.d.e */
/* loaded from: classes.dex */
public class DefaultPlacement {

    /* renamed from: a */
    public final CharSequence f16753a;

    /* renamed from: b */
    public final int f16754b;

    /* renamed from: c */
    public final int f16755c;

    /* renamed from: d */
    public final byte[] f16756d;

    public DefaultPlacement(CharSequence charSequence, int i, int i2) {
        this.f16753a = charSequence;
        this.f16755c = i;
        this.f16754b = i2;
        this.f16756d = new byte[i * i2];
        Arrays.fill(this.f16756d, (byte) -1);
    }

    /* renamed from: a */
    public final boolean m5695a(int i, int i2) {
        return this.f16756d[(i2 * this.f16755c) + i] == 1;
    }

    /* renamed from: b */
    public final boolean m5690b(int i, int i2) {
        return this.f16756d[(i2 * this.f16755c) + i] >= 0;
    }

    /* renamed from: c */
    public final void m5689c(int i) {
        m5693a(this.f16754b - 3, 0, i, 1);
        m5693a(this.f16754b - 2, 0, i, 2);
        m5693a(this.f16754b - 1, 0, i, 3);
        m5693a(0, this.f16755c - 2, i, 4);
        m5693a(0, this.f16755c - 1, i, 5);
        m5693a(1, this.f16755c - 1, i, 6);
        m5693a(2, this.f16755c - 1, i, 7);
        m5693a(3, this.f16755c - 1, i, 8);
    }

    /* renamed from: d */
    public final void m5688d(int i) {
        m5693a(this.f16754b - 1, 0, i, 1);
        m5693a(this.f16754b - 1, this.f16755c - 1, i, 2);
        m5693a(0, this.f16755c - 3, i, 3);
        m5693a(0, this.f16755c - 2, i, 4);
        m5693a(0, this.f16755c - 1, i, 5);
        m5693a(1, this.f16755c - 3, i, 6);
        m5693a(1, this.f16755c - 2, i, 7);
        m5693a(1, this.f16755c - 1, i, 8);
    }

    /* renamed from: a */
    public final void m5692a(int i, int i2, boolean z) {
        this.f16756d[(i2 * this.f16755c) + i] = z ? (byte) 1 : (byte) 0;
    }

    /* renamed from: b */
    public final void m5691b(int i) {
        m5693a(this.f16754b - 3, 0, i, 1);
        m5693a(this.f16754b - 2, 0, i, 2);
        m5693a(this.f16754b - 1, 0, i, 3);
        m5693a(0, this.f16755c - 4, i, 4);
        m5693a(0, this.f16755c - 3, i, 5);
        m5693a(0, this.f16755c - 2, i, 6);
        m5693a(0, this.f16755c - 1, i, 7);
        m5693a(1, this.f16755c - 1, i, 8);
    }

    /* renamed from: a */
    public final void m5697a() {
        int i;
        int i2;
        int i3 = 4;
        int i4 = 0;
        int i5 = 0;
        while (true) {
            if (i3 == this.f16754b && i4 == 0) {
                i5++;
                m5696a(i5);
            }
            if (i3 == this.f16754b - 2 && i4 == 0 && this.f16755c % 4 != 0) {
                i5++;
                m5691b(i5);
            }
            if (i3 == this.f16754b - 2 && i4 == 0 && this.f16755c % 8 == 4) {
                i5++;
                m5689c(i5);
            }
            if (i3 == this.f16754b + 4 && i4 == 2 && this.f16755c % 8 == 0) {
                i5++;
                m5688d(i5);
            }
            do {
                if (i3 < this.f16754b && i4 >= 0 && !m5690b(i4, i3)) {
                    i5++;
                    m5694a(i3, i4, i5);
                }
                i3 -= 2;
                i4 += 2;
                if (i3 < 0) {
                    break;
                }
            } while (i4 < this.f16755c);
            int i6 = i3 + 1;
            int i7 = i4 + 3;
            do {
                if (i6 >= 0 && i7 < this.f16755c && !m5690b(i7, i6)) {
                    i5++;
                    m5694a(i6, i7, i5);
                }
                i6 += 2;
                i7 -= 2;
                if (i6 >= this.f16754b) {
                    break;
                }
            } while (i7 >= 0);
            i3 = i6 + 3;
            i4 = i7 + 1;
            i = this.f16754b;
            if (i3 >= i && i4 >= (i2 = this.f16755c)) {
                break;
            }
        }
        if (!m5690b(i2 - 1, i - 1)) {
            m5692a(this.f16755c - 1, this.f16754b - 1, true);
            m5692a(this.f16755c - 2, this.f16754b - 2, true);
        }
    }

    /* renamed from: a */
    public final void m5693a(int i, int i2, int i3, int i4) {
        if (i < 0) {
            int i5 = this.f16754b;
            i += i5;
            i2 += 4 - ((i5 + 4) % 8);
        }
        if (i2 < 0) {
            int i6 = this.f16755c;
            i2 += i6;
            i += 4 - ((i6 + 4) % 8);
        }
        boolean z = true;
        if ((this.f16753a.charAt(i3) & (1 << (8 - i4))) == 0) {
            z = false;
        }
        m5692a(i2, i, z);
    }

    /* renamed from: a */
    public final void m5694a(int i, int i2, int i3) {
        int i4 = i - 2;
        int i5 = i2 - 2;
        m5693a(i4, i5, i3, 1);
        int i6 = i2 - 1;
        m5693a(i4, i6, i3, 2);
        int i7 = i - 1;
        m5693a(i7, i5, i3, 3);
        m5693a(i7, i6, i3, 4);
        m5693a(i7, i2, i3, 5);
        m5693a(i, i5, i3, 6);
        m5693a(i, i6, i3, 7);
        m5693a(i, i2, i3, 8);
    }

    /* renamed from: a */
    public final void m5696a(int i) {
        m5693a(this.f16754b - 1, 0, i, 1);
        m5693a(this.f16754b - 1, 1, i, 2);
        m5693a(this.f16754b - 1, 2, i, 3);
        m5693a(0, this.f16755c - 2, i, 4);
        m5693a(0, this.f16755c - 1, i, 5);
        m5693a(1, this.f16755c - 1, i, 6);
        m5693a(2, this.f16755c - 1, i, 7);
        m5693a(3, this.f16755c - 1, i, 8);
    }
}
