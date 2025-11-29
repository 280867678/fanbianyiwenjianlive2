package tencent.p113cu;

import java.lang.reflect.Type;
import javax.annotation.Nullable;
import tencent.p081bu.CallAdapter;
import tencent.p578rr.AbstractC5237j;

/* renamed from: tencent.cu.f */
/* loaded from: classes.dex */
public final class RxJava2CallAdapter<R> implements CallAdapter<R, Object> {

    /* renamed from: a */
    public final Type f7131a;

    /* renamed from: b */
    public final boolean f7132b;

    /* renamed from: c */
    public final boolean f7133c;

    /* renamed from: d */
    public final boolean f7134d;

    /* renamed from: e */
    public final boolean f7135e;

    /* renamed from: f */
    public final boolean f7136f;

    /* renamed from: g */
    public final boolean f7137g;

    public RxJava2CallAdapter(Type type, @Nullable AbstractC5237j jVar, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        this.f7131a = type;
        this.f7132b = z2;
        this.f7133c = z3;
        this.f7134d = z4;
        this.f7135e = z5;
        this.f7136f = z6;
        this.f7137g = z7;
    }

    @Override // tencent.p081bu.CallAdapter
    /* renamed from: a */
    public Type mo9307a() {
        return this.f7131a;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001e  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0029  */
    @Override // tencent.p081bu.CallAdapter
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo9306b(tencent.p081bu.Call<R> r3) {
        /*
            r2 = this;
            tencent.cu.b r0 = new tencent.cu.b
            r0.<init>(r3)
            boolean r3 = r2.f7132b
            if (r3 == 0) goto L10
            tencent.cu.e r3 = new tencent.cu.e
            r3.<init>(r0)
        Le:
            r0 = r3
            goto L1a
        L10:
            boolean r3 = r2.f7133c
            if (r3 == 0) goto L1a
            tencent.cu.a r3 = new tencent.cu.a
            r3.<init>(r0)
            goto Le
        L1a:
            boolean r3 = r2.f7134d
            if (r3 == 0) goto L29
            tencent.bs.i r3 = new tencent.bs.i
            r3.<init>(r0)
            tencent.bs.k r0 = new tencent.bs.k
            r0.<init>(r3)
            return r0
        L29:
            boolean r3 = r2.f7135e
            if (r3 == 0) goto L34
            tencent.cs.n r3 = new tencent.cs.n
            r1 = 0
            r3.<init>(r0, r1)
            return r3
        L34:
            boolean r3 = r2.f7136f
            if (r3 == 0) goto L3e
            tencent.cs.m r3 = new tencent.cs.m
            r3.<init>(r0)
            return r3
        L3e:
            boolean r3 = r2.f7137g
            if (r3 == 0) goto L48
            tencent.cs.e r3 = new tencent.cs.e
            r3.<init>(r0)
            return r3
        L48:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p113cu.RxJava2CallAdapter.mo9306b(tencent.bu.d):java.lang.Object");
    }
}
