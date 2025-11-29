package p006b.p021e.p024b;

import java.util.Arrays;
import java.util.HashSet;

/* renamed from: b.e.b.i */
/* loaded from: classes.dex */
public class C0947i {

    /* renamed from: a */
    private static int f5063a = 1;

    /* renamed from: b */
    public boolean f5064b;

    /* renamed from: c */
    private String f5065c;

    /* renamed from: g */
    public float f5069g;

    /* renamed from: k */
    EnumC0948a f5073k;

    /* renamed from: d */
    public int f5066d = -1;

    /* renamed from: e */
    int f5067e = -1;

    /* renamed from: f */
    public int f5068f = 0;

    /* renamed from: h */
    public boolean f5070h = false;

    /* renamed from: i */
    float[] f5071i = new float[9];

    /* renamed from: j */
    float[] f5072j = new float[9];

    /* renamed from: l */
    C0935b[] f5074l = new C0935b[16];

    /* renamed from: m */
    int f5075m = 0;

    /* renamed from: n */
    public int f5076n = 0;

    /* renamed from: o */
    boolean f5077o = false;

    /* renamed from: p */
    int f5078p = -1;

    /* renamed from: q */
    float f5079q = 0.0f;

    /* renamed from: r */
    HashSet<C0935b> f5080r = null;

    /* renamed from: b.e.b.i$a */
    /* loaded from: classes.dex */
    public enum EnumC0948a {
        UNRESTRICTED,
        CONSTANT,
        SLACK,
        ERROR,
        UNKNOWN
    }

    public C0947i(EnumC0948a enumC0948a, String str) {
        this.f5073k = enumC0948a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static void m5336b() {
        f5063a++;
    }

    /* renamed from: a */
    public final void mo5528a(C0935b c0935b) {
        int i = 0;
        while (true) {
            int i2 = this.f5075m;
            if (i >= i2) {
                C0935b[] c0935bArr = this.f5074l;
                if (i2 >= c0935bArr.length) {
                    this.f5074l = (C0935b[]) Arrays.copyOf(c0935bArr, c0935bArr.length * 2);
                }
                C0935b[] c0935bArr2 = this.f5074l;
                int i3 = this.f5075m;
                c0935bArr2[i3] = c0935b;
                this.f5075m = i3 + 1;
                return;
            } else if (this.f5074l[i] == c0935b) {
                return;
            } else {
                i++;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0019, code lost:
        r4.f5075m--;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x001f, code lost:
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x000d, code lost:
        if (r1 >= (r0 - 1)) goto L10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x000f, code lost:
        r5 = r4.f5074l;
        r2 = r1 + 1;
        r5[r1] = r5[r2];
        r1 = r2;
     */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo5529c(C0935b c0935b) {
        int i = this.f5075m;
        int i2 = 0;
        while (i2 < i) {
            if (this.f5074l[i2] == c0935b) {
                break;
            }
            i2++;
        }
    }

    /* renamed from: d */
    public void mo5530d() {
        this.f5065c = null;
        this.f5073k = EnumC0948a.UNKNOWN;
        this.f5068f = 0;
        this.f5066d = -1;
        this.f5067e = -1;
        this.f5069g = 0.0f;
        this.f5070h = false;
        this.f5077o = false;
        this.f5078p = -1;
        this.f5079q = 0.0f;
        int i = this.f5075m;
        for (int i2 = 0; i2 < i; i2++) {
            this.f5074l[i2] = null;
        }
        this.f5075m = 0;
        this.f5076n = 0;
        this.f5064b = false;
        Arrays.fill(this.f5072j, 0.0f);
    }

    /* renamed from: e */
    public void mo5531e(C0938d c0938d, float f) {
        this.f5069g = f;
        this.f5070h = true;
        this.f5077o = false;
        this.f5078p = -1;
        this.f5079q = 0.0f;
        int i = this.f5075m;
        this.f5067e = -1;
        for (int i2 = 0; i2 < i; i2++) {
            this.f5074l[i2].mo5463A(c0938d, this, false);
        }
        this.f5075m = 0;
    }

    /* renamed from: f */
    public void mo5532f(EnumC0948a enumC0948a, String str) {
        this.f5073k = enumC0948a;
    }

    /* renamed from: g */
    public final void mo5533g(C0938d c0938d, C0935b c0935b) {
        int i = this.f5075m;
        for (int i2 = 0; i2 < i; i2++) {
            this.f5074l[i2].mo5464B(c0938d, c0935b, false);
        }
        this.f5075m = 0;
    }

    public String toString() {
        StringBuilder sb;
        if (this.f5065c != null) {
            sb = new StringBuilder();
            sb.append("");
            sb.append(this.f5065c);
        } else {
            sb = new StringBuilder();
            sb.append("");
            sb.append(this.f5066d);
        }
        return sb.toString();
    }
}
