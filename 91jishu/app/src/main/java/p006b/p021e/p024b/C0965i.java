package p006b.p021e.p024b;

import java.util.Arrays;
import java.util.HashSet;

/* renamed from: b.e.b.i */
/* loaded from: classes.dex */
public class C0965i {

    /* renamed from: a */
    private static int f5069a = 1;

    /* renamed from: b */
    public boolean f5070b;

    /* renamed from: c */
    private String f5071c;

    /* renamed from: g */
    public float f5075g;

    /* renamed from: k */
    EnumC0966a f5079k;

    /* renamed from: d */
    public int f5072d = -1;

    /* renamed from: e */
    int f5073e = -1;

    /* renamed from: f */
    public int f5074f = 0;

    /* renamed from: h */
    public boolean f5076h = false;

    /* renamed from: i */
    float[] f5077i = new float[9];

    /* renamed from: j */
    float[] f5078j = new float[9];

    /* renamed from: l */
    C0953b[] f5080l = new C0953b[16];

    /* renamed from: m */
    int f5081m = 0;

    /* renamed from: n */
    public int f5082n = 0;

    /* renamed from: o */
    boolean f5083o = false;

    /* renamed from: p */
    int f5084p = -1;

    /* renamed from: q */
    float f5085q = 0.0f;

    /* renamed from: r */
    HashSet<C0953b> f5086r = null;

    /* renamed from: b.e.b.i$a */
    /* loaded from: classes.dex */
    public enum EnumC0966a {
        UNRESTRICTED,
        CONSTANT,
        SLACK,
        ERROR,
        UNKNOWN
    }

    public C0965i(EnumC0966a enumC0966a, String str) {
        this.f5079k = enumC0966a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static void m22394b() {
        f5069a++;
    }

    /* renamed from: a */
    public final void m22395a(C0953b c0953b) {
        int i = 0;
        while (true) {
            int i2 = this.f5081m;
            if (i >= i2) {
                C0953b[] c0953bArr = this.f5080l;
                if (i2 >= c0953bArr.length) {
                    this.f5080l = (C0953b[]) Arrays.copyOf(c0953bArr, c0953bArr.length * 2);
                }
                C0953b[] c0953bArr2 = this.f5080l;
                int i3 = this.f5081m;
                c0953bArr2[i3] = c0953b;
                this.f5081m = i3 + 1;
                return;
            } else if (this.f5080l[i] == c0953b) {
                return;
            } else {
                i++;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0019, code lost:
        r4.f5081m--;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x001f, code lost:
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x000d, code lost:
        if (r1 >= (r0 - 1)) goto L10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x000f, code lost:
        r5 = r4.f5080l;
        r2 = r1 + 1;
        r5[r1] = r5[r2];
        r1 = r2;
     */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m22393c(C0953b c0953b) {
        int i = this.f5081m;
        int i2 = 0;
        while (i2 < i) {
            if (this.f5080l[i2] == c0953b) {
                break;
            }
            i2++;
        }
    }

    /* renamed from: d */
    public void m22392d() {
        this.f5071c = null;
        this.f5079k = EnumC0966a.UNKNOWN;
        this.f5074f = 0;
        this.f5072d = -1;
        this.f5073e = -1;
        this.f5075g = 0.0f;
        this.f5076h = false;
        this.f5083o = false;
        this.f5084p = -1;
        this.f5085q = 0.0f;
        int i = this.f5081m;
        for (int i2 = 0; i2 < i; i2++) {
            this.f5080l[i2] = null;
        }
        this.f5081m = 0;
        this.f5082n = 0;
        this.f5070b = false;
        Arrays.fill(this.f5078j, 0.0f);
    }

    /* renamed from: e */
    public void m22391e(C0956d c0956d, float f) {
        this.f5075g = f;
        this.f5076h = true;
        this.f5083o = false;
        this.f5084p = -1;
        this.f5085q = 0.0f;
        int i = this.f5081m;
        this.f5073e = -1;
        for (int i2 = 0; i2 < i; i2++) {
            this.f5080l[i2].m22467A(c0956d, this, false);
        }
        this.f5081m = 0;
    }

    /* renamed from: f */
    public void m22390f(EnumC0966a enumC0966a, String str) {
        this.f5079k = enumC0966a;
    }

    /* renamed from: g */
    public final void m22389g(C0956d c0956d, C0953b c0953b) {
        int i = this.f5081m;
        for (int i2 = 0; i2 < i; i2++) {
            this.f5080l[i2].mo22407B(c0956d, c0953b, false);
        }
        this.f5081m = 0;
    }

    public String toString() {
        StringBuilder sb;
        if (this.f5071c != null) {
            sb = new StringBuilder();
            sb.append("");
            sb.append(this.f5071c);
        } else {
            sb = new StringBuilder();
            sb.append("");
            sb.append(this.f5072d);
        }
        return sb.toString();
    }
}
