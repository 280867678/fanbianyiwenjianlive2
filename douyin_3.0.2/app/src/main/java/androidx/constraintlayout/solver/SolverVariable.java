package androidx.constraintlayout.solver;

import androidx.exifinterface.media.ExifInterface;
import java.util.Arrays;

/* loaded from: classes.dex */
public class SolverVariable {

    /* renamed from: a */
    public static final int f1911a = 0;

    /* renamed from: b */
    public static final int f1912b = 1;

    /* renamed from: c */
    public static final int f1913c = 2;

    /* renamed from: d */
    public static final int f1914d = 3;

    /* renamed from: e */
    public static final int f1915e = 4;

    /* renamed from: f */
    public static final int f1916f = 5;

    /* renamed from: g */
    public static final int f1917g = 6;

    /* renamed from: h */
    public static final int f1918h = 7;

    /* renamed from: m */
    static final int f1919m = 7;

    /* renamed from: s */
    private static final boolean f1920s = false;

    /* renamed from: t */
    private static int f1921t = 1;

    /* renamed from: u */
    private static int f1922u = 1;

    /* renamed from: v */
    private static int f1923v = 1;

    /* renamed from: w */
    private static int f1924w = 1;

    /* renamed from: x */
    private static int f1925x = 1;

    /* renamed from: i */
    public int f1926i;

    /* renamed from: j */
    int f1927j;

    /* renamed from: k */
    public int f1928k;

    /* renamed from: l */
    public float f1929l;

    /* renamed from: n */
    float[] f1930n;

    /* renamed from: o */
    Type f1931o;

    /* renamed from: p */
    ArrayRow[] f1932p;

    /* renamed from: q */
    int f1933q;

    /* renamed from: r */
    public int f1934r;

    /* renamed from: y */
    private String f1935y;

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
    public static void m37164a() {
        f1922u++;
    }

    /* renamed from: b */
    private static String m37159b(Type type, String str) {
        if (str != null) {
            return str + f1922u;
        }
        switch (type) {
            case UNRESTRICTED:
                StringBuilder sb = new StringBuilder();
                sb.append("U");
                int i = f1923v + 1;
                f1923v = i;
                sb.append(i);
                return sb.toString();
            case CONSTANT:
                StringBuilder sb2 = new StringBuilder();
                sb2.append("C");
                int i2 = f1924w + 1;
                f1924w = i2;
                sb2.append(i2);
                return sb2.toString();
            case SLACK:
                StringBuilder sb3 = new StringBuilder();
                sb3.append(ExifInterface.f4741ef);
                int i3 = f1921t + 1;
                f1921t = i3;
                sb3.append(i3);
                return sb3.toString();
            case ERROR:
                StringBuilder sb4 = new StringBuilder();
                sb4.append("e");
                int i4 = f1922u + 1;
                f1922u = i4;
                sb4.append(i4);
                return sb4.toString();
            case UNKNOWN:
                StringBuilder sb5 = new StringBuilder();
                sb5.append(ExifInterface.f4747el);
                int i5 = f1925x + 1;
                f1925x = i5;
                sb5.append(i5);
                return sb5.toString();
            default:
                throw new AssertionError(type.name());
        }
    }

    public SolverVariable(String str, Type type) {
        this.f1926i = -1;
        this.f1927j = -1;
        this.f1928k = 0;
        this.f1930n = new float[7];
        this.f1932p = new ArrayRow[8];
        this.f1933q = 0;
        this.f1934r = 0;
        this.f1935y = str;
        this.f1931o = type;
    }

    public SolverVariable(Type type, String str) {
        this.f1926i = -1;
        this.f1927j = -1;
        this.f1928k = 0;
        this.f1930n = new float[7];
        this.f1932p = new ArrayRow[8];
        this.f1933q = 0;
        this.f1934r = 0;
        this.f1931o = type;
    }

    /* renamed from: b */
    void m37160b() {
        for (int i = 0; i < 7; i++) {
            this.f1930n[i] = 0.0f;
        }
    }

    /* renamed from: c */
    String m37157c() {
        String str = this + "[";
        boolean z = false;
        boolean z2 = true;
        for (int i = 0; i < this.f1930n.length; i++) {
            String str2 = str + this.f1930n[i];
            float[] fArr = this.f1930n;
            if (fArr[i] > 0.0f) {
                z = false;
            } else if (fArr[i] < 0.0f) {
                z = true;
            }
            if (this.f1930n[i] != 0.0f) {
                z2 = false;
            }
            str = i < this.f1930n.length - 1 ? str2 + ", " : str2 + "] ";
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
    public final void m37162a(ArrayRow bVar) {
        int i = 0;
        while (true) {
            int i2 = this.f1933q;
            if (i >= i2) {
                ArrayRow[] bVarArr = this.f1932p;
                if (i2 >= bVarArr.length) {
                    this.f1932p = (ArrayRow[]) Arrays.copyOf(bVarArr, bVarArr.length * 2);
                }
                ArrayRow[] bVarArr2 = this.f1932p;
                int i3 = this.f1933q;
                bVarArr2[i3] = bVar;
                this.f1933q = i3 + 1;
                return;
            } else if (this.f1932p[i] != bVar) {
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
        r6 = r5.f1932p;
        r3 = r2 + r1;
        r6[r3] = r6[r3 + 1];
        r1 = r1 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001f, code lost:
        r5.f1933q--;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m37158b(androidx.constraintlayout.solver.ArrayRow r6) {
        /*
            r5 = this;
            int r0 = r5.f1933q
            r1 = 0
            r2 = 0
        L_0x0004:
            if (r2 >= r0) goto L_0x0029
            androidx.constraintlayout.solver.b[] r3 = r5.f1932p
            r3 = r3[r2]
            if (r3 != r6) goto L_0x0026
        L_0x000c:
            int r6 = r0 - r2
            int r6 = r6 + (-1)
            if (r1 >= r6) goto L_0x001f
            androidx.constraintlayout.solver.b[] r6 = r5.f1932p
            int r3 = r2 + r1
            int r4 = r3 + 1
            r4 = r6[r4]
            r6[r3] = r4
            int r1 = r1 + 1
            goto L_0x000c
        L_0x001f:
            int r6 = r5.f1933q
            int r6 = r6 + (-1)
            r5.f1933q = r6
            return
        L_0x0026:
            int r2 = r2 + 1
            goto L_0x0004
        L_0x0029:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.solver.SolverVariable.m37158b(androidx.constraintlayout.solver.b):void");
    }

    /* renamed from: c */
    public final void m37156c(ArrayRow bVar) {
        int i = this.f1933q;
        for (int i2 = 0; i2 < i; i2++) {
            this.f1932p[i2].f1957d.m37145a(this.f1932p[i2], bVar, false);
        }
        this.f1933q = 0;
    }

    /* renamed from: d */
    public void m37155d() {
        this.f1935y = null;
        this.f1931o = Type.UNKNOWN;
        this.f1928k = 0;
        this.f1926i = -1;
        this.f1927j = -1;
        this.f1929l = 0.0f;
        this.f1933q = 0;
        this.f1934r = 0;
    }

    /* renamed from: e */
    public String m37154e() {
        return this.f1935y;
    }

    /* renamed from: a */
    public void m37161a(String str) {
        this.f1935y = str;
    }

    /* renamed from: a */
    public void m37163a(Type type, String str) {
        this.f1931o = type;
    }

    public String toString() {
        return "" + this.f1935y;
    }
}
