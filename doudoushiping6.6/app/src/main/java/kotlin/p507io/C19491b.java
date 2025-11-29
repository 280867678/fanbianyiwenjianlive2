package kotlin.p507io;

import android.support.p014f.C0460a;
import java.io.Closeable;
import kotlin.AbstractC19145ae;
import kotlin.AbstractC19148ah;
import kotlin.AbstractC19741t;
import kotlin.C19413e;
import kotlin.internal.AbstractC19477f;
import kotlin.internal.C19484l;
import kotlin.jvm.AbstractC19544e;
import kotlin.jvm.internal.C19560ab;
import kotlin.jvm.p509a.AbstractC19518b;
import org.jetbrains.annotations.AbstractC21187e;

@AbstractC19741t(m10024a = 2, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0018\u0010\u0000\u001a\u00020\u0001*\u0004\u0018\u00010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\u0001\u001a;\u0010\u0005\u001a\u0002H\u0006\"\n\b\u0000\u0010\u0007*\u0004\u0018\u00010\u0002\"\u0004\b\u0001\u0010\u0006*\u0002H\u00072\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u0002H\u0007\u0012\u0004\u0012\u0002H\u00060\tH\u0087\bø\u0001\u0000¢\u0006\u0002\u0010\u000b\u0082\u0002\b\n\u0006\b\u0011(\n0\u0001¨\u0006\f"}, m10020e = {"closeFinally", "", "Ljava/io/Closeable;", "cause", "", "use", "R", C0460a.f1912er, "block", "Lkotlin/Function1;", "Requires newer compiler version to be inlined correctly.", "(Ljava/io/Closeable;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "kotlin-stdlib"})
@AbstractC19544e(m10785a = "CloseableKt")
/* renamed from: kotlin.io.b */
/* loaded from: classes.dex */
public final class C19491b {
    @AbstractC19477f
    /* renamed from: a */
    private static final <T extends Closeable, R> R m10939a(T t, AbstractC19518b<? super T, ? extends R> bVar) {
        Throwable th = null;
        try {
            R invoke = bVar.invoke(t);
            C19560ab.m10775b(1);
            if (C19484l.m10986a(1, 1, 0)) {
                m10940a(t, th);
            } else if (t != null) {
                t.close();
            }
            C19560ab.m10774c(1);
            return invoke;
        } finally {
            try {
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @AbstractC19148ah(m14484a = "1.1")
    @AbstractC19145ae
    /* renamed from: a */
    public static final void m10940a(@AbstractC21187e Closeable closeable, @AbstractC21187e Throwable th) {
        if (closeable != null) {
            if (th == null) {
                closeable.close();
                return;
            }
            try {
                closeable.close();
            } catch (Throwable th2) {
                C19413e.m11346a(th, th2);
            }
        }
    }
}
