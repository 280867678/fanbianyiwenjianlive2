package p006b.p021e.p024b;

import java.util.Arrays;
import java.util.Comparator;
import p006b.p021e.p024b.C0935b;

/* renamed from: b.e.b.h */
/* loaded from: classes.dex */
public class C0944h extends C0935b {

    /* renamed from: g */
    private int f5053g = 128;

    /* renamed from: h */
    private C0947i[] f5054h = new C0947i[128];

    /* renamed from: i */
    private C0947i[] f5055i = new C0947i[128];

    /* renamed from: j */
    private int f5056j = 0;

    /* renamed from: k */
    C0946b f5057k = new C0946b(this);

    /* renamed from: l */
    C0937c f5058l;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b.e.b.h$a */
    /* loaded from: classes.dex */
    public class C0945a implements Comparator<C0947i> {
        C0945a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a */
        public int compare(C0947i c0947i, C0947i c0947i2) {
            return c0947i.f5066d - c0947i2.f5066d;
        }
    }

    /* renamed from: b.e.b.h$b */
    /* loaded from: classes.dex */
    class C0946b implements Comparable {

        /* renamed from: a */
        C0947i f5060a;

        /* renamed from: b */
        C0944h f5061b;

        public C0946b(C0944h c0944h) {
            this.f5061b = c0944h;
        }

        /* renamed from: a */
        public boolean mo5521a(C0947i c0947i, float f) {
            boolean z = true;
            if (!this.f5060a.f5064b) {
                for (int i = 0; i < 9; i++) {
                    float f2 = c0947i.f5072j[i];
                    if (f2 != 0.0f) {
                        float f3 = f2 * f;
                        if (Math.abs(f3) < 1.0E-4f) {
                            f3 = 0.0f;
                        }
                        this.f5060a.f5072j[i] = f3;
                    } else {
                        this.f5060a.f5072j[i] = 0.0f;
                    }
                }
                return true;
            }
            for (int i2 = 0; i2 < 9; i2++) {
                float[] fArr = this.f5060a.f5072j;
                fArr[i2] = fArr[i2] + (c0947i.f5072j[i2] * f);
                if (Math.abs(fArr[i2]) < 1.0E-4f) {
                    this.f5060a.f5072j[i2] = 0.0f;
                } else {
                    z = false;
                }
            }
            if (z) {
                C0944h.this.m5326G(this.f5060a);
            }
            return false;
        }

        /* renamed from: b */
        public void mo5522b(C0947i c0947i) {
            this.f5060a = c0947i;
        }

        /* renamed from: c */
        public final boolean mo5523c() {
            for (int i = 8; i >= 0; i--) {
                float f = this.f5060a.f5072j[i];
                if (f > 0.0f) {
                    return false;
                }
                if (f < 0.0f) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.lang.Comparable
        public int compareTo(Object obj) {
            return this.f5060a.f5066d - ((C0947i) obj).f5066d;
        }

        /* renamed from: d */
        public final boolean mo5525d(C0947i c0947i) {
            int i = 8;
            while (true) {
                if (i < 0) {
                    break;
                }
                float f = c0947i.f5072j[i];
                float f2 = this.f5060a.f5072j[i];
                if (f2 == f) {
                    i--;
                } else if (f2 < f) {
                    return true;
                }
            }
            return false;
        }

        /* renamed from: e */
        public void mo5526e() {
            Arrays.fill(this.f5060a.f5072j, 0.0f);
        }

        public String toString() {
            String str = "[ ";
            if (this.f5060a != null) {
                for (int i = 0; i < 9; i++) {
                    str = str + this.f5060a.f5072j[i] + " ";
                }
            }
            return str + "] " + this.f5060a;
        }
    }

    public C0944h(C0937c c0937c) {
        super(c0937c);
        this.f5058l = c0937c;
    }

    /* renamed from: F */
    private final void m5325F(C0947i c0947i) {
        int i;
        int i2 = this.f5056j + 1;
        C0947i[] c0947iArr = this.f5054h;
        if (i2 > c0947iArr.length) {
            C0947i[] c0947iArr2 = (C0947i[]) Arrays.copyOf(c0947iArr, c0947iArr.length * 2);
            this.f5054h = c0947iArr2;
            this.f5055i = (C0947i[]) Arrays.copyOf(c0947iArr2, c0947iArr2.length * 2);
        }
        C0947i[] c0947iArr3 = this.f5054h;
        int i3 = this.f5056j;
        c0947iArr3[i3] = c0947i;
        int i4 = i3 + 1;
        this.f5056j = i4;
        if (i4 > 1 && c0947iArr3[i4 - 1].f5066d > c0947i.f5066d) {
            int i5 = 0;
            while (true) {
                i = this.f5056j;
                if (i5 >= i) {
                    break;
                }
                this.f5055i[i5] = this.f5054h[i5];
                i5++;
            }
            Arrays.sort(this.f5055i, 0, i, new C0945a());
            for (int i6 = 0; i6 < this.f5056j; i6++) {
                this.f5054h[i6] = this.f5055i[i6];
            }
        }
        c0947i.f5064b = true;
        c0947i.mo5528a(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x0012, code lost:
        r2 = r5.f5054h;
        r3 = r1 + 1;
        r2[r1] = r2[r3];
        r1 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x001c, code lost:
        r5.f5056j = r2 - 1;
        r6.f5064b = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0022, code lost:
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x000c, code lost:
        r2 = r5.f5056j;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0010, code lost:
        if (r1 >= (r2 - 1)) goto L11;
     */
    /* renamed from: G */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m5326G(C0947i c0947i) {
        int i = 0;
        while (i < this.f5056j) {
            if (this.f5054h[i] == c0947i) {
                break;
            }
            i++;
        }
    }

    @Override // p006b.p021e.p024b.C0935b
    /* renamed from: B */
    public void mo5464B(C0938d c0938d, C0935b c0935b, boolean z) {
        C0947i c0947i = c0935b.f5014a;
        if (c0947i == null) {
            return;
        }
        C0935b.AbstractC0936a abstractC0936a = c0935b.f5018e;
        int mo5450a = abstractC0936a.mo5450a();
        for (int i = 0; i < mo5450a; i++) {
            C0947i mo5451b = abstractC0936a.mo5451b(i);
            float mo5454d = abstractC0936a.mo5454d(i);
            this.f5057k.mo5522b(mo5451b);
            if (this.f5057k.mo5521a(c0947i, mo5454d)) {
                m5325F(mo5451b);
            }
            this.f5015b += c0935b.f5015b * mo5454d;
        }
        m5326G(c0947i);
    }

    @Override // p006b.p021e.p024b.C0935b, p006b.p021e.p024b.C0938d.AbstractC0939a
    /* renamed from: a */
    public void mo5467a(C0947i c0947i) {
        this.f5057k.mo5522b(c0947i);
        this.f5057k.mo5526e();
        c0947i.f5072j[c0947i.f5068f] = 1.0f;
        m5325F(c0947i);
    }

    @Override // p006b.p021e.p024b.C0935b, p006b.p021e.p024b.C0938d.AbstractC0939a
    /* renamed from: b */
    public C0947i mo5468b(C0938d c0938d, boolean[] zArr) {
        int i = -1;
        for (int i2 = 0; i2 < this.f5056j; i2++) {
            C0947i c0947i = this.f5054h[i2];
            if (!zArr[c0947i.f5066d]) {
                this.f5057k.mo5522b(c0947i);
                C0946b c0946b = this.f5057k;
                if (i == -1) {
                    if (!c0946b.mo5523c()) {
                    }
                    i = i2;
                } else {
                    if (!c0946b.mo5525d(this.f5054h[i])) {
                    }
                    i = i2;
                }
            }
        }
        if (i == -1) {
            return null;
        }
        return this.f5054h[i];
    }

    @Override // p006b.p021e.p024b.C0935b, p006b.p021e.p024b.C0938d.AbstractC0939a
    public void clear() {
        this.f5056j = 0;
        this.f5015b = 0.0f;
    }

    @Override // p006b.p021e.p024b.C0935b, p006b.p021e.p024b.C0938d.AbstractC0939a
    public boolean isEmpty() {
        return this.f5056j == 0;
    }

    @Override // p006b.p021e.p024b.C0935b
    public String toString() {
        String str = " goal -> (" + this.f5015b + ") : ";
        for (int i = 0; i < this.f5056j; i++) {
            this.f5057k.mo5522b(this.f5054h[i]);
            str = str + this.f5057k + " ";
        }
        return str;
    }
}
