package kotlin.coroutines;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* compiled from: CoroutineContextImpl.kt */
/* loaded from: classes.dex */
final class CombinedContext$toString$1 extends Lambda implements Function2<String, CoroutineContext.Element, String> {

    /* renamed from: b */
    public static final CombinedContext$toString$1 f40421b = new CombinedContext$toString$1();

    public CombinedContext$toString$1() {
        super(2);
    }

    @NotNull
    /* renamed from: a */
    public final String mo3665b(@NotNull String acc, @NotNull CoroutineContext.Element element) {
        Intrinsics.m3923c(acc, "acc");
        Intrinsics.m3923c(element, "element");
        if (acc.length() == 0) {
            return element.toString();
        }
        return acc + ", " + element;
    }
}
