package kotlin;

import java.io.PrintStream;
import java.io.PrintWriter;
import kotlin.internal.AbstractC19477f;
import kotlin.internal.C19484l;
import kotlin.jvm.internal.C19563ae;
import org.jetbrains.annotations.AbstractC21186d;

/* JADX INFO: Access modifiers changed from: package-private */
@AbstractC19741t(m10024a = 5, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000&\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0012\u0010\b\u001a\u00020\t*\u00020\u00032\u0006\u0010\n\u001a\u00020\u0003\u001a\r\u0010\u000b\u001a\u00020\t*\u00020\u0003H\u0087\b\u001a\u0015\u0010\u000b\u001a\u00020\t*\u00020\u00032\u0006\u0010\f\u001a\u00020\rH\u0087\b\u001a\u0015\u0010\u000b\u001a\u00020\t*\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000fH\u0087\b\"!\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u00038F¢\u0006\f\u0012\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, m10020e = {"stackTrace", "", "Ljava/lang/StackTraceElement;", "", "stackTrace$annotations", "(Ljava/lang/Throwable;)V", "getStackTrace", "(Ljava/lang/Throwable;)[Ljava/lang/StackTraceElement;", "addSuppressed", "", "exception", "printStackTrace", "stream", "Ljava/io/PrintStream;", "writer", "Ljava/io/PrintWriter;", "kotlin-stdlib"}, m10019f = "kotlin/ExceptionsKt", m10017h = 1)
/* renamed from: kotlin.f */
/* loaded from: classes.dex */
public class C19415f {
    /* renamed from: a */
    public static /* synthetic */ void m11349a(Throwable th) {
    }

    @AbstractC19477f
    /* renamed from: c */
    private static final void m11344c(@AbstractC21186d Throwable th) {
        if (th != null) {
            th.printStackTrace();
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type java.lang.Throwable");
    }

    @AbstractC19477f
    /* renamed from: a */
    private static final void m11347a(@AbstractC21186d Throwable th, PrintWriter printWriter) {
        if (th != null) {
            th.printStackTrace(printWriter);
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type java.lang.Throwable");
    }

    @AbstractC19477f
    /* renamed from: a */
    private static final void m11348a(@AbstractC21186d Throwable th, PrintStream printStream) {
        if (th != null) {
            th.printStackTrace(printStream);
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type java.lang.Throwable");
    }

    @AbstractC21186d
    /* renamed from: b */
    public static final StackTraceElement[] m11345b(@AbstractC21186d Throwable stackTrace) {
        C19563ae.m10736f(stackTrace, "$this$stackTrace");
        StackTraceElement[] stackTrace2 = stackTrace.getStackTrace();
        if (stackTrace2 == null) {
            C19563ae.m10770a();
        }
        return stackTrace2;
    }

    /* renamed from: a */
    public static final void m11346a(@AbstractC21186d Throwable addSuppressed, @AbstractC21186d Throwable exception) {
        C19563ae.m10736f(addSuppressed, "$this$addSuppressed");
        C19563ae.m10736f(exception, "exception");
        C19484l.f60043a.mo10989a(addSuppressed, exception);
    }
}
