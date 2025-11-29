package tencent.p800z1;

import tencent.p738x1.ITxtTask;

/* renamed from: tencent.z1.h */
/* loaded from: classes.dex */
public class TxtPageLoadTask implements ITxtTask {

    /* renamed from: a */
    public final int f26841a;

    /* renamed from: b */
    public final int f26842b;

    public TxtPageLoadTask(int i, int i2) {
        this.f26841a = i;
        this.f26842b = i2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x00e7, code lost:
        if (r3.m1941b().booleanValue() == false) goto L29;
     */
    @Override // tencent.p738x1.ITxtTask
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo437a(tencent.p738x1.ILoadListener r8, tencent.p769y1.TxtReaderContext r9) {
        /*
            r7 = this;
            java.lang.String r0 = "start load pageData"
            r8.mo801c(r0)
            tencent.x1.e r0 = r9.m766b()
            int r1 = r7.f26841a
            int r2 = r7.f26842b
            tencent.w1.g r0 = r0.mo762b(r1, r2)
            r1 = 0
            if (r0 == 0) goto L35
            java.lang.Boolean r2 = r0.m1941b()
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L35
            tencent.x1.e r2 = r9.m766b()
            tencent.w1.i r3 = r0.m1938e()
            int r3 = r3.f23189b
            tencent.w1.i r4 = r0.m1938e()
            int r4 = r4.f23191d
            int r4 = r4 + (-1)
            tencent.w1.g r2 = r2.mo763a(r3, r4)
            goto L36
        L35:
            r2 = r1
        L36:
            if (r0 == 0) goto L53
            boolean r3 = r0.f23182c
            if (r3 == 0) goto L53
            tencent.x1.e r3 = r9.m766b()
            tencent.w1.i r4 = r0.m1937f()
            int r4 = r4.f23189b
            tencent.w1.i r5 = r0.m1937f()
            int r5 = r5.f23191d
            int r5 = r5 + 1
            tencent.w1.g r3 = r3.mo762b(r4, r5)
            goto L54
        L53:
            r3 = r1
        L54:
            java.lang.String r4 = "TxtPageLoadTask"
            java.lang.String r5 = "获取进度数据完成"
            tencent.p676v1.C5708a.m2888j0(r4, r5)
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "startParagraphIndex/ startCharIndex+"
            r5.append(r6)
            int r6 = r7.f26841a
            r5.append(r6)
            java.lang.String r6 = "/"
            r5.append(r6)
            int r6 = r7.f26842b
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            tencent.p676v1.C5708a.m2888j0(r4, r5)
            if (r2 == 0) goto L9d
            java.lang.String r5 = "firstPage:"
            java.lang.StringBuilder r5 = tencent.p583s1.outline.m3646T(r5)
            java.lang.String r6 = r2.toString()
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            tencent.p676v1.C5708a.m2888j0(r4, r5)
            java.lang.Boolean r5 = r2.m1941b()
            boolean r5 = r5.booleanValue()
            if (r5 != 0) goto La2
            r2 = r1
            goto La2
        L9d:
            java.lang.String r5 = "firstPage is null"
            tencent.p676v1.C5708a.m2888j0(r4, r5)
        La2:
            if (r0 == 0) goto Lc4
            java.lang.String r5 = "midPage:"
            java.lang.StringBuilder r5 = tencent.p583s1.outline.m3646T(r5)
            java.lang.String r6 = r0.toString()
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            tencent.p676v1.C5708a.m2888j0(r4, r5)
            java.lang.Boolean r5 = r0.m1941b()
            boolean r5 = r5.booleanValue()
            if (r5 != 0) goto Lc9
            r0 = r1
            goto Lc9
        Lc4:
            java.lang.String r5 = "midPage is null"
            tencent.p676v1.C5708a.m2888j0(r4, r5)
        Lc9:
            if (r3 == 0) goto Lea
            java.lang.String r5 = "nextPage:"
            java.lang.StringBuilder r5 = tencent.p583s1.outline.m3646T(r5)
            java.lang.String r6 = r3.toString()
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            tencent.p676v1.C5708a.m2888j0(r4, r5)
            java.lang.Boolean r4 = r3.m1941b()
            boolean r4 = r4.booleanValue()
            if (r4 != 0) goto Lef
            goto Lf0
        Lea:
            java.lang.String r1 = "nextPage is null"
            tencent.p676v1.C5708a.m2888j0(r4, r1)
        Lef:
            r1 = r3
        Lf0:
            tencent.y1.h r3 = r9.f26243k
            r3.m795d(r2)
            tencent.y1.h r2 = r9.f26243k
            r2.m793f(r0)
            tencent.y1.h r0 = r9.f26243k
            r0.m794e(r1)
            tencent.z1.c r0 = new tencent.z1.c
            r0.<init>()
            r0.mo437a(r8, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p800z1.TxtPageLoadTask.mo437a(tencent.x1.c, tencent.y1.s):void");
    }
}
