package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.util.C1831rs;
import java.util.ArrayDeque;

/* loaded from: classes5.dex */
public final class l30 {
    public static final String OooO00o;

    static {
        Object obj;
        Object obj2;
        try {
            C1831rs.OooO00o oooO00o = C1831rs.OooO0Oo;
            obj = Class.forName("com.google.android.exoplayer2.util.pu").getCanonicalName();
            C1831rs.OooO00o(obj);
        } catch (Throwable th) {
            C1831rs.OooO00o oooO00o2 = C1831rs.OooO0Oo;
            obj = C1868ss.OooO00o(th);
            C1831rs.OooO00o(obj);
        }
        if (C1831rs.OooO0O0(obj) != null) {
            obj = "kotlin.coroutines.jvm.internal.BaseContinuationImpl";
        }
        OooO00o = (String) obj;
        try {
            C1831rs.OooO00o oooO00o3 = C1831rs.OooO0Oo;
            obj2 = Class.forName("com.google.android.exoplayer2.util.l30").getCanonicalName();
            C1831rs.OooO00o(obj2);
        } catch (Throwable th2) {
            C1831rs.OooO00o oooO00o4 = C1831rs.OooO0Oo;
            obj2 = C1868ss.OooO00o(th2);
            C1831rs.OooO00o(obj2);
        }
        if (C1831rs.OooO0O0(obj2) != null) {
            obj2 = "kotlinx.coroutines.internal.StackTraceRecoveryKt";
        }
        String str = (String) obj2;
    }

    public static final void OooO(StackTraceElement[] stackTraceElementArr, ArrayDeque<StackTraceElement> arrayDeque) {
        int length = stackTraceElementArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                i = -1;
                break;
            } else if (OooO0oo(stackTraceElementArr[i])) {
                break;
            } else {
                i++;
            }
        }
        int i2 = i + 1;
        int length2 = stackTraceElementArr.length - 1;
        if (length2 >= i2) {
            while (true) {
                if (OooO0o(stackTraceElementArr[length2], arrayDeque.getLast())) {
                    arrayDeque.removeLast();
                }
                arrayDeque.addFirst(stackTraceElementArr[length2]);
                if (length2 != i2) {
                    length2--;
                } else {
                    return;
                }
            }
        }
    }

    public static final /* synthetic */ Throwable OooO00o(Throwable th, AbstractC1905tu tuVar) {
        return OooOO0(th, tuVar);
    }

    public static final StackTraceElement OooO0O0(String str) {
        return new StackTraceElement("\b\b\b(" + str, "\b", "\b", -1);
    }

    public static final <E extends Throwable> C1795qs<E, StackTraceElement[]> OooO0OO(E e) {
        boolean z;
        Throwable cause = e.getCause();
        if (cause == null || !C1907tw.OooO00o(cause.getClass(), e.getClass())) {
            return C1976vs.OooO00o(e, new StackTraceElement[0]);
        }
        StackTraceElement[] stackTrace = e.getStackTrace();
        int length = stackTrace.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                z = false;
                break;
            } else if (OooO0oo(stackTrace[i])) {
                z = true;
                break;
            } else {
                i++;
            }
        }
        if (z) {
            return C1976vs.OooO00o(cause, stackTrace);
        }
        return C1976vs.OooO00o(e, new StackTraceElement[0]);
    }

    public static final <E extends Throwable> E OooO0Oo(E e, E e2, ArrayDeque<StackTraceElement> arrayDeque) {
        arrayDeque.addFirst(OooO0O0("Coroutine boundary"));
        StackTraceElement[] stackTrace = e.getStackTrace();
        int OooO0oO = OooO0oO(stackTrace, OooO00o);
        int i = 0;
        if (OooO0oO == -1) {
            Object[] array = arrayDeque.toArray(new StackTraceElement[0]);
            if (array != null) {
                e2.setStackTrace((StackTraceElement[]) array);
                return e2;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
        }
        StackTraceElement[] stackTraceElementArr = new StackTraceElement[arrayDeque.size() + OooO0oO];
        for (int i2 = 0; i2 < OooO0oO; i2++) {
            stackTraceElementArr[i2] = stackTrace[i2];
        }
        for (StackTraceElement stackTraceElement : arrayDeque) {
            stackTraceElementArr[OooO0oO + i] = stackTraceElement;
            i++;
        }
        e2.setStackTrace(stackTraceElementArr);
        return e2;
    }

    public static final boolean OooO0o(StackTraceElement stackTraceElement, StackTraceElement stackTraceElement2) {
        return stackTraceElement.getLineNumber() == stackTraceElement2.getLineNumber() && C1907tw.OooO00o(stackTraceElement.getMethodName(), stackTraceElement2.getMethodName()) && C1907tw.OooO00o(stackTraceElement.getFileName(), stackTraceElement2.getFileName()) && C1907tw.OooO00o(stackTraceElement.getClassName(), stackTraceElement2.getClassName());
    }

    public static final ArrayDeque<StackTraceElement> OooO0o0(AbstractC1905tu tuVar) {
        ArrayDeque<StackTraceElement> arrayDeque = new ArrayDeque<>();
        StackTraceElement stackTraceElement = tuVar.getStackTraceElement();
        if (stackTraceElement != null) {
            arrayDeque.add(stackTraceElement);
        }
        while (true) {
            if (!(tuVar instanceof AbstractC1905tu)) {
                tuVar = null;
            }
            if (tuVar == null || (tuVar = tuVar.getCallerFrame()) == null) {
                break;
            }
            StackTraceElement stackTraceElement2 = tuVar.getStackTraceElement();
            if (stackTraceElement2 != null) {
                arrayDeque.add(stackTraceElement2);
            }
        }
        return arrayDeque;
    }

    public static final int OooO0oO(StackTraceElement[] stackTraceElementArr, String str) {
        int length = stackTraceElementArr.length;
        for (int i = 0; i < length; i++) {
            if (C1907tw.OooO00o(str, stackTraceElementArr[i].getClassName())) {
                return i;
            }
        }
        return -1;
    }

    public static final boolean OooO0oo(StackTraceElement stackTraceElement) {
        return C1766py.OooOOo0(stackTraceElement.getClassName(), "\b\b\b", false, 2, null);
    }

    public static final <E extends Throwable> E OooOO0(E e, AbstractC1905tu tuVar) {
        C1795qs OooO0OO = OooO0OO(e);
        Throwable th = (Throwable) OooO0OO.OooO00o();
        StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) OooO0OO.OooO0O0();
        E e2 = (E) x20.OooO0o0(th);
        if (e2 == null || (!C1907tw.OooO00o(e2.getMessage(), th.getMessage()))) {
            return e;
        }
        ArrayDeque<StackTraceElement> OooO0o0 = OooO0o0(tuVar);
        if (OooO0o0.isEmpty()) {
            return e;
        }
        if (th != e) {
            OooO(stackTraceElementArr, OooO0o0);
        }
        OooO0Oo(th, e2, OooO0o0);
        return e2;
    }

    public static final <E extends Throwable> E OooOO0O(E e) {
        E e2 = (E) e.getCause();
        if (e2 != null) {
            boolean z = true;
            if (!(!C1907tw.OooO00o(e2.getClass(), e.getClass()))) {
                StackTraceElement[] stackTrace = e.getStackTrace();
                int length = stackTrace.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        z = false;
                        break;
                    } else if (OooO0oo(stackTrace[i])) {
                        break;
                    } else {
                        i++;
                    }
                }
                if (z) {
                    return e2;
                }
            }
        }
        return e;
    }
}
