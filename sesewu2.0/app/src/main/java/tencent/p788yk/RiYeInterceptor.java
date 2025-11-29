package tencent.p788yk;

import tencent.p332jt.Interceptor;

/* renamed from: tencent.yk.j */
/* loaded from: classes.dex */
public final class RiYeInterceptor implements Interceptor {
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:26:0x00ea
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:92)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    @Override // tencent.p332jt.Interceptor
    /* renamed from: a */
    public tencent.p332jt.C2793i0 mo61a(tencent.p332jt.Interceptor.AbstractC2808a r8) {
        /*
            r7 = this;
            java.lang.String r0 = "chain"
            tencent.p703vs.C5964j.m2153e(r8, r0)
            tencent.nt.f r8 = (tencent.p456nt.RealInterceptorChain) r8
            tencent.jt.d0 r0 = r8.f15039e
            java.util.Objects.requireNonNull(r0)
            tencent.jt.d0$a r1 = new tencent.jt.d0$a
            r1.<init>(r0)
            tencent.jt.v$a r0 = r1.f12106c
            java.lang.String r2 = "User-Agent"
            r0.m7594e(r2)
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            java.lang.String r3 = tencent.p127dc.C1528f0.f7572d
            java.lang.String r4 = "USER_ID"
            tencent.p703vs.C5964j.m2154d(r3, r4)
            int r3 = r3.length()
            r5 = 1
            r6 = 0
            if (r3 <= 0) goto L2e
            r3 = r5
            goto L2f
        L2e:
            r3 = r6
        L2f:
            if (r3 == 0) goto L3b
            java.lang.String r3 = tencent.p127dc.C1528f0.f7572d
            tencent.p703vs.C5964j.m2154d(r3, r4)
            java.lang.String r4 = "user_id"
            r0.put(r4, r3)
        L3b:
            java.lang.String r3 = tencent.p127dc.C1528f0.f7573e
            java.lang.String r4 = "TOKEN"
            tencent.p703vs.C5964j.m2154d(r3, r4)
            int r3 = r3.length()
            if (r3 <= 0) goto L49
            goto L4a
        L49:
            r5 = r6
        L4a:
            java.lang.String r3 = "token"
            if (r5 == 0) goto L56
            java.lang.String r5 = tencent.p127dc.C1528f0.f7573e
            tencent.p703vs.C5964j.m2154d(r5, r4)
            r0.put(r3, r5)
        L56:
            java.lang.String r4 = tencent.p127dc.C1528f0.f7571c
            java.lang.String r5 = "DEVICE_ID"
            tencent.p703vs.C5964j.m2154d(r4, r5)
            java.lang.String r5 = "device_id"
            r0.put(r5, r4)
            java.lang.String r4 = "channel_id"
            java.lang.String r5 = "default_channel"
            r0.put(r4, r5)
            java.lang.String r4 = "loadimgtype"
            java.lang.String r5 = "1"
            r0.put(r4, r5)
            java.lang.String r4 = "okhttp/4.9.0"
            r0.put(r2, r4)
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
        L7d:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L9b
            java.lang.Object r2 = r0.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r4 = r2.getKey()
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r2 = r2.getValue()
            java.lang.String r2 = (java.lang.String) r2
            tencent.jt.v$a r5 = r1.f12106c
            r5.m7598a(r4, r2)
            goto L7d
        L9b:
            tencent.jt.d0 r0 = r8.f15039e
            tencent.jt.w r0 = r0.f12098a
            java.lang.String r0 = r0.f12298i
            java.lang.String r2 = "chain.request().url().toString()"
            tencent.p703vs.C5964j.m2154d(r0, r2)
            r2 = 2
            java.lang.String r4 = "init_userinfo"
            boolean r0 = tencent.p049at.C0969e.m9850b(r0, r4, r6, r2)
            if (r0 == 0) goto Lb4
            tencent.jt.v$a r0 = r1.f12106c
            r0.m7594e(r3)
        Lb4:
            tencent.jt.d0 r0 = r1.m7662a()
            tencent.jt.i0 r8 = r8.m6688a(r0)
            tencent.jt.k0 r0 = r8.f12177g
            tencent.p703vs.C5964j.m2155c(r0)
            java.lang.String r0 = r0.m7634W()
            java.lang.String r0 = tencent.p444nh.LSJUtil.m6759a(r0)     // Catch: java.lang.Exception -> Lca
            goto Lcc
        Lca:
            java.lang.String r0 = ""
        Lcc:
            tencent.jt.k0 r1 = r8.f12177g
            tencent.p703vs.C5964j.m2155c(r1)
            tencent.jt.y r1 = r1.mo5351Q()
            tencent.jt.k0 r0 = tencent.p332jt.AbstractC2797k0.m7635S(r1, r0)
            tencent.jt.i0$a r1 = new tencent.jt.i0$a
            r1.<init>(r8)
            r1.f12191g = r0
            tencent.jt.i0 r8 = r1.m7641a()
            java.lang.String r0 = "response.newBuilder().body(body).build()"
            tencent.p703vs.C5964j.m2154d(r8, r0)
            return r8
        Lea:
            r8 = move-exception
            r8.printStackTrace()
            java.io.IOException r8 = new java.io.IOException
            r8.<init>()
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p788yk.RiYeInterceptor.mo61a(tencent.jt.x$a):tencent.jt.i0");
    }
}
