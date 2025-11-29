package tencent.p331js;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.concurrent.Callable;
import tencent.p270ht.PositionData;
import tencent.p300is.ExceptionHelper;
import tencent.p455ns.AbstractC3560e;
import tencent.p455ns.C3561g;
import tencent.p455ns.LazyJVM;
import tencent.p486os.C4211b;
import tencent.p517ps.Continuation;
import tencent.p578rr.AbstractC5237j;
import tencent.p579rs.AbstractC5241c;
import tencent.p671ur.CompositeException;
import tencent.p671ur.MissingBackpressureException;
import tencent.p671ur.OnErrorNotImplementedException;
import tencent.p671ur.UndeliverableException;
import tencent.p672us.Functions;
import tencent.p702vr.AbstractC5960c;
import tencent.p703vs.C5964j;
import tencent.p703vs.ClassBasedDeclarationContainer;
import tencent.p796ys.KClass;

/* renamed from: tencent.js.a */
/* loaded from: classes.dex */
public final class RxJavaPlugins {

    /* renamed from: a */
    public static volatile AbstractC5960c<? super Throwable> f12021a;

    /* renamed from: a */
    public static AbstractC5237j m7690a(Callable<AbstractC5237j> callable) {
        try {
            AbstractC5237j call = callable.call();
            Objects.requireNonNull(call, "Scheduler Callable result can't be null");
            return call;
        } catch (Throwable th) {
            throw ExceptionHelper.m8069a(th);
        }
    }

    /* renamed from: b */
    public static final <T> int m7689b(Iterable<? extends T> iterable, int i) {
        C5964j.m2153e(iterable, "<this>");
        return iterable instanceof Collection ? ((Collection) iterable).size() : i;
    }

    /* renamed from: c */
    public static final Object m7688c(Throwable th) {
        C5964j.m2153e(th, "exception");
        return new C3561g(th);
    }

    /* renamed from: d */
    public static final boolean m7687d(char c, char c2, boolean z) {
        if (c == c2) {
            return true;
        }
        if (!z) {
            return false;
        }
        char upperCase = Character.toUpperCase(c);
        char upperCase2 = Character.toUpperCase(c2);
        return upperCase == upperCase2 || Character.toLowerCase(upperCase) == Character.toLowerCase(upperCase2);
    }

    /* renamed from: e */
    public static PositionData m7686e(List<PositionData> list, int i) {
        PositionData aVar;
        if (i >= 0 && i <= list.size() - 1) {
            return list.get(i);
        }
        PositionData aVar2 = new PositionData();
        if (i < 0) {
            aVar = list.get(0);
        } else {
            i = (i - list.size()) + 1;
            aVar = list.get(list.size() - 1);
        }
        aVar2.f10430a = (aVar.m8219b() * i) + aVar.f10430a;
        aVar2.f10431b = aVar.f10431b;
        aVar2.f10432c = (aVar.m8219b() * i) + aVar.f10432c;
        aVar2.f10433d = aVar.f10433d;
        aVar2.f10434e = (aVar.m8219b() * i) + aVar.f10434e;
        aVar2.f10435f = aVar.f10435f;
        aVar2.f10436g = (aVar.m8219b() * i) + aVar.f10436g;
        aVar2.f10437h = aVar.f10437h;
        return aVar2;
    }

    /* renamed from: f */
    public static final <T> Class<T> m7685f(KClass<T> bVar) {
        C5964j.m2153e(bVar, "<this>");
        Class<T> cls = (Class<T>) ((ClassBasedDeclarationContainer) bVar).mo2145a();
        if (!cls.isPrimitive()) {
            return cls;
        }
        String name = cls.getName();
        switch (name.hashCode()) {
            case -1325958191:
                return !name.equals("double") ? cls : Double.class;
            case 104431:
                return !name.equals("int") ? cls : Integer.class;
            case 3039496:
                return !name.equals("byte") ? cls : Byte.class;
            case 3052374:
                return !name.equals("char") ? cls : Character.class;
            case 3327612:
                return !name.equals("long") ? cls : Long.class;
            case 3625364:
                return !name.equals("void") ? cls : Void.class;
            case 64711720:
                return !name.equals("boolean") ? cls : Boolean.class;
            case 97526364:
                return !name.equals("float") ? cls : Float.class;
            case 109413500:
                return !name.equals("short") ? cls : Short.class;
            default:
                return cls;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: g */
    public static final <T> Continuation<T> m7684g(Continuation<? super T> aVar) {
        C5964j.m2153e(aVar, "<this>");
        AbstractC5241c cVar = aVar instanceof AbstractC5241c ? (AbstractC5241c) aVar : null;
        return cVar == null ? aVar : (Continuation<T>) cVar.m3700e();
    }

    /* renamed from: h */
    public static final boolean m7683h(char c) {
        return Character.isWhitespace(c) || Character.isSpaceChar(c);
    }

    /* renamed from: i */
    public static final <T> AbstractC3560e<T> m7682i(Functions<? extends T> aVar) {
        C5964j.m2153e(aVar, "initializer");
        return new LazyJVM(aVar, null, 2);
    }

    /* renamed from: j */
    public static final <T> List<T> m7681j(T t) {
        List<T> singletonList = Collections.singletonList(t);
        C5964j.m2154d(singletonList, "singletonList(element)");
        return singletonList;
    }

    /* renamed from: k */
    public static final int m7680k(int i) {
        if (i < 0) {
            return i;
        }
        if (i < 3) {
            return i + 1;
        }
        if (i < 1073741824) {
            return (int) ((i / 0.75f) + 1.0f);
        }
        return Integer.MAX_VALUE;
    }

    /* renamed from: l */
    public static final int m7679l(int i, int i2) {
        int i3 = i % i2;
        return i3 >= 0 ? i3 : i3 + i2;
    }

    /* renamed from: m */
    public static void m7678m(Throwable th) {
        AbstractC5960c<? super Throwable> cVar = f12021a;
        if (th == null) {
            th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        } else {
            boolean z = true;
            if (!(th instanceof OnErrorNotImplementedException) && !(th instanceof MissingBackpressureException) && !(th instanceof IllegalStateException) && !(th instanceof NullPointerException) && !(th instanceof IllegalArgumentException) && !(th instanceof CompositeException)) {
                z = false;
            }
            if (!z) {
                th = new UndeliverableException(th);
            }
        }
        if (cVar != null) {
            try {
                cVar.accept(th);
                return;
            } catch (Throwable th2) {
                th2.printStackTrace();
                Thread currentThread = Thread.currentThread();
                currentThread.getUncaughtExceptionHandler().uncaughtException(currentThread, th2);
            }
        }
        th.printStackTrace();
        Thread currentThread2 = Thread.currentThread();
        currentThread2.getUncaughtExceptionHandler().uncaughtException(currentThread2, th);
    }

    /* renamed from: n */
    public static final <T> List<T> m7677n(Iterable<? extends T> iterable) {
        C5964j.m2153e(iterable, "<this>");
        List<T> n = C4211b.m5257n(iterable);
        Collections.shuffle(n);
        return n;
    }

    /* renamed from: o */
    public static final char m7676o(char[] cArr) {
        C5964j.m2153e(cArr, "<this>");
        int length = cArr.length;
        if (length == 0) {
            throw new NoSuchElementException("Array is empty.");
        } else if (length == 1) {
            return cArr[0];
        } else {
            throw new IllegalArgumentException("Array has more than one element.");
        }
    }
}
