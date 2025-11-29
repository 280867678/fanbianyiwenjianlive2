package kotlin.comparisons;

import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.Nullable;

/* renamed from: kotlin.comparisons.ComparisonsKt__ComparisonsKt */
/* loaded from: classes.dex */
public class Comparisons {
    /* renamed from: b */
    public static final <T> int m4033b(T t, T t2, Function1<? super T, ? extends Comparable<?>>[] function1Arr) {
        for (Function1<? super T, ? extends Comparable<?>> function1 : function1Arr) {
            int a = m4035a(function1.mo238a(t), function1.mo238a(t2));
            if (a != 0) {
                return a;
            }
        }
        return 0;
    }

    /* renamed from: a */
    public static final <T extends Comparable<?>> int m4035a(@Nullable T t, @Nullable T t2) {
        if (t == t2) {
            return 0;
        }
        if (t == null) {
            return -1;
        }
        if (t2 == null) {
            return 1;
        }
        return t.compareTo(t2);
    }
}
