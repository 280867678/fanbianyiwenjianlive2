package android.support.constraint.p012a;

import java.util.Arrays;

/* renamed from: android.support.constraint.a.h */
/* loaded from: classes.dex */
public class SolverVariable {

    /* renamed from: j */
    private static int f518j = 1;

    /* renamed from: k */
    private static int f519k = 1;

    /* renamed from: l */
    private static int f520l = 1;

    /* renamed from: m */
    private static int f521m = 1;

    /* renamed from: n */
    private static int f522n = 1;

    /* renamed from: d */
    public float f526d;

    /* renamed from: f */
    EnumC0056a f528f;

    /* renamed from: o */
    private String f532o;

    /* renamed from: a */
    public int f523a = -1;

    /* renamed from: b */
    int f524b = -1;

    /* renamed from: c */
    public int f525c = 0;

    /* renamed from: e */
    float[] f527e = new float[7];

    /* renamed from: g */
    ArrayRow[] f529g = new ArrayRow[8];

    /* renamed from: h */
    int f530h = 0;

    /* renamed from: i */
    public int f531i = 0;

    /* compiled from: SolverVariable.java */
    /* renamed from: android.support.constraint.a.h$a */
    /* loaded from: classes.dex */
    public enum EnumC0056a {
        UNRESTRICTED,
        CONSTANT,
        SLACK,
        ERROR,
        UNKNOWN
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m25850a() {
        f519k++;
    }

    public SolverVariable(EnumC0056a aVar, String str) {
        this.f528f = aVar;
    }

    /* renamed from: a */
    public final void m25849a(ArrayRow bVar) {
        int i = 0;
        while (true) {
            int i2 = this.f530h;
            if (i >= i2) {
                ArrayRow[] bVarArr = this.f529g;
                if (i2 >= bVarArr.length) {
                    this.f529g = (ArrayRow[]) Arrays.copyOf(bVarArr, bVarArr.length * 2);
                }
                ArrayRow[] bVarArr2 = this.f529g;
                int i3 = this.f530h;
                bVarArr2[i3] = bVar;
                this.f530h = i3 + 1;
                return;
            } else if (this.f529g[i] != bVar) {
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
        if (r1 >= ((r0 - r2) - 1)) goto L_0x001f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0012, code lost:
        r6 = r5.f529g;
        r3 = r2 + r1;
        r6[r3] = r6[r3 + 1];
        r1 = r1 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001f, code lost:
        r5.f530h--;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m25846b(android.support.constraint.p012a.ArrayRow r6) {
        /*
            r5 = this;
            int r0 = r5.f530h
            r1 = 0
            r2 = 0
        L_0x0004:
            if (r2 >= r0) goto L_0x0029
            android.support.constraint.a.b[] r3 = r5.f529g
            r3 = r3[r2]
            if (r3 != r6) goto L_0x0026
        L_0x000c:
            int r6 = r0 - r2
            int r6 = r6 + (-1)
            if (r1 >= r6) goto L_0x001f
            android.support.constraint.a.b[] r6 = r5.f529g
            int r3 = r2 + r1
            int r4 = r3 + 1
            r4 = r6[r4]
            r6[r3] = r4
            int r1 = r1 + 1
            goto L_0x000c
        L_0x001f:
            int r6 = r5.f530h
            int r6 = r6 + (-1)
            r5.f530h = r6
            return
        L_0x0026:
            int r2 = r2 + 1
            goto L_0x0004
        L_0x0029:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.p012a.SolverVariable.m25846b(android.support.constraint.a.b):void");
    }

    /* renamed from: c */
    public final void m25845c(ArrayRow bVar) {
        int i = this.f530h;
        for (int i2 = 0; i2 < i; i2++) {
            this.f529g[i2].f463d.m26110a(this.f529g[i2], bVar, false);
        }
        this.f530h = 0;
    }

    /* renamed from: b */
    public void m25847b() {
        this.f532o = null;
        this.f528f = EnumC0056a.UNKNOWN;
        this.f525c = 0;
        this.f523a = -1;
        this.f524b = -1;
        this.f526d = 0.0f;
        this.f530h = 0;
        this.f531i = 0;
    }

    /* renamed from: a */
    public void m25848a(EnumC0056a aVar, String str) {
        this.f528f = aVar;
    }

    public String toString() {
        return "" + this.f532o;
    }
}
