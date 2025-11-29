package com.google.android.exoplayer2.util;

/* renamed from: com.google.android.exoplayer2.util.nu */
/* loaded from: classes5.dex */
public class C1689nu {

    /* renamed from: com.google.android.exoplayer2.util.nu$OooO00o */
    /* loaded from: classes5.dex */
    public static final class OooO00o extends AbstractC2088yu {
        public int OooO0Oo;
        public final /* synthetic */ Object OooO0o;
        public final /* synthetic */ AbstractC1227aw OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO00o(AbstractC1476hu huVar, AbstractC1476hu huVar2, AbstractC1227aw awVar, Object obj) {
            super(huVar2);
            this.OooO0o0 = awVar;
            this.OooO0o = obj;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public Object invokeSuspend(Object obj) {
            int i = this.OooO0Oo;
            if (i == 0) {
                this.OooO0Oo = 1;
                C1868ss.OooO0O0(obj);
                AbstractC1227aw awVar = this.OooO0o0;
                if (awVar != null) {
                    C2126zw.OooO00o(awVar, 2);
                    return awVar.invoke(this.OooO0o, this);
                }
                throw new NullPointerException("null cannot be cast to non-null type (R, kotlin.coroutines.Continuation<T>) -> kotlin.Any?");
            } else if (i == 1) {
                this.OooO0Oo = 2;
                C1868ss.OooO0O0(obj);
                return obj;
            } else {
                throw new IllegalStateException("This coroutine had already completed".toString());
            }
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.nu$OooO0O0 */
    /* loaded from: classes5.dex */
    public static final class OooO0O0 extends AbstractC1870su {
        public int OooO0Oo;
        public final /* synthetic */ Object OooO0o;
        public final /* synthetic */ AbstractC1227aw OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO0O0(AbstractC1476hu huVar, AbstractC1582ku kuVar, AbstractC1476hu huVar2, AbstractC1582ku kuVar2, AbstractC1227aw awVar, Object obj) {
            super(huVar2, kuVar2);
            this.OooO0o0 = awVar;
            this.OooO0o = obj;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1762pu
        public Object invokeSuspend(Object obj) {
            int i = this.OooO0Oo;
            if (i == 0) {
                this.OooO0Oo = 1;
                C1868ss.OooO0O0(obj);
                AbstractC1227aw awVar = this.OooO0o0;
                if (awVar != null) {
                    C2126zw.OooO00o(awVar, 2);
                    return awVar.invoke(this.OooO0o, this);
                }
                throw new NullPointerException("null cannot be cast to non-null type (R, kotlin.coroutines.Continuation<T>) -> kotlin.Any?");
            } else if (i == 1) {
                this.OooO0Oo = 2;
                C1868ss.OooO0O0(obj);
                return obj;
            } else {
                throw new IllegalStateException("This coroutine had already completed".toString());
            }
        }
    }

    public static final <R, T> AbstractC1476hu<C2122zs> OooO00o(AbstractC1227aw<? super R, ? super AbstractC1476hu<? super T>, ? extends Object> awVar, R r, AbstractC1476hu<? super T> huVar) {
        C1907tw.OooO0o0(awVar, "$this$createCoroutineUnintercepted");
        C1907tw.OooO0o0(huVar, "completion");
        C2014wu.OooO00o(huVar);
        if (awVar instanceof AbstractC1762pu) {
            return ((AbstractC1762pu) awVar).create(r, huVar);
        }
        AbstractC1582ku context = huVar.getContext();
        if (context == C1617lu.OooO0Oo) {
            if (huVar != null) {
                return new OooO00o(huVar, huVar, awVar, r);
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        } else if (huVar != null) {
            return new OooO0O0(huVar, context, huVar, context, awVar, r);
        } else {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> AbstractC1476hu<T> OooO0O0(AbstractC1476hu<? super T> huVar) {
        AbstractC1476hu<T> huVar2;
        C1907tw.OooO0o0(huVar, "$this$intercepted");
        AbstractC1870su suVar = !(huVar instanceof AbstractC1870su) ? null : huVar;
        return (suVar == null || (huVar2 = (AbstractC1476hu<T>) suVar.intercepted()) == null) ? huVar : huVar2;
    }
}
