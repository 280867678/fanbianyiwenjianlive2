package com.google.android.exoplayer2.util;

/* loaded from: classes5.dex */
public final /* synthetic */ class k20 {

    /* loaded from: classes5.dex */
    public static final class OooO00o implements f20<T> {
        public final /* synthetic */ f20 OooO00o;
        public final /* synthetic */ AbstractC1227aw OooO0O0;

        /* renamed from: com.google.android.exoplayer2.util.k20$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes5.dex */
        public static final class C3024OooO00o implements g20<T> {
            public final /* synthetic */ g20 OooO0Oo;
            public final /* synthetic */ OooO00o OooO0o0;

            @AbstractC1941uu(m952c = "kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1$2", m951f = "Transform.kt", m950l = {134, 135}, m949m = "emit")
            /* renamed from: com.google.android.exoplayer2.util.k20$OooO00o$OooO00o$OooO00o  reason: collision with other inner class name */
            /* loaded from: classes5.dex */
            public static final class C3025OooO00o extends AbstractC1870su {
                public Object OooO;
                public /* synthetic */ Object OooO0Oo;
                public int OooO0o0;
                public Object OooO0oO;
                public Object OooO0oo;
                public Object OooOO0;
                public Object OooOO0O;
                public Object OooOO0o;
                public Object OooOOO0;

                public C3025OooO00o(AbstractC1476hu huVar) {
                    super(huVar);
                }

                @Override // com.google.android.exoplayer2.util.AbstractC1762pu
                public final Object invokeSuspend(Object obj) {
                    this.OooO0Oo = obj;
                    this.OooO0o0 |= Integer.MIN_VALUE;
                    return C3024OooO00o.this.OooO0OO(null, this);
                }
            }

            public C3024OooO00o(g20 g20Var, OooO00o oooO00o) {
                this.OooO0Oo = g20Var;
                this.OooO0o0 = oooO00o;
            }

            /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
            /* JADX WARN: Removed duplicated region for block: B:16:0x0064  */
            /* JADX WARN: Removed duplicated region for block: B:22:0x00a9 A[RETURN] */
            @Override // com.google.android.exoplayer2.util.g20
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public java.lang.Object OooO0OO(java.lang.Object r10, com.google.android.exoplayer2.util.AbstractC1476hu r11) {
                /*
                    r9 = this;
                    boolean r0 = r11 instanceof com.google.android.exoplayer2.util.k20.OooO00o.C3024OooO00o.C3025OooO00o
                    if (r0 == 0) goto L13
                    r0 = r11
                    com.google.android.exoplayer2.util.k20$OooO00o$OooO00o$OooO00o r0 = (com.google.android.exoplayer2.util.k20.OooO00o.C3024OooO00o.C3025OooO00o) r0
                    int r1 = r0.OooO0o0
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.OooO0o0 = r1
                    goto L18
                L13:
                    com.google.android.exoplayer2.util.k20$OooO00o$OooO00o$OooO00o r0 = new com.google.android.exoplayer2.util.k20$OooO00o$OooO00o$OooO00o
                    r0.<init>(r11)
                L18:
                    java.lang.Object r11 = r0.OooO0Oo
                    java.lang.Object r1 = com.google.android.exoplayer2.util.C1726ou.OooO0OO()
                    int r2 = r0.OooO0o0
                    r3 = 2
                    r4 = 1
                    if (r2 == 0) goto L64
                    if (r2 == r4) goto L4a
                    if (r2 != r3) goto L42
                    java.lang.Object r10 = r0.OooOOO0
                    com.google.android.exoplayer2.util.g20 r10 = (com.google.android.exoplayer2.util.g20) r10
                    java.lang.Object r10 = r0.OooOO0o
                    java.lang.Object r10 = r0.OooOO0O
                    com.google.android.exoplayer2.util.hu r10 = (com.google.android.exoplayer2.util.AbstractC1476hu) r10
                    java.lang.Object r10 = r0.OooOO0
                    java.lang.Object r10 = r0.OooO
                    com.google.android.exoplayer2.util.k20$OooO00o$OooO00o$OooO00o r10 = (com.google.android.exoplayer2.util.k20.OooO00o.C3024OooO00o.C3025OooO00o) r10
                    java.lang.Object r10 = r0.OooO0oo
                    java.lang.Object r10 = r0.OooO0oO
                    com.google.android.exoplayer2.util.k20$OooO00o$OooO00o r10 = (com.google.android.exoplayer2.util.k20.OooO00o.C3024OooO00o) r10
                    com.google.android.exoplayer2.util.C1868ss.OooO0O0(r11)
                    goto Laa
                L42:
                    java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                    java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                    r10.<init>(r11)
                    throw r10
                L4a:
                    java.lang.Object r10 = r0.OooOOO0
                    com.google.android.exoplayer2.util.g20 r10 = (com.google.android.exoplayer2.util.g20) r10
                    java.lang.Object r2 = r0.OooOO0o
                    java.lang.Object r4 = r0.OooOO0O
                    com.google.android.exoplayer2.util.hu r4 = (com.google.android.exoplayer2.util.AbstractC1476hu) r4
                    java.lang.Object r5 = r0.OooOO0
                    java.lang.Object r6 = r0.OooO
                    com.google.android.exoplayer2.util.k20$OooO00o$OooO00o$OooO00o r6 = (com.google.android.exoplayer2.util.k20.OooO00o.C3024OooO00o.C3025OooO00o) r6
                    java.lang.Object r7 = r0.OooO0oo
                    java.lang.Object r8 = r0.OooO0oO
                    com.google.android.exoplayer2.util.k20$OooO00o$OooO00o r8 = (com.google.android.exoplayer2.util.k20.OooO00o.C3024OooO00o) r8
                    com.google.android.exoplayer2.util.C1868ss.OooO0O0(r11)
                    goto L93
                L64:
                    com.google.android.exoplayer2.util.C1868ss.OooO0O0(r11)
                    com.google.android.exoplayer2.util.g20 r11 = r9.OooO0Oo
                    com.google.android.exoplayer2.util.k20$OooO00o r2 = r9.OooO0o0
                    com.google.android.exoplayer2.util.aw r2 = r2.OooO0O0
                    r0.OooO0oO = r9
                    r0.OooO0oo = r10
                    r0.OooO = r0
                    r0.OooOO0 = r10
                    r0.OooOO0O = r0
                    r0.OooOO0o = r10
                    r0.OooOOO0 = r11
                    r0.OooO0o0 = r4
                    r4 = 6
                    com.google.android.exoplayer2.util.C1872sw.OooO0OO(r4)
                    java.lang.Object r2 = r2.invoke(r10, r0)
                    r4 = 7
                    com.google.android.exoplayer2.util.C1872sw.OooO0OO(r4)
                    if (r2 != r1) goto L8c
                    return r1
                L8c:
                    r8 = r9
                    r2 = r10
                    r5 = r2
                    r7 = r5
                    r10 = r11
                    r4 = r0
                    r6 = r4
                L93:
                    r0.OooO0oO = r8
                    r0.OooO0oo = r7
                    r0.OooO = r6
                    r0.OooOO0 = r5
                    r0.OooOO0O = r4
                    r0.OooOO0o = r2
                    r0.OooOOO0 = r10
                    r0.OooO0o0 = r3
                    java.lang.Object r10 = r10.OooO0OO(r2, r0)
                    if (r10 != r1) goto Laa
                    return r1
                Laa:
                    com.google.android.exoplayer2.util.zs r10 = com.google.android.exoplayer2.util.C2122zs.OooO00o
                    return r10
                */
                throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.util.k20.OooO00o.C3024OooO00o.OooO0OO(java.lang.Object, com.google.android.exoplayer2.util.hu):java.lang.Object");
            }
        }

        public OooO00o(f20 f20Var, AbstractC1227aw awVar) {
            this.OooO00o = f20Var;
            this.OooO0O0 = awVar;
        }

        @Override // com.google.android.exoplayer2.util.f20
        public Object OooO00o(g20 g20Var, AbstractC1476hu huVar) {
            Object OooO00o = this.OooO00o.OooO00o(new C3024OooO00o(g20Var, this), huVar);
            return OooO00o == C1726ou.OooO0OO() ? OooO00o : C2122zs.OooO00o;
        }
    }

    public static final <T> f20<T> OooO00o(f20<? extends T> f20Var, AbstractC1227aw<? super T, ? super AbstractC1476hu<? super C2122zs>, ? extends Object> awVar) {
        return new OooO00o(f20Var, awVar);
    }
}
