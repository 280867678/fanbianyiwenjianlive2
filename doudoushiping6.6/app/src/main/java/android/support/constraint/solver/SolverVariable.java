package android.support.constraint.solver;

import android.support.p014f.C0460a;
import com.one.cucumber.constants.C8899c;
import java.util.Arrays;

/* loaded from: classes3.dex */
public class SolverVariable {

    /* renamed from: a */
    public static final int f597a = 0;

    /* renamed from: b */
    public static final int f598b = 1;

    /* renamed from: c */
    public static final int f599c = 2;

    /* renamed from: d */
    public static final int f600d = 3;

    /* renamed from: e */
    public static final int f601e = 4;

    /* renamed from: f */
    public static final int f602f = 5;

    /* renamed from: g */
    public static final int f603g = 6;

    /* renamed from: h */
    public static final int f604h = 7;

    /* renamed from: m */
    static final int f605m = 7;

    /* renamed from: s */
    private static final boolean f606s = false;

    /* renamed from: t */
    private static int f607t = 1;

    /* renamed from: u */
    private static int f608u = 1;

    /* renamed from: v */
    private static int f609v = 1;

    /* renamed from: w */
    private static int f610w = 1;

    /* renamed from: x */
    private static int f611x = 1;

    /* renamed from: i */
    public int f612i;

    /* renamed from: j */
    int f613j;

    /* renamed from: k */
    public int f614k;

    /* renamed from: l */
    public float f615l;

    /* renamed from: n */
    float[] f616n;

    /* renamed from: o */
    Type f617o;

    /* renamed from: p */
    C0272b[] f618p;

    /* renamed from: q */
    int f619q;

    /* renamed from: r */
    public int f620r;

    /* renamed from: y */
    private String f621y;

    /* loaded from: classes3.dex */
    public enum Type {
        UNRESTRICTED,
        CONSTANT,
        SLACK,
        ERROR,
        UNKNOWN
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m72090a() {
        f608u++;
    }

    /* renamed from: b */
    private static String m72085b(Type type, String str) {
        if (str != null) {
            return str + f608u;
        }
        int i = C02701.f622a[type.ordinal()];
        if (i == 1) {
            StringBuilder sb = new StringBuilder();
            sb.append("U");
            int i2 = f609v + 1;
            f609v = i2;
            sb.append(i2);
            return sb.toString();
        } else if (i == 2) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("C");
            int i3 = f610w + 1;
            f610w = i3;
            sb2.append(i3);
            return sb2.toString();
        } else if (i == 3) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(C0460a.f1900ef);
            int i4 = f607t + 1;
            f607t = i4;
            sb3.append(i4);
            return sb3.toString();
        } else if (i == 4) {
            StringBuilder sb4 = new StringBuilder();
            sb4.append(C8899c.C8901b.f28960e);
            int i5 = f608u + 1;
            f608u = i5;
            sb4.append(i5);
            return sb4.toString();
        } else if (i == 5) {
            StringBuilder sb5 = new StringBuilder();
            sb5.append(C0460a.f1906el);
            int i6 = f611x + 1;
            f611x = i6;
            sb5.append(i6);
            return sb5.toString();
        } else {
            throw new AssertionError(type.name());
        }
    }

    /* renamed from: android.support.constraint.solver.SolverVariable$1 */
    /* loaded from: classes2.dex */
    static /* synthetic */ class C02701 {

        /* renamed from: a */
        static final /* synthetic */ int[] f622a = new int[Type.values().length];

        static {
            try {
                f622a[Type.UNRESTRICTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f622a[Type.CONSTANT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f622a[Type.SLACK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f622a[Type.ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f622a[Type.UNKNOWN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public SolverVariable(String str, Type type) {
        this.f612i = -1;
        this.f613j = -1;
        this.f614k = 0;
        this.f616n = new float[7];
        this.f618p = new C0272b[8];
        this.f619q = 0;
        this.f620r = 0;
        this.f621y = str;
        this.f617o = type;
    }

    public SolverVariable(Type type, String str) {
        this.f612i = -1;
        this.f613j = -1;
        this.f614k = 0;
        this.f616n = new float[7];
        this.f618p = new C0272b[8];
        this.f619q = 0;
        this.f620r = 0;
        this.f617o = type;
    }

    /* renamed from: b */
    void m72086b() {
        for (int i = 0; i < 7; i++) {
            this.f616n[i] = 0.0f;
        }
    }

    /* renamed from: c */
    String m72083c() {
        String str = this + "[";
        boolean z = false;
        boolean z2 = true;
        for (int i = 0; i < this.f616n.length; i++) {
            String str2 = str + this.f616n[i];
            float[] fArr = this.f616n;
            if (fArr[i] > 0.0f) {
                z = false;
            } else if (fArr[i] < 0.0f) {
                z = true;
            }
            if (this.f616n[i] != 0.0f) {
                z2 = false;
            }
            str = i < this.f616n.length - 1 ? str2 + ", " : str2 + "] ";
        }
        if (z) {
            str = str + " (-)";
        }
        if (!z2) {
            return str;
        }
        return str + " (*)";
    }

    /* renamed from: a */
    public final void m72088a(C0272b bVar) {
        int i = 0;
        while (true) {
            int i2 = this.f619q;
            if (i >= i2) {
                C0272b[] bVarArr = this.f618p;
                if (i2 >= bVarArr.length) {
                    this.f618p = (C0272b[]) Arrays.copyOf(bVarArr, bVarArr.length * 2);
                }
                C0272b[] bVarArr2 = this.f618p;
                int i3 = this.f619q;
                bVarArr2[i3] = bVar;
                this.f619q = i3 + 1;
                return;
            } else if (this.f618p[i] != bVar) {
                i++;
            } else {
                return;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0025, code lost:
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0010, code lost:
        if (r1 >= ((r0 - r2) - 1)) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0012, code lost:
        r6 = r5.f618p;
        r3 = r2 + r1;
        r6[r3] = r6[r3 + 1];
        r1 = r1 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001f, code lost:
        r5.f619q--;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m72084b(android.support.constraint.solver.C0272b r6) {
        /*
            r5 = this;
            int r0 = r5.f619q
            r1 = 0
            r2 = 0
        L4:
            if (r2 >= r0) goto L29
            android.support.constraint.solver.b[] r3 = r5.f618p
            r3 = r3[r2]
            if (r3 != r6) goto L26
        Lc:
            int r6 = r0 - r2
            int r6 = r6 + (-1)
            if (r1 >= r6) goto L1f
            android.support.constraint.solver.b[] r6 = r5.f618p
            int r3 = r2 + r1
            int r4 = r3 + 1
            r4 = r6[r4]
            r6[r3] = r4
            int r1 = r1 + 1
            goto Lc
        L1f:
            int r6 = r5.f619q
            int r6 = r6 + (-1)
            r5.f619q = r6
            return
        L26:
            int r2 = r2 + 1
            goto L4
        L29:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.solver.SolverVariable.m72084b(android.support.constraint.solver.b):void");
    }

    /* renamed from: c */
    public final void m72082c(C0272b bVar) {
        int i = this.f619q;
        for (int i2 = 0; i2 < i; i2++) {
            this.f618p[i2].f643d.m72071a(this.f618p[i2], bVar, false);
        }
        this.f619q = 0;
    }

    /* renamed from: d */
    public void m72081d() {
        this.f621y = null;
        this.f617o = Type.UNKNOWN;
        this.f614k = 0;
        this.f612i = -1;
        this.f613j = -1;
        this.f615l = 0.0f;
        this.f619q = 0;
        this.f620r = 0;
    }

    /* renamed from: e */
    public String m72080e() {
        return this.f621y;
    }

    /* renamed from: a */
    public void m72087a(String str) {
        this.f621y = str;
    }

    /* renamed from: a */
    public void m72089a(Type type, String str) {
        this.f617o = type;
    }

    public String toString() {
        return "" + this.f621y;
    }
}
