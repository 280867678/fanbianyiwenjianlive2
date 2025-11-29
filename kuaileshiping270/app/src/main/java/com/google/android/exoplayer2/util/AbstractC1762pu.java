package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.util.C1831rs;
import java.io.Serializable;

/* renamed from: com.google.android.exoplayer2.util.pu */
/* loaded from: classes7.dex */
public abstract class AbstractC1762pu implements AbstractC1476hu<Object>, AbstractC1905tu, Serializable {
    public final AbstractC1476hu<Object> completion;

    public AbstractC1762pu(AbstractC1476hu<Object> huVar) {
        this.completion = huVar;
    }

    public AbstractC1476hu<C2122zs> create(AbstractC1476hu<?> huVar) {
        C1907tw.OooO0o0(huVar, "completion");
        throw new UnsupportedOperationException("create(Continuation) has not been overridden");
    }

    public AbstractC1905tu getCallerFrame() {
        AbstractC1476hu<Object> huVar = this.completion;
        if (!(huVar instanceof AbstractC1905tu)) {
            huVar = null;
        }
        return (AbstractC1905tu) huVar;
    }

    public final AbstractC1476hu<Object> getCompletion() {
        return this.completion;
    }

    public StackTraceElement getStackTraceElement() {
        return C1978vu.OooO0Oo(this);
    }

    public abstract Object invokeSuspend(Object obj);

    public void releaseIntercepted() {
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1476hu
    public final void resumeWith(Object obj) {
        AbstractC1762pu puVar = this;
        while (true) {
            C2014wu.OooO0O0(puVar);
            AbstractC1476hu<Object> huVar = puVar.completion;
            C1907tw.OooO0OO(huVar);
            try {
                obj = puVar.invokeSuspend(obj);
            } catch (Throwable th) {
                C1831rs.OooO00o oooO00o = C1831rs.OooO0Oo;
                obj = C1868ss.OooO00o(th);
                C1831rs.OooO00o(obj);
            }
            if (obj != C1726ou.OooO0OO()) {
                C1831rs.OooO00o oooO00o2 = C1831rs.OooO0Oo;
                C1831rs.OooO00o(obj);
                puVar.releaseIntercepted();
                if (huVar instanceof AbstractC1762pu) {
                    puVar = (AbstractC1762pu) huVar;
                } else {
                    huVar.resumeWith(obj);
                    return;
                }
            } else {
                return;
            }
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Continuation at ");
        Object stackTraceElement = getStackTraceElement();
        if (stackTraceElement == null) {
            stackTraceElement = getClass().getName();
        }
        sb.append(stackTraceElement);
        return sb.toString();
    }

    public AbstractC1476hu<C2122zs> create(Object obj, AbstractC1476hu<?> huVar) {
        C1907tw.OooO0o0(huVar, "completion");
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }
}
