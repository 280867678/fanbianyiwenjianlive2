package com.google.android.exoplayer2.util;

/* loaded from: classes5.dex */
public final /* synthetic */ class i20 {

    /* loaded from: classes5.dex */
    public static final class OooO00o implements f20<T> {
        public final /* synthetic */ Iterable OooO00o;

        @AbstractC1941uu(m952c = "kotlinx.coroutines.flow.FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$3", m951f = "Builders.kt", m950l = {115}, m949m = "collect")
        /* renamed from: com.google.android.exoplayer2.util.i20$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes5.dex */
        public static final class C3022OooO00o extends AbstractC1870su {
            public Object OooO;
            public /* synthetic */ Object OooO0Oo;
            public int OooO0o0;
            public Object OooO0oO;
            public Object OooO0oo;
            public Object OooOO0;
            public Object OooOO0O;
            public Object OooOO0o;
            public Object OooOOO;
            public Object OooOOO0;

            public C3022OooO00o(AbstractC1476hu huVar) {
                super(huVar);
            }

            @Override // com.google.android.exoplayer2.util.AbstractC1762pu
            public final Object invokeSuspend(Object obj) {
                this.OooO0Oo = obj;
                this.OooO0o0 |= Integer.MIN_VALUE;
                return OooO00o.this.OooO00o(null, this);
            }
        }

        public OooO00o(Iterable iterable) {
            this.OooO00o = iterable;
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
        /* JADX WARN: Removed duplicated region for block: B:14:0x0054  */
        /* JADX WARN: Removed duplicated region for block: B:17:0x006b  */
        @Override // com.google.android.exoplayer2.util.f20
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.lang.Object OooO00o(com.google.android.exoplayer2.util.g20 r10, com.google.android.exoplayer2.util.AbstractC1476hu r11) {
            /*
                r9 = this;
                boolean r0 = r11 instanceof com.google.android.exoplayer2.util.i20.OooO00o.C3022OooO00o
                if (r0 == 0) goto L13
                r0 = r11
                com.google.android.exoplayer2.util.i20$OooO00o$OooO00o r0 = (com.google.android.exoplayer2.util.i20.OooO00o.C3022OooO00o) r0
                int r1 = r0.OooO0o0
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.OooO0o0 = r1
                goto L18
            L13:
                com.google.android.exoplayer2.util.i20$OooO00o$OooO00o r0 = new com.google.android.exoplayer2.util.i20$OooO00o$OooO00o
                r0.<init>(r11)
            L18:
                java.lang.Object r11 = r0.OooO0Oo
                java.lang.Object r1 = com.google.android.exoplayer2.util.C1726ou.OooO0OO()
                int r2 = r0.OooO0o0
                r3 = 1
                if (r2 == 0) goto L54
                if (r2 != r3) goto L4c
                java.lang.Object r10 = r0.OooOOO
                java.lang.Object r10 = r0.OooOOO0
                java.lang.Object r10 = r0.OooOO0o
                java.util.Iterator r10 = (java.util.Iterator) r10
                java.lang.Object r2 = r0.OooOO0O
                java.lang.Iterable r2 = (java.lang.Iterable) r2
                java.lang.Object r4 = r0.OooOO0
                com.google.android.exoplayer2.util.g20 r4 = (com.google.android.exoplayer2.util.g20) r4
                java.lang.Object r5 = r0.OooO
                com.google.android.exoplayer2.util.hu r5 = (com.google.android.exoplayer2.util.AbstractC1476hu) r5
                java.lang.Object r6 = r0.OooO0oo
                com.google.android.exoplayer2.util.g20 r6 = (com.google.android.exoplayer2.util.g20) r6
                java.lang.Object r7 = r0.OooO0oO
                com.google.android.exoplayer2.util.i20$OooO00o r7 = (com.google.android.exoplayer2.util.i20.OooO00o) r7
                com.google.android.exoplayer2.util.C1868ss.OooO0O0(r11)
                r11 = r4
                r4 = r1
                r1 = r0
                r0 = r6
                r8 = r5
                r5 = r2
                r2 = r8
                goto L65
            L4c:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r11)
                throw r10
            L54:
                com.google.android.exoplayer2.util.C1868ss.OooO0O0(r11)
                java.lang.Iterable r11 = r9.OooO00o
                java.util.Iterator r2 = r11.iterator()
                r7 = r9
                r5 = r11
                r4 = r1
                r11 = r10
                r1 = r0
                r10 = r2
                r0 = r11
                r2 = r1
            L65:
                boolean r6 = r10.hasNext()
                if (r6 == 0) goto L88
                java.lang.Object r6 = r10.next()
                r1.OooO0oO = r7
                r1.OooO0oo = r0
                r1.OooO = r2
                r1.OooOO0 = r11
                r1.OooOO0O = r5
                r1.OooOO0o = r10
                r1.OooOOO0 = r6
                r1.OooOOO = r6
                r1.OooO0o0 = r3
                java.lang.Object r6 = r11.OooO0OO(r6, r1)
                if (r6 != r4) goto L65
                return r4
            L88:
                com.google.android.exoplayer2.util.zs r10 = com.google.android.exoplayer2.util.C2122zs.OooO00o
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.util.i20.OooO00o.OooO00o(com.google.android.exoplayer2.util.g20, com.google.android.exoplayer2.util.hu):java.lang.Object");
        }
    }

    public static final <T> f20<T> OooO00o(Iterable<? extends T> iterable) {
        return new OooO00o(iterable);
    }
}
