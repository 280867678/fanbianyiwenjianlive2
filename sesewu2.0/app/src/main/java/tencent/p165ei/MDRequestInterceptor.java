package tencent.p165ei;

import tencent.p332jt.Interceptor;

/* renamed from: tencent.ei.a */
/* loaded from: classes.dex */
public final class MDRequestInterceptor implements Interceptor {
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:7:0x0059
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:92)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    @Override // tencent.p332jt.Interceptor
    /* renamed from: a */
    public tencent.p332jt.C2793i0 mo61a(tencent.p332jt.Interceptor.AbstractC2808a r5) {
        /*
            r4 = this;
            java.lang.String r0 = "chain"
            tencent.p703vs.C5964j.m2153e(r5, r0)
            tencent.nt.f r5 = (tencent.p456nt.RealInterceptorChain) r5
            tencent.jt.d0 r0 = r5.f15039e
            java.util.Objects.requireNonNull(r0)
            tencent.jt.d0$a r1 = new tencent.jt.d0$a
            r1.<init>(r0)
            tencent.jt.v$a r0 = r1.f12106c
            java.lang.String r2 = "User-Agent"
            r0.m7594e(r2)
            tencent.jt.v$a r0 = r1.f12106c
            java.lang.String r3 = "okhttp/3.12.0"
            r0.m7598a(r2, r3)
            tencent.jt.d0 r0 = r1.m7662a()
            tencent.mt.k r1 = r5.f15036b
            tencent.mt.d r2 = r5.f15037c
            tencent.jt.i0 r5 = r5.m6687b(r0, r1, r2)
            tencent.jt.k0 r0 = r5.f12177g
            tencent.p703vs.C5964j.m2155c(r0)
            java.lang.String r0 = r0.m7634W()
            java.lang.String r0 = tencent.p444nh.LSJUtil.m6740t(r0)     // Catch: java.lang.Exception -> L39
            goto L3b
        L39:
            java.lang.String r0 = ""
        L3b:
            tencent.jt.k0 r1 = r5.f12177g
            tencent.p703vs.C5964j.m2155c(r1)
            tencent.jt.y r1 = r1.mo5351Q()
            tencent.jt.k0 r0 = tencent.p332jt.AbstractC2797k0.m7635S(r1, r0)
            tencent.jt.i0$a r1 = new tencent.jt.i0$a
            r1.<init>(r5)
            r1.f12191g = r0
            tencent.jt.i0 r5 = r1.m7641a()
            java.lang.String r0 = "response.newBuilder().body(body).build()"
            tencent.p703vs.C5964j.m2154d(r5, r0)
            return r5
        L59:
            r5 = move-exception
            r5.printStackTrace()
            java.io.IOException r5 = new java.io.IOException
            r5.<init>()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p165ei.MDRequestInterceptor.mo61a(tencent.jt.x$a):tencent.jt.i0");
    }
}
