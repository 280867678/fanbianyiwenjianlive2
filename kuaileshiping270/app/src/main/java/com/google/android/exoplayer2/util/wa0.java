package com.google.android.exoplayer2.util;

import androidx.core.app.NotificationCompat;
import com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser;
import com.google.android.exoplayer2.util.C1831rs;
import java.lang.reflect.Method;

/* loaded from: classes6.dex */
public final class wa0 {

    /* loaded from: classes6.dex */
    public static final class OooO extends AbstractC1943uw implements AbstractC2015wv<Throwable, C2122zs> {
        public final /* synthetic */ na0 OooO0Oo;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO(na0 na0Var) {
            super(1);
            this.OooO0Oo = na0Var;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(Throwable th) {
            invoke2(th);
            return C2122zs.OooO00o;
        }

        /* renamed from: invoke  reason: avoid collision after fix types in other method */
        public final void invoke2(Throwable th) {
            this.OooO0Oo.cancel();
        }
    }

    /* loaded from: classes6.dex */
    public static final class OooO00o extends AbstractC1943uw implements AbstractC2015wv<Throwable, C2122zs> {
        public final /* synthetic */ na0 OooO0Oo;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO00o(na0 na0Var) {
            super(1);
            this.OooO0Oo = na0Var;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(Throwable th) {
            invoke2(th);
            return C2122zs.OooO00o;
        }

        /* renamed from: invoke  reason: avoid collision after fix types in other method */
        public final void invoke2(Throwable th) {
            this.OooO0Oo.cancel();
        }
    }

    /* loaded from: classes6.dex */
    public static final class OooO0O0 extends AbstractC1943uw implements AbstractC2015wv<Throwable, C2122zs> {
        public final /* synthetic */ na0 OooO0Oo;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO0O0(na0 na0Var) {
            super(1);
            this.OooO0Oo = na0Var;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(Throwable th) {
            invoke2(th);
            return C2122zs.OooO00o;
        }

        /* renamed from: invoke  reason: avoid collision after fix types in other method */
        public final void invoke2(Throwable th) {
            this.OooO0Oo.cancel();
        }
    }

    /* loaded from: classes6.dex */
    public static final class OooO0OO implements pa0<T> {
        public final /* synthetic */ AbstractC1230az OooO00o;

        public OooO0OO(AbstractC1230az azVar) {
            this.OooO00o = azVar;
        }

        @Override // com.google.android.exoplayer2.util.pa0
        public void OooO00o(na0<T> na0Var, Throwable th) {
            C1907tw.OooO0o(na0Var, NotificationCompat.CATEGORY_CALL);
            C1907tw.OooO0o(th, SsManifestParser.StreamIndexParser.KEY_FRAGMENT_START_TIME);
            AbstractC1230az azVar = this.OooO00o;
            C1831rs.OooO00o oooO00o = C1831rs.OooO0Oo;
            Object OooO00o = C1868ss.OooO00o(th);
            C1831rs.OooO00o(OooO00o);
            azVar.resumeWith(OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.pa0
        public void OooO0O0(na0<T> na0Var, db0<T> db0Var) {
            C1907tw.OooO0o(na0Var, NotificationCompat.CATEGORY_CALL);
            C1907tw.OooO0o(db0Var, "response");
            if (db0Var.OooO0Oo()) {
                Object OooO00o = db0Var.OooO00o();
                if (OooO00o == null) {
                    Object OooO = na0Var.OooO00o().OooO(va0.class);
                    if (OooO != null) {
                        C1907tw.OooO0O0(OooO, "call.request().tag(Invocation::class.java)!!");
                        Method OooO00o2 = ((va0) OooO).OooO00o();
                        StringBuilder sb = new StringBuilder();
                        sb.append("Response from ");
                        C1907tw.OooO0O0(OooO00o2, "method");
                        Class<?> declaringClass = OooO00o2.getDeclaringClass();
                        C1907tw.OooO0O0(declaringClass, "method.declaringClass");
                        sb.append(declaringClass.getName());
                        sb.append('.');
                        sb.append(OooO00o2.getName());
                        sb.append(" was null but response body type was declared as non-null");
                        C1580ks ksVar = new C1580ks(sb.toString());
                        AbstractC1230az azVar = this.OooO00o;
                        C1831rs.OooO00o oooO00o = C1831rs.OooO0Oo;
                        Object OooO00o3 = C1868ss.OooO00o(ksVar);
                        C1831rs.OooO00o(OooO00o3);
                        azVar.resumeWith(OooO00o3);
                        return;
                    }
                    C1907tw.OooOOO();
                    throw null;
                }
                AbstractC1230az azVar2 = this.OooO00o;
                C1831rs.OooO00o oooO00o2 = C1831rs.OooO0Oo;
                C1831rs.OooO00o(OooO00o);
                azVar2.resumeWith(OooO00o);
                return;
            }
            AbstractC1230az azVar3 = this.OooO00o;
            ta0 ta0Var = new ta0(db0Var);
            C1831rs.OooO00o oooO00o3 = C1831rs.OooO0Oo;
            Object OooO00o4 = C1868ss.OooO00o(ta0Var);
            C1831rs.OooO00o(OooO00o4);
            azVar3.resumeWith(OooO00o4);
        }
    }

    /* loaded from: classes6.dex */
    public static final class OooO0o implements pa0<T> {
        public final /* synthetic */ AbstractC1230az OooO00o;

        public OooO0o(AbstractC1230az azVar) {
            this.OooO00o = azVar;
        }

        @Override // com.google.android.exoplayer2.util.pa0
        public void OooO00o(na0<T> na0Var, Throwable th) {
            C1907tw.OooO0o(na0Var, NotificationCompat.CATEGORY_CALL);
            C1907tw.OooO0o(th, SsManifestParser.StreamIndexParser.KEY_FRAGMENT_START_TIME);
            AbstractC1230az azVar = this.OooO00o;
            C1831rs.OooO00o oooO00o = C1831rs.OooO0Oo;
            Object OooO00o = C1868ss.OooO00o(th);
            C1831rs.OooO00o(OooO00o);
            azVar.resumeWith(OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.pa0
        public void OooO0O0(na0<T> na0Var, db0<T> db0Var) {
            C1907tw.OooO0o(na0Var, NotificationCompat.CATEGORY_CALL);
            C1907tw.OooO0o(db0Var, "response");
            if (db0Var.OooO0Oo()) {
                AbstractC1230az azVar = this.OooO00o;
                Object OooO00o = db0Var.OooO00o();
                C1831rs.OooO00o oooO00o = C1831rs.OooO0Oo;
                C1831rs.OooO00o(OooO00o);
                azVar.resumeWith(OooO00o);
                return;
            }
            AbstractC1230az azVar2 = this.OooO00o;
            ta0 ta0Var = new ta0(db0Var);
            C1831rs.OooO00o oooO00o2 = C1831rs.OooO0Oo;
            Object OooO00o2 = C1868ss.OooO00o(ta0Var);
            C1831rs.OooO00o(OooO00o2);
            azVar2.resumeWith(OooO00o2);
        }
    }

    /* loaded from: classes6.dex */
    public static final class OooOO0 implements pa0<T> {
        public final /* synthetic */ AbstractC1230az OooO00o;

        public OooOO0(AbstractC1230az azVar) {
            this.OooO00o = azVar;
        }

        @Override // com.google.android.exoplayer2.util.pa0
        public void OooO00o(na0<T> na0Var, Throwable th) {
            C1907tw.OooO0o(na0Var, NotificationCompat.CATEGORY_CALL);
            C1907tw.OooO0o(th, SsManifestParser.StreamIndexParser.KEY_FRAGMENT_START_TIME);
            AbstractC1230az azVar = this.OooO00o;
            C1831rs.OooO00o oooO00o = C1831rs.OooO0Oo;
            Object OooO00o = C1868ss.OooO00o(th);
            C1831rs.OooO00o(OooO00o);
            azVar.resumeWith(OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.pa0
        public void OooO0O0(na0<T> na0Var, db0<T> db0Var) {
            C1907tw.OooO0o(na0Var, NotificationCompat.CATEGORY_CALL);
            C1907tw.OooO0o(db0Var, "response");
            AbstractC1230az azVar = this.OooO00o;
            C1831rs.OooO00o oooO00o = C1831rs.OooO0Oo;
            C1831rs.OooO00o(db0Var);
            azVar.resumeWith(db0Var);
        }
    }

    /* loaded from: classes6.dex */
    public static final class OooOO0O implements Runnable {
        public final /* synthetic */ AbstractC1476hu OooO0Oo;
        public final /* synthetic */ Exception OooO0o0;

        public OooOO0O(AbstractC1476hu huVar, Exception exc) {
            this.OooO0Oo = huVar;
            this.OooO0o0 = exc;
        }

        @Override // java.lang.Runnable
        public final void run() {
            AbstractC1476hu OooO0O0 = C1689nu.OooO0O0(this.OooO0Oo);
            Exception exc = this.OooO0o0;
            C1831rs.OooO00o oooO00o = C1831rs.OooO0Oo;
            Object OooO00o = C1868ss.OooO00o(exc);
            C1831rs.OooO00o(OooO00o);
            OooO0O0.resumeWith(OooO00o);
        }
    }

    @AbstractC1941uu(m952c = "retrofit2.KotlinExtensions", m951f = "KotlinExtensions.kt", m950l = {113}, m949m = "suspendAndThrow")
    /* loaded from: classes6.dex */
    public static final class OooOOO0 extends AbstractC1870su {
        public /* synthetic */ Object OooO0Oo;
        public Object OooO0o;
        public int OooO0o0;

        public OooOOO0(AbstractC1476hu huVar) {
            super(huVar);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public final Object invokeSuspend(Object obj) {
            this.OooO0Oo = obj;
            this.OooO0o0 |= Integer.MIN_VALUE;
            return wa0.OooO0Oo(null, this);
        }
    }

    public static final <T> Object OooO00o(na0<T> na0Var, AbstractC1476hu<? super T> huVar) {
        C1267bz bzVar = new C1267bz(C1689nu.OooO0O0(huVar), 1);
        bzVar.OooO0O0(new OooO00o(na0Var));
        na0Var.OooO0Oo(new OooO0OO(bzVar));
        Object OooOo0 = bzVar.OooOo0();
        if (OooOo0 == C1726ou.OooO0OO()) {
            C2014wu.OooO0OO(huVar);
        }
        return OooOo0;
    }

    public static final <T> Object OooO0O0(na0<T> na0Var, AbstractC1476hu<? super T> huVar) {
        C1267bz bzVar = new C1267bz(C1689nu.OooO0O0(huVar), 1);
        bzVar.OooO0O0(new OooO0O0(na0Var));
        na0Var.OooO0Oo(new OooO0o(bzVar));
        Object OooOo0 = bzVar.OooOo0();
        if (OooOo0 == C1726ou.OooO0OO()) {
            C2014wu.OooO0OO(huVar);
        }
        return OooOo0;
    }

    public static final <T> Object OooO0OO(na0<T> na0Var, AbstractC1476hu<? super db0<T>> huVar) {
        C1267bz bzVar = new C1267bz(C1689nu.OooO0O0(huVar), 1);
        bzVar.OooO0O0(new OooO(na0Var));
        na0Var.OooO0Oo(new OooOO0(bzVar));
        Object OooOo0 = bzVar.OooOo0();
        if (OooOo0 == C1726ou.OooO0OO()) {
            C2014wu.OooO0OO(huVar);
        }
        return OooOo0;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object OooO0Oo(java.lang.Exception r4, com.google.android.exoplayer2.util.AbstractC1476hu<?> r5) {
        /*
            boolean r0 = r5 instanceof com.google.android.exoplayer2.util.wa0.OooOOO0
            if (r0 == 0) goto L13
            r0 = r5
            com.google.android.exoplayer2.util.wa0$OooOOO0 r0 = (com.google.android.exoplayer2.util.wa0.OooOOO0) r0
            int r1 = r0.OooO0o0
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.OooO0o0 = r1
            goto L18
        L13:
            com.google.android.exoplayer2.util.wa0$OooOOO0 r0 = new com.google.android.exoplayer2.util.wa0$OooOOO0
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.OooO0Oo
            java.lang.Object r1 = com.google.android.exoplayer2.util.C1726ou.OooO0OO()
            int r2 = r0.OooO0o0
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            java.lang.Object r4 = r0.OooO0o
            java.lang.Exception r4 = (java.lang.Exception) r4
            com.google.android.exoplayer2.util.C1868ss.OooO0O0(r5)
            com.google.android.exoplayer2.util.zs r4 = com.google.android.exoplayer2.util.C2122zs.OooO00o
            return r4
        L2f:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L37:
            com.google.android.exoplayer2.util.C1868ss.OooO0O0(r5)
            r0.OooO0o = r4
            r0.OooO0o0 = r3
            com.google.android.exoplayer2.util.sz r5 = com.google.android.exoplayer2.util.l00.OooO00o()
            com.google.android.exoplayer2.util.ku r2 = r0.getContext()
            com.google.android.exoplayer2.util.wa0$OooOO0O r3 = new com.google.android.exoplayer2.util.wa0$OooOO0O
            r3.<init>(r0, r4)
            r5.dispatch(r2, r3)
            com.google.android.exoplayer2.util.C1726ou.OooO0OO()
            com.google.android.exoplayer2.util.C1726ou.OooO0OO()
            com.google.android.exoplayer2.util.C2014wu.OooO0OO(r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.util.wa0.OooO0Oo(java.lang.Exception, com.google.android.exoplayer2.util.hu):java.lang.Object");
    }
}
