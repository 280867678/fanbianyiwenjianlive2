package com.google.android.exoplayer2.util;

import com.tencent.smtt.sdk.TbsListener;

/* loaded from: classes5.dex */
public final /* synthetic */ class j20 {

    @AbstractC1941uu(m952c = "kotlinx.coroutines.flow.FlowKt__EmittersKt", m951f = "Emitters.kt", m950l = {TbsListener.ErrorCode.EXCEED_DEXOPT_RETRY_NUM}, m949m = "invokeSafely$FlowKt__EmittersKt")
    /* loaded from: classes5.dex */
    public static final class OooO00o extends AbstractC1870su {
        public /* synthetic */ Object OooO0Oo;
        public Object OooO0o;
        public int OooO0o0;
        public Object OooO0oO;
        public Object OooO0oo;

        public OooO00o(AbstractC1476hu huVar) {
            super(huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            this.OooO0Oo = obj;
            this.OooO0o0 |= Integer.MIN_VALUE;
            return j20.OooO00o(null, null, null, this);
        }
    }

    /* loaded from: classes5.dex */
    public static final class OooO0O0 implements f20<T> {
        public final /* synthetic */ f20 OooO00o;
        public final /* synthetic */ AbstractC1264bw OooO0O0;

        @AbstractC1941uu(m952c = "kotlinx.coroutines.flow.FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1", m951f = "Emitters.kt", m950l = {114, 121, 128}, m949m = "collect")
        /* loaded from: classes5.dex */
        public static final class OooO00o extends AbstractC1870su {
            public Object OooO;
            public /* synthetic */ Object OooO0Oo;
            public int OooO0o0;
            public Object OooO0oO;
            public Object OooO0oo;
            public Object OooOO0;
            public Object OooOO0O;

            public OooO00o(AbstractC1476hu huVar) {
                super(huVar);
            }

            @Override // com.google.android.exoplayer2.util.AbstractC1762pu
            public final Object invokeSuspend(Object obj) {
                this.OooO0Oo = obj;
                this.OooO0o0 |= Integer.MIN_VALUE;
                return OooO0O0.this.OooO00o(null, this);
            }
        }

        public OooO0O0(f20 f20Var, AbstractC1264bw bwVar) {
            this.OooO00o = f20Var;
            this.OooO0O0 = bwVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
        /* JADX WARN: Removed duplicated region for block: B:23:0x0081  */
        /* JADX WARN: Removed duplicated region for block: B:31:0x00c0 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:32:0x00c1  */
        /* JADX WARN: Removed duplicated region for block: B:43:0x00ed A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:53:? A[RETURN, SYNTHETIC] */
        @Override // com.google.android.exoplayer2.util.f20
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.lang.Object OooO00o(com.google.android.exoplayer2.util.g20 r10, com.google.android.exoplayer2.util.AbstractC1476hu r11) {
            /*
                Method dump skipped, instructions count: 239
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.util.j20.OooO0O0.OooO00o(com.google.android.exoplayer2.util.g20, com.google.android.exoplayer2.util.hu):java.lang.Object");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final /* synthetic */ <T> java.lang.Object OooO00o(com.google.android.exoplayer2.util.g20<? super T> r4, com.google.android.exoplayer2.util.AbstractC1264bw<? super com.google.android.exoplayer2.util.g20<? super T>, ? super java.lang.Throwable, ? super com.google.android.exoplayer2.util.AbstractC1476hu<? super com.google.android.exoplayer2.util.C2122zs>, ? extends java.lang.Object> r5, java.lang.Throwable r6, com.google.android.exoplayer2.util.AbstractC1476hu<? super com.google.android.exoplayer2.util.C2122zs> r7) {
        /*
            boolean r0 = r7 instanceof com.google.android.exoplayer2.util.j20.OooO00o
            if (r0 == 0) goto L13
            r0 = r7
            com.google.android.exoplayer2.util.j20$OooO00o r0 = (com.google.android.exoplayer2.util.j20.OooO00o) r0
            int r1 = r0.OooO0o0
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.OooO0o0 = r1
            goto L18
        L13:
            com.google.android.exoplayer2.util.j20$OooO00o r0 = new com.google.android.exoplayer2.util.j20$OooO00o
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.OooO0Oo
            java.lang.Object r1 = com.google.android.exoplayer2.util.C1726ou.OooO0OO()
            int r2 = r0.OooO0o0
            r3 = 1
            if (r2 == 0) goto L3e
            if (r2 != r3) goto L36
            java.lang.Object r4 = r0.OooO0oo
            r6 = r4
            java.lang.Throwable r6 = (java.lang.Throwable) r6
            java.lang.Object r4 = r0.OooO0oO
            com.google.android.exoplayer2.util.bw r4 = (com.google.android.exoplayer2.util.AbstractC1264bw) r4
            java.lang.Object r4 = r0.OooO0o
            com.google.android.exoplayer2.util.g20 r4 = (com.google.android.exoplayer2.util.g20) r4
            com.google.android.exoplayer2.util.C1868ss.OooO0O0(r7)     // Catch: java.lang.Throwable -> L53
            goto L50
        L36:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L3e:
            com.google.android.exoplayer2.util.C1868ss.OooO0O0(r7)
            r0.OooO0o = r4     // Catch: java.lang.Throwable -> L53
            r0.OooO0oO = r5     // Catch: java.lang.Throwable -> L53
            r0.OooO0oo = r6     // Catch: java.lang.Throwable -> L53
            r0.OooO0o0 = r3     // Catch: java.lang.Throwable -> L53
            java.lang.Object r4 = r5.OooO00o(r4, r6, r0)     // Catch: java.lang.Throwable -> L53
            if (r4 != r1) goto L50
            return r1
        L50:
            com.google.android.exoplayer2.util.zs r4 = com.google.android.exoplayer2.util.C2122zs.OooO00o
            return r4
        L53:
            r4 = move-exception
            if (r6 == 0) goto L5b
            if (r6 == r4) goto L5b
            com.google.android.exoplayer2.util.C1509is.OooO00o(r4, r6)
        L5b:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.util.j20.OooO00o(com.google.android.exoplayer2.util.g20, com.google.android.exoplayer2.util.bw, java.lang.Throwable, com.google.android.exoplayer2.util.hu):java.lang.Object");
    }

    public static final <T> f20<T> OooO0O0(f20<? extends T> f20Var, AbstractC1264bw<? super g20<? super T>, ? super Throwable, ? super AbstractC1476hu<? super C2122zs>, ? extends Object> bwVar) {
        return new OooO0O0(f20Var, bwVar);
    }
}
