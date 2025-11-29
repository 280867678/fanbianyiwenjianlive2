package androidx.constraintlayout.solver;

import androidx.exifinterface.media.ExifInterface;
import java.util.Arrays;
import java.util.HashSet;

/* loaded from: classes.dex */
public class SolverVariable {

    /* renamed from: A */
    private static final boolean f2693A = false;

    /* renamed from: B */
    private static final boolean f2694B = false;

    /* renamed from: C */
    private static int f2695C = 1;

    /* renamed from: D */
    private static int f2696D = 1;

    /* renamed from: E */
    private static int f2697E = 1;

    /* renamed from: F */
    private static int f2698F = 1;

    /* renamed from: G */
    private static int f2699G = 1;

    /* renamed from: a */
    public static final int f2700a = 0;

    /* renamed from: b */
    public static final int f2701b = 1;

    /* renamed from: c */
    public static final int f2702c = 2;

    /* renamed from: d */
    public static final int f2703d = 3;

    /* renamed from: e */
    public static final int f2704e = 4;

    /* renamed from: f */
    public static final int f2705f = 5;

    /* renamed from: g */
    public static final int f2706g = 6;

    /* renamed from: h */
    public static final int f2707h = 7;

    /* renamed from: i */
    public static final int f2708i = 8;

    /* renamed from: p */
    static final int f2709p = 9;

    /* renamed from: H */
    private String f2710H;

    /* renamed from: j */
    public boolean f2711j;

    /* renamed from: k */
    public int f2712k;

    /* renamed from: l */
    int f2713l;

    /* renamed from: m */
    public int f2714m;

    /* renamed from: n */
    public float f2715n;

    /* renamed from: o */
    public boolean f2716o;

    /* renamed from: q */
    float[] f2717q;

    /* renamed from: r */
    float[] f2718r;

    /* renamed from: s */
    Type f2719s;

    /* renamed from: t */
    ArrayRow[] f2720t;

    /* renamed from: u */
    int f2721u;

    /* renamed from: v */
    public int f2722v;

    /* renamed from: w */
    boolean f2723w;

    /* renamed from: x */
    int f2724x;

    /* renamed from: y */
    float f2725y;

    /* renamed from: z */
    HashSet<ArrayRow> f2726z;

    /* loaded from: classes.dex */
    public enum Type {
        UNRESTRICTED,
        CONSTANT,
        SLACK,
        ERROR,
        UNKNOWN
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m41459a() {
        f2696D++;
    }

    /* renamed from: b */
    private static String m41451b(Type type, String str) {
        if (str != null) {
            return str + f2696D;
        }
        switch (type) {
            case UNRESTRICTED:
                StringBuilder sb = new StringBuilder();
                sb.append("U");
                int i = f2697E + 1;
                f2697E = i;
                sb.append(i);
                return sb.toString();
            case CONSTANT:
                StringBuilder sb2 = new StringBuilder();
                sb2.append("C");
                int i2 = f2698F + 1;
                f2698F = i2;
                sb2.append(i2);
                return sb2.toString();
            case SLACK:
                StringBuilder sb3 = new StringBuilder();
                sb3.append(ExifInterface.f6152el);
                int i3 = f2695C + 1;
                f2695C = i3;
                sb3.append(i3);
                return sb3.toString();
            case ERROR:
                StringBuilder sb4 = new StringBuilder();
                sb4.append("e");
                int i4 = f2696D + 1;
                f2696D = i4;
                sb4.append(i4);
                return sb4.toString();
            case UNKNOWN:
                StringBuilder sb5 = new StringBuilder();
                sb5.append(ExifInterface.f6158er);
                int i5 = f2699G + 1;
                f2699G = i5;
                sb5.append(i5);
                return sb5.toString();
            default:
                throw new AssertionError(type.name());
        }
    }

    public SolverVariable(String str, Type type) {
        this.f2712k = -1;
        this.f2713l = -1;
        this.f2714m = 0;
        this.f2716o = false;
        this.f2717q = new float[9];
        this.f2718r = new float[9];
        this.f2720t = new ArrayRow[16];
        this.f2721u = 0;
        this.f2722v = 0;
        this.f2723w = false;
        this.f2724x = -1;
        this.f2725y = 0.0f;
        this.f2726z = null;
        this.f2710H = str;
        this.f2719s = type;
    }

    public SolverVariable(Type type, String str) {
        this.f2712k = -1;
        this.f2713l = -1;
        this.f2714m = 0;
        this.f2716o = false;
        this.f2717q = new float[9];
        this.f2718r = new float[9];
        this.f2720t = new ArrayRow[16];
        this.f2721u = 0;
        this.f2722v = 0;
        this.f2723w = false;
        this.f2724x = -1;
        this.f2725y = 0.0f;
        this.f2726z = null;
        this.f2719s = type;
    }

    /* renamed from: b */
    void m41452b() {
        for (int i = 0; i < 9; i++) {
            this.f2717q[i] = 0.0f;
        }
    }

    /* renamed from: c */
    String m41449c() {
        String str = this + "[";
        boolean z = false;
        boolean z2 = true;
        for (int i = 0; i < this.f2717q.length; i++) {
            String str2 = str + this.f2717q[i];
            float[] fArr = this.f2717q;
            if (fArr[i] > 0.0f) {
                z = false;
            } else if (fArr[i] < 0.0f) {
                z = true;
            }
            if (this.f2717q[i] != 0.0f) {
                z2 = false;
            }
            str = i < this.f2717q.length - 1 ? str2 + ", " : str2 + "] ";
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
    public final void m41457a(ArrayRow bVar) {
        int i = 0;
        while (true) {
            int i2 = this.f2721u;
            if (i >= i2) {
                ArrayRow[] bVarArr = this.f2720t;
                if (i2 >= bVarArr.length) {
                    this.f2720t = (ArrayRow[]) Arrays.copyOf(bVarArr, bVarArr.length * 2);
                }
                ArrayRow[] bVarArr2 = this.f2720t;
                int i3 = this.f2721u;
                bVarArr2[i3] = bVar;
                this.f2721u = i3 + 1;
                return;
            } else if (this.f2720t[i] != bVar) {
                i++;
            } else {
                return;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001f, code lost:
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x000d, code lost:
        if (r1 >= (r0 - 1)) goto L_0x0019;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x000f, code lost:
        r5 = r4.f2720t;
        r2 = r1 + 1;
        r5[r1] = r5[r2];
        r1 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0019, code lost:
        r4.f2721u--;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m41450b(androidx.constraintlayout.solver.ArrayRow r5) {
        /*
            r4 = this;
            int r0 = r4.f2721u
            r1 = 0
        L_0x0003:
            if (r1 >= r0) goto L_0x0023
            androidx.constraintlayout.solver.b[] r2 = r4.f2720t
            r2 = r2[r1]
            if (r2 != r5) goto L_0x0020
        L_0x000b:
            int r5 = r0 + (-1)
            if (r1 >= r5) goto L_0x0019
            androidx.constraintlayout.solver.b[] r5 = r4.f2720t
            int r2 = r1 + 1
            r3 = r5[r2]
            r5[r1] = r3
            r1 = r2
            goto L_0x000b
        L_0x0019:
            int r5 = r4.f2721u
            int r5 = r5 + (-1)
            r4.f2721u = r5
            return
        L_0x0020:
            int r1 = r1 + 1
            goto L_0x0003
        L_0x0023:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.solver.SolverVariable.m41450b(androidx.constraintlayout.solver.b):void");
    }

    /* renamed from: a */
    public final void m41454a(LinearSystem eVar, ArrayRow bVar) {
        int i = this.f2721u;
        for (int i2 = 0; i2 < i; i2++) {
            this.f2720t[i2].mo41353a(eVar, bVar, false);
        }
        this.f2721u = 0;
    }

    /* renamed from: a */
    public void m41456a(LinearSystem eVar, float f) {
        this.f2715n = f;
        this.f2716o = true;
        this.f2723w = false;
        this.f2724x = -1;
        this.f2725y = 0.0f;
        int i = this.f2721u;
        this.f2713l = -1;
        for (int i2 = 0; i2 < i; i2++) {
            this.f2720t[i2].mo41361a(eVar, this, false);
        }
        this.f2721u = 0;
    }

    /* renamed from: a */
    public void m41455a(LinearSystem eVar, SolverVariable solverVariable, float f) {
        this.f2723w = true;
        this.f2724x = solverVariable.f2712k;
        this.f2725y = f;
        int i = this.f2721u;
        this.f2713l = -1;
        for (int i2 = 0; i2 < i; i2++) {
            this.f2720t[i2].m41419b(eVar, this, false);
        }
        this.f2721u = 0;
        eVar.m41374i();
    }

    /* renamed from: d */
    public void m41448d() {
        this.f2710H = null;
        this.f2719s = Type.UNKNOWN;
        this.f2714m = 0;
        this.f2712k = -1;
        this.f2713l = -1;
        this.f2715n = 0.0f;
        this.f2716o = false;
        this.f2723w = false;
        this.f2724x = -1;
        this.f2725y = 0.0f;
        int i = this.f2721u;
        for (int i2 = 0; i2 < i; i2++) {
            this.f2720t[i2] = null;
        }
        this.f2721u = 0;
        this.f2722v = 0;
        this.f2711j = false;
        Arrays.fill(this.f2718r, 0.0f);
    }

    /* renamed from: e */
    public String m41447e() {
        return this.f2710H;
    }

    /* renamed from: a */
    public void m41453a(String str) {
        this.f2710H = str;
    }

    /* renamed from: a */
    public void m41458a(Type type, String str) {
        this.f2719s = type;
    }

    public String toString() {
        if (this.f2710H != null) {
            return "" + this.f2710H;
        }
        return "" + this.f2712k;
    }
}
