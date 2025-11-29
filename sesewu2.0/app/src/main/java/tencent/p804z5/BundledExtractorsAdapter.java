package tencent.p804z5;

import tencent.p120d5.Extractor;
import tencent.p120d5.ExtractorInput;
import tencent.p120d5.ExtractorsFactory;

/* renamed from: tencent.z5.o */
/* loaded from: classes.dex */
public final class BundledExtractorsAdapter implements ProgressiveMediaExtractor {

    /* renamed from: a */
    public final ExtractorsFactory f27169a;

    /* renamed from: b */
    public Extractor f27170b;

    /* renamed from: c */
    public ExtractorInput f27171c;

    public BundledExtractorsAdapter(ExtractorsFactory jVar) {
        this.f27169a = jVar;
    }

    /* renamed from: a */
    public long m255a() {
        ExtractorInput hVar = this.f27171c;
        if (hVar != null) {
            return hVar.mo8333t();
        }
        return -1L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x003d, code lost:
        if (r6.f7256d != r11) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x005b, code lost:
        if (r6.f7256d != r11) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x005e, code lost:
        r1 = false;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m254b(tencent.p712w6.DataReader r8, android.net.Uri r9, java.util.Map<java.lang.String, java.util.List<java.lang.String>> r10, long r11, long r13, tencent.p120d5.ExtractorOutput r15) {
        /*
            r7 = this;
            tencent.d5.d r6 = new tencent.d5.d
            r0 = r6
            r1 = r8
            r2 = r11
            r4 = r13
            r0.<init>(r1, r2, r4)
            r7.f27171c = r6
            tencent.d5.g r8 = r7.f27170b
            if (r8 == 0) goto L10
            return
        L10:
            tencent.d5.j r8 = r7.f27169a
            tencent.d5.g[] r8 = r8.mo9228b(r9, r10)
            int r10 = r8.length
            r13 = 0
            r14 = 1
            if (r10 != r14) goto L21
            r8 = r8[r13]
            r7.f27170b = r8
            goto Lba
        L21:
            int r10 = r8.length
            r0 = r13
        L23:
            if (r0 >= r10) goto L69
            r1 = r8[r0]
            boolean r2 = r1.mo6423e(r6)     // Catch: java.lang.Throwable -> L40 java.io.EOFException -> L53
            if (r2 == 0) goto L35
            r7.f27170b = r1     // Catch: java.lang.Throwable -> L40 java.io.EOFException -> L53
            tencent.p681v6.C5817h0.m2426r(r14)
            r6.f7258f = r13
            goto L69
        L35:
            tencent.d5.g r1 = r7.f27170b
            if (r1 != 0) goto L60
            long r1 = r6.f7256d
            int r1 = (r1 > r11 ? 1 : (r1 == r11 ? 0 : -1))
            if (r1 != 0) goto L5e
            goto L60
        L40:
            r8 = move-exception
            tencent.d5.g r9 = r7.f27170b
            if (r9 != 0) goto L4d
            long r9 = r6.f7256d
            int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r9 != 0) goto L4c
            goto L4d
        L4c:
            r14 = r13
        L4d:
            tencent.p681v6.C5817h0.m2426r(r14)
            r6.f7258f = r13
            throw r8
        L53:
            tencent.d5.g r1 = r7.f27170b
            if (r1 != 0) goto L60
            long r1 = r6.f7256d
            int r1 = (r1 > r11 ? 1 : (r1 == r11 ? 0 : -1))
            if (r1 != 0) goto L5e
            goto L60
        L5e:
            r1 = r13
            goto L61
        L60:
            r1 = r14
        L61:
            tencent.p681v6.C5817h0.m2426r(r1)
            r6.f7258f = r13
            int r0 = r0 + 1
            goto L23
        L69:
            tencent.d5.g r10 = r7.f27170b
            if (r10 != 0) goto Lba
            tencent.z5.s0 r10 = new tencent.z5.s0
            int r11 = tencent.p774y6.C6958m0.f26345a
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
        L76:
            int r12 = r8.length
            if (r13 >= r12) goto L93
            r12 = r8[r13]
            java.lang.Class r12 = r12.getClass()
            java.lang.String r12 = r12.getSimpleName()
            r11.append(r12)
            int r12 = r8.length
            int r12 = r12 + (-1)
            if (r13 >= r12) goto L90
            java.lang.String r12 = ", "
            r11.append(r12)
        L90:
            int r13 = r13 + 1
            goto L76
        L93:
            java.lang.String r8 = r11.toString()
            r11 = 58
            int r11 = tencent.p583s1.outline.m3657I(r8, r11)
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>(r11)
            java.lang.String r11 = "None of the available extractors ("
            r12.append(r11)
            r12.append(r8)
            java.lang.String r8 = ") could read the stream."
            r12.append(r8)
            java.lang.String r8 = r12.toString()
            java.util.Objects.requireNonNull(r9)
            r10.<init>(r8, r9)
            throw r10
        Lba:
            tencent.d5.g r8 = r7.f27170b
            r8.mo6424c(r15)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p804z5.BundledExtractorsAdapter.m254b(tencent.w6.h, android.net.Uri, java.util.Map, long, long, tencent.d5.i):void");
    }
}
