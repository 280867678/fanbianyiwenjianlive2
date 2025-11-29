package p006b.p021e.p024b;

import java.util.Arrays;
import java.util.Comparator;
import p006b.p021e.p024b.C0953b;

/* renamed from: b.e.b.h */
/* loaded from: classes.dex */
public class C0962h extends C0953b {

    /* renamed from: g */
    private int f5059g = 128;

    /* renamed from: h */
    private C0965i[] f5060h = new C0965i[128];

    /* renamed from: i */
    private C0965i[] f5061i = new C0965i[128];

    /* renamed from: j */
    private int f5062j = 0;

    /* renamed from: k */
    C0964b f5063k = new C0964b(this);

    /* renamed from: l */
    C0955c f5064l;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b.e.b.h$a */
    /* loaded from: classes.dex */
    public class C0963a implements Comparator<C0965i> {
        C0963a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a */
        public int compare(C0965i c0965i, C0965i c0965i2) {
            return c0965i.f5072d - c0965i2.f5072d;
        }
    }

    /* renamed from: b.e.b.h$b */
    /* loaded from: classes.dex */
    class C0964b implements Comparable {

        /* renamed from: a */
        C0965i f5066a;

        /* renamed from: b */
        C0962h f5067b;

        public C0964b(C0962h c0962h) {
            this.f5067b = c0962h;
        }

        /* renamed from: a */
        public boolean m22400a(C0965i c0965i, float f) {
            boolean z = true;
            if (!this.f5066a.f5070b) {
                for (int i = 0; i < 9; i++) {
                    float f2 = c0965i.f5078j[i];
                    if (f2 != 0.0f) {
                        float f3 = f2 * f;
                        if (Math.abs(f3) < 1.0E-4f) {
                            f3 = 0.0f;
                        }
                        this.f5066a.f5078j[i] = f3;
                    } else {
                        this.f5066a.f5078j[i] = 0.0f;
                    }
                }
                return true;
            }
            for (int i2 = 0; i2 < 9; i2++) {
                float[] fArr = this.f5066a.f5078j;
                fArr[i2] = fArr[i2] + (c0965i.f5078j[i2] * f);
                if (Math.abs(fArr[i2]) < 1.0E-4f) {
                    this.f5066a.f5078j[i2] = 0.0f;
                } else {
                    z = false;
                }
            }
            if (z) {
                C0962h.this.m22404G(this.f5066a);
            }
            return false;
        }

        /* renamed from: b */
        public void m22399b(C0965i c0965i) {
            this.f5066a = c0965i;
        }

        /* renamed from: c */
        public final boolean m22398c() {
            for (int i = 8; i >= 0; i--) {
                float f = this.f5066a.f5078j[i];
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
            return this.f5066a.f5072d - ((C0965i) obj).f5072d;
        }

        /* renamed from: d */
        public final boolean m22397d(C0965i c0965i) {
            int i = 8;
            while (true) {
                if (i < 0) {
                    break;
                }
                float f = c0965i.f5078j[i];
                float f2 = this.f5066a.f5078j[i];
                if (f2 == f) {
                    i--;
                } else if (f2 < f) {
                    return true;
                }
            }
            return false;
        }

        /* renamed from: e */
        public void m22396e() {
            Arrays.fill(this.f5066a.f5078j, 0.0f);
        }

        public String toString() {
            String str = "[ ";
            if (this.f5066a != null) {
                for (int i = 0; i < 9; i++) {
                    str = str + this.f5066a.f5078j[i] + " ";
                }
            }
            return str + "] " + this.f5066a;
        }
    }

    public C0962h(C0955c c0955c) {
        super(c0955c);
        this.f5064l = c0955c;
    }

    /* renamed from: F */
    private final void m22405F(C0965i c0965i) {
        int i;
        int i2 = this.f5062j + 1;
        C0965i[] c0965iArr = this.f5060h;
        if (i2 > c0965iArr.length) {
            C0965i[] c0965iArr2 = (C0965i[]) Arrays.copyOf(c0965iArr, c0965iArr.length * 2);
            this.f5060h = c0965iArr2;
            this.f5061i = (C0965i[]) Arrays.copyOf(c0965iArr2, c0965iArr2.length * 2);
        }
        C0965i[] c0965iArr3 = this.f5060h;
        int i3 = this.f5062j;
        c0965iArr3[i3] = c0965i;
        int i4 = i3 + 1;
        this.f5062j = i4;
        if (i4 > 1 && c0965iArr3[i4 - 1].f5072d > c0965i.f5072d) {
            int i5 = 0;
            while (true) {
                i = this.f5062j;
                if (i5 >= i) {
                    break;
                }
                this.f5061i[i5] = this.f5060h[i5];
                i5++;
            }
            Arrays.sort(this.f5061i, 0, i, new C0963a());
            for (int i6 = 0; i6 < this.f5062j; i6++) {
                this.f5060h[i6] = this.f5061i[i6];
            }
        }
        c0965i.f5070b = true;
        c0965i.m22395a(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x0012, code lost:
        r2 = r5.f5060h;
        r3 = r1 + 1;
        r2[r1] = r2[r3];
        r1 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x001c, code lost:
        r5.f5062j = r2 - 1;
        r6.f5070b = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0022, code lost:
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x000c, code lost:
        r2 = r5.f5062j;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0010, code lost:
        if (r1 >= (r2 - 1)) goto L11;
     */
    /* renamed from: G */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m22404G(C0965i c0965i) {
        int i = 0;
        while (i < this.f5062j) {
            if (this.f5060h[i] == c0965i) {
                break;
            }
            i++;
        }
    }

    @Override // p006b.p021e.p024b.C0953b
    /* renamed from: B */
    public void mo22407B(C0956d c0956d, C0953b c0953b, boolean z) {
        C0965i c0965i = c0953b.f5020a;
        if (c0965i == null) {
            return;
        }
        C0953b.AbstractC0954a abstractC0954a = c0953b.f5024e;
        int mo22388a = abstractC0954a.mo22388a();
        for (int i = 0; i < mo22388a; i++) {
            C0965i mo22387b = abstractC0954a.mo22387b(i);
            float mo22385d = abstractC0954a.mo22385d(i);
            this.f5063k.m22399b(mo22387b);
            if (this.f5063k.m22400a(c0965i, mo22385d)) {
                m22405F(mo22387b);
            }
            this.f5021b += c0953b.f5021b * mo22385d;
        }
        m22404G(c0965i);
    }

    @Override // p006b.p021e.p024b.C0953b, p006b.p021e.p024b.C0956d.AbstractC0957a
    /* renamed from: a */
    public void mo22403a(C0965i c0965i) {
        this.f5063k.m22399b(c0965i);
        this.f5063k.m22396e();
        c0965i.f5078j[c0965i.f5074f] = 1.0f;
        m22405F(c0965i);
    }

    @Override // p006b.p021e.p024b.C0953b, p006b.p021e.p024b.C0956d.AbstractC0957a
    /* renamed from: b */
    public C0965i mo22402b(C0956d c0956d, boolean[] zArr) {
        int i = -1;
        for (int i2 = 0; i2 < this.f5062j; i2++) {
            C0965i c0965i = this.f5060h[i2];
            if (!zArr[c0965i.f5072d]) {
                this.f5063k.m22399b(c0965i);
                C0964b c0964b = this.f5063k;
                if (i == -1) {
                    if (!c0964b.m22398c()) {
                    }
                    i = i2;
                } else {
                    if (!c0964b.m22397d(this.f5060h[i])) {
                    }
                    i = i2;
                }
            }
        }
        if (i == -1) {
            return null;
        }
        return this.f5060h[i];
    }

    @Override // p006b.p021e.p024b.C0953b, p006b.p021e.p024b.C0956d.AbstractC0957a
    public void clear() {
        this.f5062j = 0;
        this.f5021b = 0.0f;
    }

    @Override // p006b.p021e.p024b.C0953b, p006b.p021e.p024b.C0956d.AbstractC0957a
    public boolean isEmpty() {
        return this.f5062j == 0;
    }

    @Override // p006b.p021e.p024b.C0953b
    public String toString() {
        String str = " goal -> (" + this.f5021b + ") : ";
        for (int i = 0; i < this.f5062j; i++) {
            this.f5063k.m22399b(this.f5060h[i]);
            str = str + this.f5063k + " ";
        }
        return str;
    }
}
