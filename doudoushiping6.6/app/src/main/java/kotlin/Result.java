package kotlin;

import android.support.p014f.C0460a;
import com.tomatolive.library.utils.LogConstants;
import com.umeng.socialize.net.dplus.C16398a;
import java.io.Serializable;
import kotlin.internal.AbstractC19477f;
import kotlin.jvm.AbstractC19542c;
import kotlin.jvm.internal.C19563ae;
import kotlin.jvm.internal.C19599u;
import org.jetbrains.annotations.AbstractC21186d;
import org.jetbrains.annotations.AbstractC21187e;

@AbstractC19148ah(m14484a = "1.3")
@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0087@\u0018\u0000 \u001e*\u0006\b\u0000\u0010\u0001 \u00012\u00060\u0002j\u0002`\u0003:\u0002\u001e\u001fB\u0016\b\u0001\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\u0010\u001a\u00020\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÖ\u0003J\u000f\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00018\u0000H\u0087\b¢\u0006\u0004\b\u0017\u0010\u0007J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\u000f\u0010\u001a\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0011\u0010\b\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0000X\u0081\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u000e\u0010\u000fø\u0001\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006 "}, m10020e = {"Lkotlin/Result;", C0460a.f1912er, "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "value", "", "constructor-impl", "(Ljava/lang/Object;)Ljava/lang/Object;", "isFailure", "", "isFailure-impl", "(Ljava/lang/Object;)Z", LogConstants.IS_SUCCESS, "isSuccess-impl", "value$annotations", "()V", "equals", "other", "exceptionOrNull", "", "exceptionOrNull-impl", "(Ljava/lang/Object;)Ljava/lang/Throwable;", "getOrNull", "getOrNull-impl", "hashCode", "", "toString", "", "toString-impl", "(Ljava/lang/Object;)Ljava/lang/String;", "Companion", "Failure", "kotlin-stdlib"})
/* loaded from: classes.dex */
public final class Result<T> implements Serializable {
    public static final C19115a Companion = new C19115a(null);
    @AbstractC21187e
    private final Object value;

    @AbstractC21186d
    /* renamed from: box-impl  reason: not valid java name */
    public static final /* synthetic */ Result m73602boximpl(@AbstractC21187e Object obj) {
        return new Result(obj);
    }

    @AbstractC21186d
    @AbstractC19145ae
    /* renamed from: constructor-impl  reason: not valid java name */
    public static Object m73603constructorimpl(@AbstractC21187e Object obj) {
        return obj;
    }

    /* renamed from: equals-impl  reason: not valid java name */
    public static boolean m73604equalsimpl(Object obj, @AbstractC21187e Object obj2) {
        return (obj2 instanceof Result) && C19563ae.m10758a(obj, ((Result) obj2).m73611unboximpl());
    }

    /* renamed from: equals-impl0  reason: not valid java name */
    public static final boolean m73605equalsimpl0(@AbstractC21187e Object obj, @AbstractC21187e Object obj2) {
        throw null;
    }

    /* renamed from: hashCode-impl  reason: not valid java name */
    public static int m73607hashCodeimpl(Object obj) {
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }

    @AbstractC19145ae
    public static /* synthetic */ void value$annotations() {
    }

    public boolean equals(Object obj) {
        return m73604equalsimpl(this.value, obj);
    }

    public int hashCode() {
        return m73607hashCodeimpl(this.value);
    }

    @AbstractC21186d
    public String toString() {
        return m73610toStringimpl(this.value);
    }

    @AbstractC21187e
    /* renamed from: unbox-impl  reason: not valid java name */
    public final /* synthetic */ Object m73611unboximpl() {
        return this.value;
    }

    @AbstractC19145ae
    private /* synthetic */ Result(@AbstractC21187e Object obj) {
        this.value = obj;
    }

    /* renamed from: isSuccess-impl  reason: not valid java name */
    public static final boolean m73609isSuccessimpl(Object obj) {
        return !(obj instanceof Failure);
    }

    /* renamed from: isFailure-impl  reason: not valid java name */
    public static final boolean m73608isFailureimpl(Object obj) {
        return obj instanceof Failure;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @AbstractC19477f
    /* renamed from: a */
    private static final T m14592a(Object obj) {
        if (m73608isFailureimpl(obj)) {
            return null;
        }
        return obj;
    }

    @AbstractC21187e
    /* renamed from: exceptionOrNull-impl  reason: not valid java name */
    public static final Throwable m73606exceptionOrNullimpl(Object obj) {
        if (obj instanceof Failure) {
            return ((Failure) obj).exception;
        }
        return null;
    }

    @AbstractC21186d
    /* renamed from: toString-impl  reason: not valid java name */
    public static String m73610toStringimpl(Object obj) {
        if (obj instanceof Failure) {
            return obj.toString();
        }
        return "Success(" + obj + ')';
    }

    @AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J%\u0010\u0003\u001a\b\u0012\u0004\u0012\u0002H\u00050\u0004\"\u0004\b\u0001\u0010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0087\bø\u0001\u0000¢\u0006\u0002\u0010\bJ%\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\u00050\u0004\"\u0004\b\u0001\u0010\u00052\u0006\u0010\n\u001a\u0002H\u0005H\u0087\bø\u0001\u0000¢\u0006\u0002\u0010\u000b\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\f"}, m10020e = {"Lkotlin/Result$Companion;", "", "()V", "failure", "Lkotlin/Result;", C0460a.f1912er, "exception", "", "(Ljava/lang/Throwable;)Ljava/lang/Object;", C16398a.f51290X, "value", "(Ljava/lang/Object;)Ljava/lang/Object;", "kotlin-stdlib"})
    /* renamed from: kotlin.Result$a */
    /* loaded from: classes.dex */
    public static final class C19115a {
        private C19115a() {
        }

        public /* synthetic */ C19115a(C19599u uVar) {
            this();
        }

        @AbstractC19477f
        /* renamed from: a */
        private final <T> Object m14591a(T t) {
            return Result.m73603constructorimpl(t);
        }

        @AbstractC19477f
        /* renamed from: a */
        private final <T> Object m14590a(Throwable th) {
            return Result.m73603constructorimpl(C19147ag.m14494a(th));
        }
    }

    @AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0000\u0018\u00002\u00060\u0001j\u0002`\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0013\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0096\u0002J\b\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\rH\u0016R\u0010\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m10020e = {"Lkotlin/Result$Failure;", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "exception", "", "(Ljava/lang/Throwable;)V", "equals", "", "other", "", "hashCode", "", "toString", "", "kotlin-stdlib"})
    /* loaded from: classes.dex */
    public static final class Failure implements Serializable {
        @AbstractC19542c
        @AbstractC21186d
        public final Throwable exception;

        public Failure(@AbstractC21186d Throwable exception) {
            C19563ae.m10736f(exception, "exception");
            this.exception = exception;
        }

        public boolean equals(@AbstractC21187e Object obj) {
            return (obj instanceof Failure) && C19563ae.m10758a(this.exception, ((Failure) obj).exception);
        }

        public int hashCode() {
            return this.exception.hashCode();
        }

        @AbstractC21186d
        public String toString() {
            return "Failure(" + this.exception + ')';
        }
    }
}
