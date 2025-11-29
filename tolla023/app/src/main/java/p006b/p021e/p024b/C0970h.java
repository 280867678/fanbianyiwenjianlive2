package p006b.p021e.p024b;

import java.util.Arrays;
import java.util.Comparator;
import p006b.p021e.p024b.C0961b;

/* renamed from: b.e.b.h */
/* loaded from: classes.dex */
public class C0970h extends C0961b {

    /* renamed from: g */
    private int f5044g = 128;

    /* renamed from: h */
    private C0973i[] f5045h = new C0973i[128];

    /* renamed from: i */
    private C0973i[] f5046i = new C0973i[128];

    /* renamed from: j */
    private int f5047j = 0;

    /* renamed from: k */
    C0972b f5048k = new C0972b(this);

    /* renamed from: l */
    C0963c f5049l;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b.e.b.h$a */
    /* loaded from: classes.dex */
    public class C0971a implements Comparator<C0973i> {
        C0971a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a */
        public int compare(C0973i c0973i, C0973i c0973i2) {
            return c0973i.f5057d - c0973i2.f5057d;
        }
    }

    /* renamed from: b.e.b.h$b */
    /* loaded from: classes.dex */
    class C0972b implements Comparable {

        /* renamed from: a */
        C0973i f5051a;

        /* renamed from: b */
        C0970h f5052b;

        public C0972b(C0970h c0970h) {
            this.f5052b = c0970h;
        }

        /* renamed from: a */
        public boolean m23445a(C0973i c0973i, float f) {
            boolean z = true;
            if (!this.f5051a.f5055b) {
                for (int i = 0; i < 9; i++) {
                    float f2 = c0973i.f5063j[i];
                    if (f2 != 0.0f) {
                        float f3 = f2 * f;
                        if (Math.abs(f3) < 1.0E-4f) {
                            f3 = 0.0f;
                        }
                        this.f5051a.f5063j[i] = f3;
                    } else {
                        this.f5051a.f5063j[i] = 0.0f;
                    }
                }
                return true;
            }
            for (int i2 = 0; i2 < 9; i2++) {
                float[] fArr = this.f5051a.f5063j;
                fArr[i2] = fArr[i2] + (c0973i.f5063j[i2] * f);
                if (Math.abs(fArr[i2]) < 1.0E-4f) {
                    this.f5051a.f5063j[i2] = 0.0f;
                } else {
                    z = false;
                }
            }
            if (z) {
                C0970h.this.m23449G(this.f5051a);
            }
            return false;
        }

        /* renamed from: b */
        public void m23444b(C0973i c0973i) {
            this.f5051a = c0973i;
        }

        /* renamed from: c */
        public final boolean m23443c() {
            for (int i = 8; i >= 0; i--) {
                float f = this.f5051a.f5063j[i];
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
            return this.f5051a.f5057d - ((C0973i) obj).f5057d;
        }

        /* renamed from: d */
        public final boolean m23442d(C0973i c0973i) {
            int i = 8;
            while (true) {
                if (i < 0) {
                    break;
                }
                float f = c0973i.f5063j[i];
                float f2 = this.f5051a.f5063j[i];
                if (f2 == f) {
                    i--;
                } else if (f2 < f) {
                    return true;
                }
            }
            return false;
        }

        /* renamed from: e */
        public void m23441e() {
            Arrays.fill(this.f5051a.f5063j, 0.0f);
        }

        public String toString() {
            String str = "[ ";
            if (this.f5051a != null) {
                for (int i = 0; i < 9; i++) {
                    str = str + this.f5051a.f5063j[i] + " ";
                }
            }
            return str + "] " + this.f5051a;
        }
    }

    public C0970h(C0963c c0963c) {
        super(c0963c);
        this.f5049l = c0963c;
    }

    /* renamed from: F */
    private final void m23450F(C0973i c0973i) {
        int i;
        int i2 = this.f5047j + 1;
        C0973i[] c0973iArr = this.f5045h;
        if (i2 > c0973iArr.length) {
            C0973i[] c0973iArr2 = (C0973i[]) Arrays.copyOf(c0973iArr, c0973iArr.length * 2);
            this.f5045h = c0973iArr2;
            this.f5046i = (C0973i[]) Arrays.copyOf(c0973iArr2, c0973iArr2.length * 2);
        }
        C0973i[] c0973iArr3 = this.f5045h;
        int i3 = this.f5047j;
        c0973iArr3[i3] = c0973i;
        int i4 = i3 + 1;
        this.f5047j = i4;
        if (i4 > 1 && c0973iArr3[i4 - 1].f5057d > c0973i.f5057d) {
            int i5 = 0;
            while (true) {
                i = this.f5047j;
                if (i5 >= i) {
                    break;
                }
                this.f5046i[i5] = this.f5045h[i5];
                i5++;
            }
            Arrays.sort(this.f5046i, 0, i, new C0971a());
            for (int i6 = 0; i6 < this.f5047j; i6++) {
                this.f5045h[i6] = this.f5046i[i6];
            }
        }
        c0973i.f5055b = true;
        c0973i.m23440a(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x0012, code lost:
        r2 = r5.f5045h;
        r3 = r1 + 1;
        r2[r1] = r2[r3];
        r1 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x001c, code lost:
        r5.f5047j = r2 - 1;
        r6.f5055b = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0022, code lost:
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x000c, code lost:
        r2 = r5.f5047j;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0010, code lost:
        if (r1 >= (r2 - 1)) goto L11;
     */
    /* renamed from: G */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m23449G(C0973i c0973i) {
        int i = 0;
        while (i < this.f5047j) {
            if (this.f5045h[i] == c0973i) {
                break;
            }
            i++;
        }
    }

    @Override // p006b.p021e.p024b.C0961b
    /* renamed from: B */
    public void mo23452B(C0964d c0964d, C0961b c0961b, boolean z) {
        C0973i c0973i = c0961b.f5005a;
        if (c0973i == null) {
            return;
        }
        C0961b.AbstractC0962a abstractC0962a = c0961b.f5009e;
        int mo23433a = abstractC0962a.mo23433a();
        for (int i = 0; i < mo23433a; i++) {
            C0973i mo23432b = abstractC0962a.mo23432b(i);
            float mo23430d = abstractC0962a.mo23430d(i);
            this.f5048k.m23444b(mo23432b);
            if (this.f5048k.m23445a(c0973i, mo23430d)) {
                m23450F(mo23432b);
            }
            this.f5006b += c0961b.f5006b * mo23430d;
        }
        m23449G(c0973i);
    }

    @Override // p006b.p021e.p024b.C0961b, p006b.p021e.p024b.C0964d.AbstractC0965a
    /* renamed from: a */
    public void mo23448a(C0973i c0973i) {
        this.f5048k.m23444b(c0973i);
        this.f5048k.m23441e();
        c0973i.f5063j[c0973i.f5059f] = 1.0f;
        m23450F(c0973i);
    }

    @Override // p006b.p021e.p024b.C0961b, p006b.p021e.p024b.C0964d.AbstractC0965a
    /* renamed from: b */
    public C0973i mo23447b(C0964d c0964d, boolean[] zArr) {
        int i = -1;
        for (int i2 = 0; i2 < this.f5047j; i2++) {
            C0973i c0973i = this.f5045h[i2];
            if (!zArr[c0973i.f5057d]) {
                this.f5048k.m23444b(c0973i);
                C0972b c0972b = this.f5048k;
                if (i == -1) {
                    if (!c0972b.m23443c()) {
                    }
                    i = i2;
                } else {
                    if (!c0972b.m23442d(this.f5045h[i])) {
                    }
                    i = i2;
                }
            }
        }
        if (i == -1) {
            return null;
        }
        return this.f5045h[i];
    }

    @Override // p006b.p021e.p024b.C0961b, p006b.p021e.p024b.C0964d.AbstractC0965a
    public void clear() {
        this.f5047j = 0;
        this.f5006b = 0.0f;
    }

    @Override // p006b.p021e.p024b.C0961b, p006b.p021e.p024b.C0964d.AbstractC0965a
    public boolean isEmpty() {
        return this.f5047j == 0;
    }

    @Override // p006b.p021e.p024b.C0961b
    public String toString() {
        String str = " goal -> (" + this.f5006b + ") : ";
        for (int i = 0; i < this.f5047j; i++) {
            this.f5048k.m23444b(this.f5045h[i]);
            str = str + this.f5048k + " ";
        }
        return str;
    }
}
