package androidx.constraintlayout.solver;

import androidx.exifinterface.media.ExifInterface;
import java.util.Arrays;
import java.util.HashSet;

/* loaded from: classes.dex */
public class SolverVariable {
    public static final int A = 7;
    public static final int B = 8;
    private static int C = 1;
    private static int D = 1;
    private static int E = 1;
    private static int F = 1;
    private static int G = 1;
    static final int H = 9;
    private static final boolean r = false;
    private static final boolean s = false;
    public static final int t = 0;
    public static final int u = 1;
    public static final int v = 2;
    public static final int w = 3;
    public static final int x = 4;
    public static final int y = 5;
    public static final int z = 6;

    /* renamed from: a  reason: collision with root package name */
    public boolean f424a;

    /* renamed from: b  reason: collision with root package name */
    private String f425b;

    /* renamed from: c  reason: collision with root package name */
    public int f426c;

    /* renamed from: d  reason: collision with root package name */
    int f427d;
    public int e;
    public float f;
    public boolean g;
    float[] h;
    float[] i;
    Type j;
    b[] k;
    int l;
    public int m;
    boolean n;
    int o;
    float p;
    HashSet<b> q;

    /* loaded from: classes.dex */
    public enum Type {
        UNRESTRICTED,
        CONSTANT,
        SLACK,
        ERROR,
        UNKNOWN
    }

    /* loaded from: classes.dex */
    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f428a = new int[Type.values().length];

        static {
            try {
                f428a[Type.UNRESTRICTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f428a[Type.CONSTANT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f428a[Type.SLACK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f428a[Type.ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f428a[Type.UNKNOWN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public SolverVariable(String str, Type type) {
        this.f426c = -1;
        this.f427d = -1;
        this.e = 0;
        this.g = false;
        this.h = new float[9];
        this.i = new float[9];
        this.k = new b[16];
        this.l = 0;
        this.m = 0;
        this.n = false;
        this.o = -1;
        this.p = 0.0f;
        this.q = null;
        this.f425b = str;
        this.j = type;
    }

    private static String b(Type type, String str) {
        if (str != null) {
            return str + D;
        }
        int i = a.f428a[type.ordinal()];
        if (i == 1) {
            StringBuilder sb = new StringBuilder();
            sb.append("U");
            int i2 = E + 1;
            E = i2;
            sb.append(i2);
            return sb.toString();
        } else if (i == 2) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("C");
            int i3 = F + 1;
            F = i3;
            sb2.append(i3);
            return sb2.toString();
        } else if (i == 3) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(ExifInterface.R4);
            int i4 = C + 1;
            C = i4;
            sb3.append(i4);
            return sb3.toString();
        } else if (i == 4) {
            StringBuilder sb4 = new StringBuilder();
            sb4.append("e");
            int i5 = D + 1;
            D = i5;
            sb4.append(i5);
            return sb4.toString();
        } else if (i == 5) {
            StringBuilder sb5 = new StringBuilder();
            sb5.append(ExifInterface.X4);
            int i6 = G + 1;
            G = i6;
            sb5.append(i6);
            return sb5.toString();
        } else {
            throw new AssertionError(type.name());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void e() {
        D++;
    }

    void a() {
        for (int i = 0; i < 9; i++) {
            this.h[i] = 0.0f;
        }
    }

    public void c() {
        this.f425b = null;
        this.j = Type.UNKNOWN;
        this.e = 0;
        this.f426c = -1;
        this.f427d = -1;
        this.f = 0.0f;
        this.g = false;
        this.n = false;
        this.o = -1;
        this.p = 0.0f;
        int i = this.l;
        for (int i2 = 0; i2 < i; i2++) {
            this.k[i2] = null;
        }
        this.l = 0;
        this.m = 0;
        this.f424a = false;
        Arrays.fill(this.i, 0.0f);
    }

    String d() {
        String str = this + "[";
        boolean z2 = false;
        boolean z3 = true;
        for (int i = 0; i < this.h.length; i++) {
            String str2 = str + this.h[i];
            float[] fArr = this.h;
            if (fArr[i] > 0.0f) {
                z2 = false;
            } else if (fArr[i] < 0.0f) {
                z2 = true;
            }
            if (this.h[i] != 0.0f) {
                z3 = false;
            }
            str = i < this.h.length - 1 ? str2 + ", " : str2 + "] ";
        }
        if (z2) {
            str = str + " (-)";
        }
        if (!z3) {
            return str;
        }
        return str + " (*)";
    }

    public String toString() {
        if (this.f425b != null) {
            return "" + this.f425b;
        }
        return "" + this.f426c;
    }

    public final void a(b bVar) {
        int i = 0;
        while (true) {
            int i2 = this.l;
            if (i >= i2) {
                b[] bVarArr = this.k;
                if (i2 >= bVarArr.length) {
                    this.k = (b[]) Arrays.copyOf(bVarArr, bVarArr.length * 2);
                }
                b[] bVarArr2 = this.k;
                int i3 = this.l;
                bVarArr2[i3] = bVar;
                this.l = i3 + 1;
                return;
            } else if (this.k[i] != bVar) {
                i++;
            } else {
                return;
            }
        }
    }

    public final void a(e eVar, b bVar) {
        int i = this.l;
        for (int i2 = 0; i2 < i; i2++) {
            this.k[i2].a(eVar, bVar, false);
        }
        this.l = 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001f, code lost:
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x000d, code lost:
        if (r1 >= (r0 - 1)) goto L_0x0019;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x000f, code lost:
        r5 = r4.k;
        r2 = r1 + 1;
        r5[r1] = r5[r2];
        r1 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0019, code lost:
        r4.l--;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(androidx.constraintlayout.solver.b r5) {
        /*
            r4 = this;
            int r0 = r4.l
            r1 = 0
        L_0x0003:
            if (r1 >= r0) goto L_0x0023
            androidx.constraintlayout.solver.b[] r2 = r4.k
            r2 = r2[r1]
            if (r2 != r5) goto L_0x0020
        L_0x000b:
            int r5 = r0 + (-1)
            if (r1 >= r5) goto L_0x0019
            androidx.constraintlayout.solver.b[] r5 = r4.k
            int r2 = r1 + 1
            r3 = r5[r2]
            r5[r1] = r3
            r1 = r2
            goto L_0x000b
        L_0x0019:
            int r5 = r4.l
            int r5 = r5 + (-1)
            r4.l = r5
            return
        L_0x0020:
            int r1 = r1 + 1
            goto L_0x0003
        L_0x0023:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.solver.SolverVariable.b(androidx.constraintlayout.solver.b):void");
    }

    public void a(e eVar, float f) {
        this.f = f;
        this.g = true;
        this.n = false;
        this.o = -1;
        this.p = 0.0f;
        int i = this.l;
        this.f427d = -1;
        for (int i2 = 0; i2 < i; i2++) {
            this.k[i2].a(eVar, this, false);
        }
        this.l = 0;
    }

    public String b() {
        return this.f425b;
    }

    public SolverVariable(Type type, String str) {
        this.f426c = -1;
        this.f427d = -1;
        this.e = 0;
        this.g = false;
        this.h = new float[9];
        this.i = new float[9];
        this.k = new b[16];
        this.l = 0;
        this.m = 0;
        this.n = false;
        this.o = -1;
        this.p = 0.0f;
        this.q = null;
        this.j = type;
    }

    public void a(e eVar, SolverVariable solverVariable, float f) {
        this.n = true;
        this.o = solverVariable.f426c;
        this.p = f;
        int i = this.l;
        this.f427d = -1;
        for (int i2 = 0; i2 < i; i2++) {
            this.k[i2].b(eVar, this, false);
        }
        this.l = 0;
        eVar.e();
    }

    public void a(String str) {
        this.f425b = str;
    }

    public void a(Type type, String str) {
        this.j = type;
    }
}
