package androidx.constraintlayout.solver;

import java.util.Arrays;
import java.util.HashSet;

/* loaded from: classes.dex */
public class SolverVariable {

    /* renamed from: a */
    public static int f2152a = 1;

    /* renamed from: b */
    public boolean f2153b;

    /* renamed from: c */
    public String f2154c;

    /* renamed from: g */
    public float f2158g;

    /* renamed from: k */
    public Type f2162k;

    /* renamed from: d */
    public int f2155d = -1;

    /* renamed from: e */
    public int f2156e = -1;

    /* renamed from: f */
    public int f2157f = 0;

    /* renamed from: h */
    public boolean f2159h = false;

    /* renamed from: i */
    public float[] f2160i = new float[9];

    /* renamed from: j */
    public float[] f2161j = new float[9];

    /* renamed from: l */
    public ArrayRow[] f2163l = new ArrayRow[16];

    /* renamed from: m */
    public int f2164m = 0;

    /* renamed from: n */
    public int f2165n = 0;

    /* renamed from: o */
    public HashSet<ArrayRow> f2166o = null;

    /* renamed from: androidx.constraintlayout.solver.SolverVariable$1 */
    /* loaded from: classes.dex */
    static /* synthetic */ class C02021 {

        /* renamed from: a */
        public static final /* synthetic */ int[] f2167a = new int[Type.values().length];

        static {
            try {
                f2167a[Type.UNRESTRICTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2167a[Type.CONSTANT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2167a[Type.SLACK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f2167a[Type.ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f2167a[Type.UNKNOWN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* loaded from: classes.dex */
    public enum Type {
        UNRESTRICTED,
        CONSTANT,
        SLACK,
        ERROR,
        UNKNOWN
    }

    public SolverVariable(Type type, String str) {
        this.f2162k = type;
    }

    /* renamed from: a */
    public static void m40874a() {
        f2152a++;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001f, code lost:
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x000d, code lost:
        if (r1 >= (r0 - 1)) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x000f, code lost:
        r5 = r4.f2163l;
        r2 = r1 + 1;
        r5[r1] = r5[r2];
        r1 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0019, code lost:
        r4.f2164m--;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m40869b(androidx.constraintlayout.solver.ArrayRow r5) {
        /*
            r4 = this;
            int r0 = r4.f2164m
            r1 = 0
        L3:
            if (r1 >= r0) goto L23
            androidx.constraintlayout.solver.ArrayRow[] r2 = r4.f2163l
            r2 = r2[r1]
            if (r2 != r5) goto L20
        Lb:
            int r5 = r0 + (-1)
            if (r1 >= r5) goto L19
            androidx.constraintlayout.solver.ArrayRow[] r5 = r4.f2163l
            int r2 = r1 + 1
            r3 = r5[r2]
            r5[r1] = r3
            r1 = r2
            goto Lb
        L19:
            int r5 = r4.f2164m
            int r5 = r5 + (-1)
            r4.f2164m = r5
            return
        L20:
            int r1 = r1 + 1
            goto L3
        L23:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.solver.SolverVariable.m40869b(androidx.constraintlayout.solver.ArrayRow):void");
    }

    /* renamed from: c */
    public final void m40868c(ArrayRow arrayRow) {
        int i = this.f2164m;
        for (int i2 = 0; i2 < i; i2++) {
            this.f2163l[i2].mo40886a(arrayRow, false);
        }
        this.f2164m = 0;
    }

    public String toString() {
        if (this.f2154c != null) {
            return "" + this.f2154c;
        }
        return "" + this.f2155d;
    }

    /* renamed from: a */
    public final void m40873a(ArrayRow arrayRow) {
        int i = 0;
        while (true) {
            int i2 = this.f2164m;
            if (i >= i2) {
                ArrayRow[] arrayRowArr = this.f2163l;
                if (i2 >= arrayRowArr.length) {
                    this.f2163l = (ArrayRow[]) Arrays.copyOf(arrayRowArr, arrayRowArr.length * 2);
                }
                ArrayRow[] arrayRowArr2 = this.f2163l;
                int i3 = this.f2164m;
                arrayRowArr2[i3] = arrayRow;
                this.f2164m = i3 + 1;
                return;
            } else if (this.f2163l[i] != arrayRow) {
                i++;
            } else {
                return;
            }
        }
    }

    /* renamed from: b */
    public void m40870b() {
        this.f2154c = null;
        this.f2162k = Type.UNKNOWN;
        this.f2157f = 0;
        this.f2155d = -1;
        this.f2156e = -1;
        this.f2158g = 0.0f;
        this.f2159h = false;
        int i = this.f2164m;
        for (int i2 = 0; i2 < i; i2++) {
            this.f2163l[i2] = null;
        }
        this.f2164m = 0;
        this.f2165n = 0;
        this.f2153b = false;
        Arrays.fill(this.f2161j, 0.0f);
    }

    /* renamed from: a */
    public void m40872a(LinearSystem linearSystem, float f) {
        this.f2158g = f;
        this.f2159h = true;
        int i = this.f2164m;
        for (int i2 = 0; i2 < i; i2++) {
            this.f2163l[i2].m40942a(linearSystem, this, false);
        }
        this.f2164m = 0;
    }

    /* renamed from: a */
    public void m40871a(Type type, String str) {
        this.f2162k = type;
    }
}
