package kotlin.collections;

import java.util.Set;
import kotlin.jvm.internal.h;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: Sets.kt */
/* loaded from: classes2.dex */
public class c0 extends b0 {
    public static final <T> Set<T> a() {
        return EmptySet.INSTANCE;
    }

    public static <T> Set<T> a(T... tArr) {
        h.b(tArr, "elements");
        return tArr.length > 0 ? g.c(tArr) : a();
    }
}
