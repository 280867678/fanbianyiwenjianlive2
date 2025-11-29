package a.f.a;

import java.util.Arrays;

/* loaded from: classes.dex */
public class g {
    public static int j = 1;

    /* renamed from: d  reason: collision with root package name */
    public float f633d;

    /* renamed from: f  reason: collision with root package name */
    public a f635f;

    /* renamed from: a  reason: collision with root package name */
    public int f630a = -1;

    /* renamed from: b  reason: collision with root package name */
    public int f631b = -1;

    /* renamed from: c  reason: collision with root package name */
    public int f632c = 0;

    /* renamed from: e  reason: collision with root package name */
    public float[] f634e = new float[7];

    /* renamed from: g  reason: collision with root package name */
    public b[] f636g = new b[8];
    public int h = 0;
    public int i = 0;

    /* loaded from: classes.dex */
    public enum a {
        UNRESTRICTED,
        CONSTANT,
        SLACK,
        ERROR,
        UNKNOWN
    }

    public g(a aVar) {
        this.f635f = aVar;
    }

    public final void a(b bVar) {
        int i = 0;
        while (true) {
            int i2 = this.h;
            if (i >= i2) {
                b[] bVarArr = this.f636g;
                if (i2 >= bVarArr.length) {
                    this.f636g = (b[]) Arrays.copyOf(bVarArr, bVarArr.length * 2);
                }
                b[] bVarArr2 = this.f636g;
                int i3 = this.h;
                bVarArr2[i3] = bVar;
                this.h = i3 + 1;
                return;
            } else if (this.f636g[i] != bVar) {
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
        r6 = r5.f636g;
        r3 = r2 + r1;
        r6[r3] = r6[r3 + 1];
        r1 = r1 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001f, code lost:
        r5.h--;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(a.f.a.b r6) {
        /*
            r5 = this;
            int r0 = r5.h
            r1 = 0
            r2 = 0
        L_0x0004:
            if (r2 >= r0) goto L_0x0029
            a.f.a.b[] r3 = r5.f636g
            r3 = r3[r2]
            if (r3 != r6) goto L_0x0026
        L_0x000c:
            int r6 = r0 - r2
            int r6 = r6 + (-1)
            if (r1 >= r6) goto L_0x001f
            a.f.a.b[] r6 = r5.f636g
            int r3 = r2 + r1
            int r4 = r3 + 1
            r4 = r6[r4]
            r6[r3] = r4
            int r1 = r1 + 1
            goto L_0x000c
        L_0x001f:
            int r6 = r5.h
            int r6 = r6 + (-1)
            r5.h = r6
            return
        L_0x0026:
            int r2 = r2 + 1
            goto L_0x0004
        L_0x0029:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: a.f.a.g.b(a.f.a.b):void");
    }

    public void c() {
        this.f635f = a.UNKNOWN;
        this.f632c = 0;
        this.f630a = -1;
        this.f631b = -1;
        this.f633d = 0.0f;
        this.h = 0;
        this.i = 0;
    }

    public final void d(b bVar) {
        int i = this.h;
        for (int i2 = 0; i2 < i; i2++) {
            b[] bVarArr = this.f636g;
            a.f.a.a aVar = bVarArr[i2].f616c;
            b bVar2 = bVarArr[i2];
            while (true) {
                int i3 = aVar.h;
                for (int i4 = 0; i3 != -1 && i4 < aVar.f607a; i4++) {
                    int i5 = aVar.f611e[i3];
                    g gVar = bVar.f614a;
                    if (i5 == gVar.f630a) {
                        float f2 = aVar.f613g[i3];
                        aVar.i(gVar, false);
                        a.f.a.a aVar2 = bVar.f616c;
                        int i6 = aVar2.h;
                        for (int i7 = 0; i6 != -1 && i7 < aVar2.f607a; i7++) {
                            aVar.a(aVar.f609c.f620c[aVar2.f611e[i6]], aVar2.f613g[i6] * f2, false);
                            i6 = aVar2.f612f[i6];
                        }
                        bVar2.f615b = (bVar.f615b * f2) + bVar2.f615b;
                    } else {
                        i3 = aVar.f612f[i3];
                    }
                }
            }
        }
        this.h = 0;
    }

    public String toString() {
        return "null";
    }
}
