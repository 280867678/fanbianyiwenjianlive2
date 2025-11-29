package p063c.p118i.p119a.p120a.p165p2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* renamed from: c.i.a.a.p2.g0 */
/* loaded from: classes.dex */
public class C2449g0 {

    /* renamed from: a */
    private static final Comparator<C2451b> f10420a = C2438c.f10405a;

    /* renamed from: b */
    private static final Comparator<C2451b> f10421b = C2440d.f10410a;

    /* renamed from: c */
    private final int f10422c;

    /* renamed from: g */
    private int f10426g;

    /* renamed from: h */
    private int f10427h;

    /* renamed from: i */
    private int f10428i;

    /* renamed from: e */
    private final C2451b[] f10424e = new C2451b[5];

    /* renamed from: d */
    private final ArrayList<C2451b> f10423d = new ArrayList<>();

    /* renamed from: f */
    private int f10425f = -1;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.a.a.p2.g0$b */
    /* loaded from: classes.dex */
    public static class C2451b {

        /* renamed from: a */
        public int f10429a;

        /* renamed from: b */
        public int f10430b;

        /* renamed from: c */
        public float f10431c;

        private C2451b() {
        }
    }

    public C2449g0(int i) {
        this.f10422c = i;
    }

    /* renamed from: b */
    private void m17547b() {
        if (this.f10425f != 1) {
            Collections.sort(this.f10423d, f10420a);
            this.f10425f = 1;
        }
    }

    /* renamed from: c */
    private void m17546c() {
        if (this.f10425f != 0) {
            Collections.sort(this.f10423d, f10421b);
            this.f10425f = 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public static /* synthetic */ int m17544e(C2451b c2451b, C2451b c2451b2) {
        return c2451b.f10429a - c2451b2.f10429a;
    }

    /* renamed from: a */
    public void m17548a(int i, float f) {
        C2451b c2451b;
        int i2;
        C2451b c2451b2;
        int i3;
        m17547b();
        int i4 = this.f10428i;
        if (i4 > 0) {
            C2451b[] c2451bArr = this.f10424e;
            int i5 = i4 - 1;
            this.f10428i = i5;
            c2451b = c2451bArr[i5];
        } else {
            c2451b = new C2451b();
        }
        int i6 = this.f10426g;
        this.f10426g = i6 + 1;
        c2451b.f10429a = i6;
        c2451b.f10430b = i;
        c2451b.f10431c = f;
        this.f10423d.add(c2451b);
        int i7 = this.f10427h + i;
        while (true) {
            this.f10427h = i7;
            while (true) {
                int i8 = this.f10427h;
                int i9 = this.f10422c;
                if (i8 <= i9) {
                    return;
                }
                i2 = i8 - i9;
                c2451b2 = this.f10423d.get(0);
                i3 = c2451b2.f10430b;
                if (i3 <= i2) {
                    this.f10427h -= i3;
                    this.f10423d.remove(0);
                    int i10 = this.f10428i;
                    if (i10 < 5) {
                        C2451b[] c2451bArr2 = this.f10424e;
                        this.f10428i = i10 + 1;
                        c2451bArr2[i10] = c2451b2;
                    }
                }
            }
            c2451b2.f10430b = i3 - i2;
            i7 = this.f10427h - i2;
        }
    }

    /* renamed from: d */
    public float m17545d(float f) {
        m17546c();
        float f2 = f * this.f10427h;
        int i = 0;
        for (int i2 = 0; i2 < this.f10423d.size(); i2++) {
            C2451b c2451b = this.f10423d.get(i2);
            i += c2451b.f10430b;
            if (i >= f2) {
                return c2451b.f10431c;
            }
        }
        if (this.f10423d.isEmpty()) {
            return Float.NaN;
        }
        ArrayList<C2451b> arrayList = this.f10423d;
        return arrayList.get(arrayList.size() - 1).f10431c;
    }

    /* renamed from: g */
    public void m17542g() {
        this.f10423d.clear();
        this.f10425f = -1;
        this.f10426g = 0;
        this.f10427h = 0;
    }
}
