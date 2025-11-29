package kotlin;

import android.support.p014f.C0460a;
import kotlin.Result;
import kotlin.internal.AbstractC19477f;
import kotlin.jvm.internal.C19563ae;
import kotlin.jvm.p509a.AbstractC19517a;
import kotlin.jvm.p509a.AbstractC19518b;
import org.jetbrains.annotations.AbstractC21186d;

@AbstractC19741t(m10024a = 2, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000:\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0001\u001a+\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00060\u0005\"\u0004\b\u0000\u0010\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u0002H\u00060\bH\u0087\bø\u0001\u0000¢\u0006\u0002\u0010\t\u001a\u0084\u0001\u0010\n\u001a\u0002H\u0006\"\u0004\b\u0000\u0010\u0006\"\u0004\b\u0001\u0010\u000b*\b\u0012\u0004\u0012\u0002H\u000b0\u00052!\u0010\f\u001a\u001d\u0012\u0013\u0012\u0011H\u000b¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u0002H\u00060\r2!\u0010\u0011\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0002\u0012\u0004\u0012\u0002H\u00060\rH\u0087\bø\u0001\u0000\u0082\u0002\u0014\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0000\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0000¢\u0006\u0002\u0010\u0012\u001a3\u0010\u0013\u001a\u0002H\u0006\"\u0004\b\u0000\u0010\u0006\"\b\b\u0001\u0010\u000b*\u0002H\u0006*\b\u0012\u0004\u0012\u0002H\u000b0\u00052\u0006\u0010\u0014\u001a\u0002H\u0006H\u0087\bø\u0001\u0000¢\u0006\u0002\u0010\u0015\u001a[\u0010\u0016\u001a\u0002H\u0006\"\u0004\b\u0000\u0010\u0006\"\b\b\u0001\u0010\u000b*\u0002H\u0006*\b\u0012\u0004\u0012\u0002H\u000b0\u00052!\u0010\u0011\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0002\u0012\u0004\u0012\u0002H\u00060\rH\u0087\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0000¢\u0006\u0002\u0010\u0017\u001a!\u0010\u0018\u001a\u0002H\u000b\"\u0004\b\u0000\u0010\u000b*\b\u0012\u0004\u0012\u0002H\u000b0\u0005H\u0087\bø\u0001\u0000¢\u0006\u0002\u0010\u0019\u001a]\u0010\u001a\u001a\b\u0012\u0004\u0012\u0002H\u00060\u0005\"\u0004\b\u0000\u0010\u0006\"\u0004\b\u0001\u0010\u000b*\b\u0012\u0004\u0012\u0002H\u000b0\u00052!\u0010\u001b\u001a\u001d\u0012\u0013\u0012\u0011H\u000b¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u0002H\u00060\rH\u0087\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0000¢\u0006\u0002\u0010\u0017\u001aP\u0010\u001c\u001a\b\u0012\u0004\u0012\u0002H\u00060\u0005\"\u0004\b\u0000\u0010\u0006\"\u0004\b\u0001\u0010\u000b*\b\u0012\u0004\u0012\u0002H\u000b0\u00052!\u0010\u001b\u001a\u001d\u0012\u0013\u0012\u0011H\u000b¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u0002H\u00060\rH\u0087\bø\u0001\u0000¢\u0006\u0002\u0010\u0017\u001aW\u0010\u0011\u001a\b\u0012\u0004\u0012\u0002H\u000b0\u0005\"\u0004\b\u0000\u0010\u000b*\b\u0012\u0004\u0012\u0002H\u000b0\u00052!\u0010\u001d\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0002\u0012\u0004\u0012\u00020\u001e0\rH\u0087\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0000¢\u0006\u0002\u0010\u0017\u001aW\u0010\f\u001a\b\u0012\u0004\u0012\u0002H\u000b0\u0005\"\u0004\b\u0000\u0010\u000b*\b\u0012\u0004\u0012\u0002H\u000b0\u00052!\u0010\u001d\u001a\u001d\u0012\u0013\u0012\u0011H\u000b¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u001e0\rH\u0087\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0000¢\u0006\u0002\u0010\u0017\u001aa\u0010\u001f\u001a\b\u0012\u0004\u0012\u0002H\u00060\u0005\"\u0004\b\u0000\u0010\u0006\"\b\b\u0001\u0010\u000b*\u0002H\u0006*\b\u0012\u0004\u0012\u0002H\u000b0\u00052!\u0010\u001b\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0002\u0012\u0004\u0012\u0002H\u00060\rH\u0087\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0000¢\u0006\u0002\u0010\u0017\u001aT\u0010 \u001a\b\u0012\u0004\u0012\u0002H\u00060\u0005\"\u0004\b\u0000\u0010\u0006\"\b\b\u0001\u0010\u000b*\u0002H\u0006*\b\u0012\u0004\u0012\u0002H\u000b0\u00052!\u0010\u001b\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0002\u0012\u0004\u0012\u0002H\u00060\rH\u0087\bø\u0001\u0000¢\u0006\u0002\u0010\u0017\u001a@\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00060\u0005\"\u0004\b\u0000\u0010\u000b\"\u0004\b\u0001\u0010\u0006*\u0002H\u000b2\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u0002H\u000b\u0012\u0004\u0012\u0002H\u00060\r¢\u0006\u0002\b!H\u0087\bø\u0001\u0000¢\u0006\u0002\u0010\u0017\u001a\u0018\u0010\"\u001a\u00020\u001e*\u0006\u0012\u0002\b\u00030\u0005H\u0001ø\u0001\u0000¢\u0006\u0002\u0010#\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006$"}, m10020e = {"createFailure", "", "exception", "", "runCatching", "Lkotlin/Result;", "R", "block", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "fold", C0460a.f1912er, "onSuccess", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "value", "onFailure", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "getOrDefault", "defaultValue", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "getOrElse", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "getOrThrow", "(Ljava/lang/Object;)Ljava/lang/Object;", "map", "transform", "mapCatching", "action", "", "recover", "recoverCatching", "Lkotlin/ExtensionFunctionType;", "throwOnFailure", "(Ljava/lang/Object;)V", "kotlin-stdlib"})
/* renamed from: kotlin.ag */
/* loaded from: classes.dex */
public final class C19147ag {
    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC21186d
    @AbstractC19145ae
    /* renamed from: a */
    public static final Object m14494a(@AbstractC21186d Throwable exception) {
        C19563ae.m10736f(exception, "exception");
        return new Result.Failure(exception);
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19145ae
    /* renamed from: a */
    public static final void m14498a(@AbstractC21186d Object obj) {
        if (obj instanceof Result.Failure) {
            throw ((Result.Failure) obj).exception;
        }
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19477f
    /* renamed from: a */
    private static final <R> Object m14493a(AbstractC19517a<? extends R> aVar) {
        try {
            Result.C19115a aVar2 = Result.Companion;
            return Result.m73603constructorimpl(aVar.invoke());
        } catch (Throwable th) {
            Result.C19115a aVar3 = Result.Companion;
            return Result.m73603constructorimpl(m14494a(th));
        }
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19477f
    /* renamed from: a */
    private static final <T, R> Object m14496a(T t, AbstractC19518b<? super T, ? extends R> bVar) {
        try {
            Result.C19115a aVar = Result.Companion;
            return Result.m73603constructorimpl(bVar.invoke(t));
        } catch (Throwable th) {
            Result.C19115a aVar2 = Result.Companion;
            return Result.m73603constructorimpl(m14494a(th));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19477f
    /* renamed from: b */
    private static final <T> T m14492b(@AbstractC21186d Object obj) {
        m14498a(obj);
        return obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19477f
    /* renamed from: b */
    private static final <R, T extends R> R m14491b(@AbstractC21186d Object obj, AbstractC19518b<? super Throwable, ? extends R> bVar) {
        Throwable th = Result.m73606exceptionOrNullimpl(obj);
        return th == null ? obj : bVar.invoke(th);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19477f
    /* renamed from: a */
    private static final <R, T extends R> R m14497a(@AbstractC21186d Object obj, R r) {
        return Result.m73608isFailureimpl(obj) ? r : obj;
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19477f
    /* renamed from: a */
    private static final <R, T> R m14495a(@AbstractC21186d Object obj, AbstractC19518b<? super T, ? extends R> bVar, AbstractC19518b<? super Throwable, ? extends R> bVar2) {
        Throwable th = Result.m73606exceptionOrNullimpl(obj);
        if (th == null) {
            return bVar.invoke(obj);
        }
        return bVar2.invoke(th);
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19477f
    /* renamed from: c */
    private static final <R, T> Object m14490c(@AbstractC21186d Object obj, AbstractC19518b<? super T, ? extends R> bVar) {
        if (!Result.m73609isSuccessimpl(obj)) {
            return Result.m73603constructorimpl(obj);
        }
        Result.C19115a aVar = Result.Companion;
        return Result.m73603constructorimpl(bVar.invoke(obj));
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19477f
    /* renamed from: d */
    private static final <R, T> Object m14489d(@AbstractC21186d Object obj, AbstractC19518b<? super T, ? extends R> bVar) {
        if (!Result.m73609isSuccessimpl(obj)) {
            return Result.m73603constructorimpl(obj);
        }
        try {
            Result.C19115a aVar = Result.Companion;
            return Result.m73603constructorimpl(bVar.invoke(obj));
        } catch (Throwable th) {
            Result.C19115a aVar2 = Result.Companion;
            return Result.m73603constructorimpl(m14494a(th));
        }
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19477f
    /* renamed from: e */
    private static final <R, T extends R> Object m14488e(@AbstractC21186d Object obj, AbstractC19518b<? super Throwable, ? extends R> bVar) {
        Throwable th = Result.m73606exceptionOrNullimpl(obj);
        if (th == null) {
            return obj;
        }
        Result.C19115a aVar = Result.Companion;
        return Result.m73603constructorimpl(bVar.invoke(th));
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19477f
    /* renamed from: f */
    private static final <R, T extends R> Object m14487f(@AbstractC21186d Object obj, AbstractC19518b<? super Throwable, ? extends R> bVar) {
        Throwable th = Result.m73606exceptionOrNullimpl(obj);
        if (th == null) {
            return obj;
        }
        try {
            Result.C19115a aVar = Result.Companion;
            return Result.m73603constructorimpl(bVar.invoke(th));
        } catch (Throwable th2) {
            Result.C19115a aVar2 = Result.Companion;
            return Result.m73603constructorimpl(m14494a(th2));
        }
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19477f
    /* renamed from: g */
    private static final <T> Object m14486g(@AbstractC21186d Object obj, AbstractC19518b<? super Throwable, C19193bi> bVar) {
        Throwable th = Result.m73606exceptionOrNullimpl(obj);
        if (th != null) {
            bVar.invoke(th);
        }
        return obj;
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19477f
    /* renamed from: h */
    private static final <T> Object m14485h(@AbstractC21186d Object obj, AbstractC19518b<? super T, C19193bi> bVar) {
        if (Result.m73609isSuccessimpl(obj)) {
            bVar.invoke(obj);
        }
        return obj;
    }
}
