package p006b.p021e.p024b;

import java.util.Arrays;
import java.util.HashSet;

/* renamed from: b.e.b.i */
/* loaded from: classes.dex */
public class C0973i {

    /* renamed from: a */
    private static int f5054a = 1;

    /* renamed from: b */
    public boolean f5055b;

    /* renamed from: c */
    private String f5056c;

    /* renamed from: g */
    public float f5060g;

    /* renamed from: k */
    EnumC0974a f5064k;

    /* renamed from: d */
    public int f5057d = -1;

    /* renamed from: e */
    int f5058e = -1;

    /* renamed from: f */
    public int f5059f = 0;

    /* renamed from: h */
    public boolean f5061h = false;

    /* renamed from: i */
    float[] f5062i = new float[9];

    /* renamed from: j */
    float[] f5063j = new float[9];

    /* renamed from: l */
    C0961b[] f5065l = new C0961b[16];

    /* renamed from: m */
    int f5066m = 0;

    /* renamed from: n */
    public int f5067n = 0;

    /* renamed from: o */
    boolean f5068o = false;

    /* renamed from: p */
    int f5069p = -1;

    /* renamed from: q */
    float f5070q = 0.0f;

    /* renamed from: r */
    HashSet<C0961b> f5071r = null;

    /* renamed from: b.e.b.i$a */
    /* loaded from: classes.dex */
    public enum EnumC0974a {
        UNRESTRICTED,
        CONSTANT,
        SLACK,
        ERROR,
        UNKNOWN
    }

    public C0973i(EnumC0974a enumC0974a, String str) {
        this.f5064k = enumC0974a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static void m23439b() {
        f5054a++;
    }

    /* renamed from: a */
    public final void m23440a(C0961b c0961b) {
        int i = 0;
        while (true) {
            int i2 = this.f5066m;
            if (i >= i2) {
                C0961b[] c0961bArr = this.f5065l;
                if (i2 >= c0961bArr.length) {
                    this.f5065l = (C0961b[]) Arrays.copyOf(c0961bArr, c0961bArr.length * 2);
                }
                C0961b[] c0961bArr2 = this.f5065l;
                int i3 = this.f5066m;
                c0961bArr2[i3] = c0961b;
                this.f5066m = i3 + 1;
                return;
            } else if (this.f5065l[i] == c0961b) {
                return;
            } else {
                i++;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0019, code lost:
        r4.f5066m--;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x001f, code lost:
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x000d, code lost:
        if (r1 >= (r0 - 1)) goto L10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x000f, code lost:
        r5 = r4.f5065l;
        r2 = r1 + 1;
        r5[r1] = r5[r2];
        r1 = r2;
     */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m23438c(C0961b c0961b) {
        int i = this.f5066m;
        int i2 = 0;
        while (i2 < i) {
            if (this.f5065l[i2] == c0961b) {
                break;
            }
            i2++;
        }
    }

    /* renamed from: d */
    public void m23437d() {
        this.f5056c = null;
        this.f5064k = EnumC0974a.UNKNOWN;
        this.f5059f = 0;
        this.f5057d = -1;
        this.f5058e = -1;
        this.f5060g = 0.0f;
        this.f5061h = false;
        this.f5068o = false;
        this.f5069p = -1;
        this.f5070q = 0.0f;
        int i = this.f5066m;
        for (int i2 = 0; i2 < i; i2++) {
            this.f5065l[i2] = null;
        }
        this.f5066m = 0;
        this.f5067n = 0;
        this.f5055b = false;
        Arrays.fill(this.f5063j, 0.0f);
    }

    /* renamed from: e */
    public void m23436e(C0964d c0964d, float f) {
        this.f5060g = f;
        this.f5061h = true;
        this.f5068o = false;
        this.f5069p = -1;
        this.f5070q = 0.0f;
        int i = this.f5066m;
        this.f5058e = -1;
        for (int i2 = 0; i2 < i; i2++) {
            this.f5065l[i2].m23512A(c0964d, this, false);
        }
        this.f5066m = 0;
    }

    /* renamed from: f */
    public void m23435f(EnumC0974a enumC0974a, String str) {
        this.f5064k = enumC0974a;
    }

    /* renamed from: g */
    public final void m23434g(C0964d c0964d, C0961b c0961b) {
        int i = this.f5066m;
        for (int i2 = 0; i2 < i; i2++) {
            this.f5065l[i2].mo23452B(c0964d, c0961b, false);
        }
        this.f5066m = 0;
    }

    public String toString() {
        StringBuilder sb;
        if (this.f5056c != null) {
            sb = new StringBuilder();
            sb.append("");
            sb.append(this.f5056c);
        } else {
            sb = new StringBuilder();
            sb.append("");
            sb.append(this.f5057d);
        }
        return sb.toString();
    }
}
