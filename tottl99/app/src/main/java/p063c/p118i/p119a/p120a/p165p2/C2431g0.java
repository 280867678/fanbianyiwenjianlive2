package p063c.p118i.p119a.p120a.p165p2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* renamed from: c.i.a.a.p2.g0 */
/* loaded from: classes.dex */
public class C2431g0 {

    /* renamed from: a */
    private static final Comparator<C2433b> f10414a = C2420c.f10399a;

    /* renamed from: b */
    private static final Comparator<C2433b> f10415b = C2422d.f10404a;

    /* renamed from: c */
    private final int f10416c;

    /* renamed from: g */
    private int f10420g;

    /* renamed from: h */
    private int f10421h;

    /* renamed from: i */
    private int f10422i;

    /* renamed from: e */
    private final C2433b[] f10418e = new C2433b[5];

    /* renamed from: d */
    private final ArrayList<C2433b> f10417d = new ArrayList<>();

    /* renamed from: f */
    private int f10419f = -1;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.a.a.p2.g0$b */
    /* loaded from: classes.dex */
    public static class C2433b {

        /* renamed from: a */
        public int f10423a;

        /* renamed from: b */
        public int f10424b;

        /* renamed from: c */
        public float f10425c;

        private C2433b() {
        }
    }

    public C2431g0(int i) {
        this.f10416c = i;
    }

    /* renamed from: b */
    private void m11778b() {
        if (this.f10419f != 1) {
            Collections.sort(this.f10417d, f10414a);
            this.f10419f = 1;
        }
    }

    /* renamed from: c */
    private void m11779c() {
        if (this.f10419f != 0) {
            Collections.sort(this.f10417d, f10415b);
            this.f10419f = 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public static /* synthetic */ int m11780e(C2433b c2433b, C2433b c2433b2) {
        return c2433b.f10423a - c2433b2.f10423a;
    }

    /* renamed from: a */
    public void mo8920a(int i, float f) {
        C2433b c2433b;
        int i2;
        C2433b c2433b2;
        int i3;
        m11778b();
        int i4 = this.f10422i;
        if (i4 > 0) {
            C2433b[] c2433bArr = this.f10418e;
            int i5 = i4 - 1;
            this.f10422i = i5;
            c2433b = c2433bArr[i5];
        } else {
            c2433b = new C2433b();
        }
        int i6 = this.f10420g;
        this.f10420g = i6 + 1;
        c2433b.f10423a = i6;
        c2433b.f10424b = i;
        c2433b.f10425c = f;
        this.f10417d.add(c2433b);
        int i7 = this.f10421h + i;
        while (true) {
            this.f10421h = i7;
            while (true) {
                int i8 = this.f10421h;
                int i9 = this.f10416c;
                if (i8 <= i9) {
                    return;
                }
                i2 = i8 - i9;
                c2433b2 = this.f10417d.get(0);
                i3 = c2433b2.f10424b;
                if (i3 <= i2) {
                    this.f10421h -= i3;
                    this.f10417d.remove(0);
                    int i10 = this.f10422i;
                    if (i10 < 5) {
                        C2433b[] c2433bArr2 = this.f10418e;
                        this.f10422i = i10 + 1;
                        c2433bArr2[i10] = c2433b2;
                    }
                }
            }
            c2433b2.f10424b = i3 - i2;
            i7 = this.f10421h - i2;
        }
    }

    /* renamed from: d */
    public float mo8921d(float f) {
        m11779c();
        float f2 = f * this.f10421h;
        int i = 0;
        for (int i2 = 0; i2 < this.f10417d.size(); i2++) {
            C2433b c2433b = this.f10417d.get(i2);
            i += c2433b.f10424b;
            if (i >= f2) {
                return c2433b.f10425c;
            }
        }
        if (this.f10417d.isEmpty()) {
            return Float.NaN;
        }
        ArrayList<C2433b> arrayList = this.f10417d;
        return arrayList.get(arrayList.size() - 1).f10425c;
    }

    /* renamed from: g */
    public void mo8922g() {
        this.f10417d.clear();
        this.f10419f = -1;
        this.f10420g = 0;
        this.f10421h = 0;
    }
}
