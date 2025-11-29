package p063c.p120j.p121a.p122a.p167p2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* renamed from: c.j.a.a.p2.g0 */
/* loaded from: classes.dex */
public class C2473g0 {

    /* renamed from: a */
    private static final Comparator<C2475b> f10448a = C2462c.f10433a;

    /* renamed from: b */
    private static final Comparator<C2475b> f10449b = C2464d.f10438a;

    /* renamed from: c */
    private final int f10450c;

    /* renamed from: g */
    private int f10454g;

    /* renamed from: h */
    private int f10455h;

    /* renamed from: i */
    private int f10456i;

    /* renamed from: e */
    private final C2475b[] f10452e = new C2475b[5];

    /* renamed from: d */
    private final ArrayList<C2475b> f10451d = new ArrayList<>();

    /* renamed from: f */
    private int f10453f = -1;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.j.a.a.p2.g0$b */
    /* loaded from: classes.dex */
    public static class C2475b {

        /* renamed from: a */
        public int f10457a;

        /* renamed from: b */
        public int f10458b;

        /* renamed from: c */
        public float f10459c;

        private C2475b() {
        }
    }

    public C2473g0(int i) {
        this.f10450c = i;
    }

    /* renamed from: b */
    private void m18554b() {
        if (this.f10453f != 1) {
            Collections.sort(this.f10451d, f10448a);
            this.f10453f = 1;
        }
    }

    /* renamed from: c */
    private void m18553c() {
        if (this.f10453f != 0) {
            Collections.sort(this.f10451d, f10449b);
            this.f10453f = 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public static /* synthetic */ int m18551e(C2475b c2475b, C2475b c2475b2) {
        return c2475b.f10457a - c2475b2.f10457a;
    }

    /* renamed from: a */
    public void m18555a(int i, float f) {
        C2475b c2475b;
        int i2;
        C2475b c2475b2;
        int i3;
        m18554b();
        int i4 = this.f10456i;
        if (i4 > 0) {
            C2475b[] c2475bArr = this.f10452e;
            int i5 = i4 - 1;
            this.f10456i = i5;
            c2475b = c2475bArr[i5];
        } else {
            c2475b = new C2475b();
        }
        int i6 = this.f10454g;
        this.f10454g = i6 + 1;
        c2475b.f10457a = i6;
        c2475b.f10458b = i;
        c2475b.f10459c = f;
        this.f10451d.add(c2475b);
        int i7 = this.f10455h + i;
        while (true) {
            this.f10455h = i7;
            while (true) {
                int i8 = this.f10455h;
                int i9 = this.f10450c;
                if (i8 <= i9) {
                    return;
                }
                i2 = i8 - i9;
                c2475b2 = this.f10451d.get(0);
                i3 = c2475b2.f10458b;
                if (i3 <= i2) {
                    this.f10455h -= i3;
                    this.f10451d.remove(0);
                    int i10 = this.f10456i;
                    if (i10 < 5) {
                        C2475b[] c2475bArr2 = this.f10452e;
                        this.f10456i = i10 + 1;
                        c2475bArr2[i10] = c2475b2;
                    }
                }
            }
            c2475b2.f10458b = i3 - i2;
            i7 = this.f10455h - i2;
        }
    }

    /* renamed from: d */
    public float m18552d(float f) {
        m18553c();
        float f2 = f * this.f10455h;
        int i = 0;
        for (int i2 = 0; i2 < this.f10451d.size(); i2++) {
            C2475b c2475b = this.f10451d.get(i2);
            i += c2475b.f10458b;
            if (i >= f2) {
                return c2475b.f10459c;
            }
        }
        if (this.f10451d.isEmpty()) {
            return Float.NaN;
        }
        ArrayList<C2475b> arrayList = this.f10451d;
        return arrayList.get(arrayList.size() - 1).f10459c;
    }

    /* renamed from: g */
    public void m18549g() {
        this.f10451d.clear();
        this.f10453f = -1;
        this.f10454g = 0;
        this.f10455h = 0;
    }
}
