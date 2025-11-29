package kotlin.p499d;

import android.support.p014f.C0460a;
import kotlin.AbstractC19145ae;
import kotlin.AbstractC19148ah;
import kotlin.AbstractC19741t;
import kotlin.internal.AbstractC19477f;
import kotlin.jvm.AbstractC19544e;
import kotlin.jvm.p509a.AbstractC19518b;
import org.jetbrains.annotations.AbstractC21187e;

@AbstractC19741t(m10024a = 2, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0018\u0010\u0000\u001a\u00020\u0001*\u0004\u0018\u00010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\u0001\u001a8\u0010\u0005\u001a\u0002H\u0006\"\n\b\u0000\u0010\u0007*\u0004\u0018\u00010\u0002\"\u0004\b\u0001\u0010\u0006*\u0002H\u00072\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u0002H\u0007\u0012\u0004\u0012\u0002H\u00060\tH\u0087\b¢\u0006\u0002\u0010\n¨\u0006\u000b"}, m10020e = {"closeFinally", "", "Ljava/lang/AutoCloseable;", "cause", "", "use", "R", C0460a.f1912er, "block", "Lkotlin/Function1;", "(Ljava/lang/AutoCloseable;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "kotlin-stdlib-jdk7"}, m10018g = "kotlin")
@AbstractC19544e(m10785a = "AutoCloseableKt")
/* renamed from: kotlin.d.a */
/* loaded from: classes.dex */
public final class C19412a {
    @AbstractC19148ah(m14484a = "1.2")
    @AbstractC19477f
    /* renamed from: a */
    private static final <T extends AutoCloseable, R> R m11351a(T t, AbstractC19518b<? super T, ? extends R> bVar) {
        th = null;
        try {
            return bVar.invoke(t);
        } finally {
            try {
            } finally {
            }
        }
    }

    @AbstractC19148ah(m14484a = "1.2")
    @AbstractC19145ae
    /* renamed from: a */
    public static final void m11352a(@AbstractC21187e AutoCloseable autoCloseable, @AbstractC21187e Throwable th) {
        if (autoCloseable != null) {
            if (th == null) {
                autoCloseable.close();
                return;
            }
            try {
                autoCloseable.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
        }
    }
}
