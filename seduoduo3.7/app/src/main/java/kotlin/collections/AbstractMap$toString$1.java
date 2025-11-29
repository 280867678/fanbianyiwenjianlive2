package kotlin.collections;

import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* compiled from: AbstractMap.kt */
/* loaded from: classes.dex */
final class AbstractMap$toString$1 extends Lambda implements Function1<Map.Entry<? extends K, ? extends V>, CharSequence> {
    public final /* synthetic */ AbstractMap this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractMap$toString$1(AbstractMap abstractMap) {
        super(1);
        this.this$0 = abstractMap;
    }

    @NotNull
    /* renamed from: a */
    public final CharSequence mo238a(@NotNull Map.Entry<? extends K, ? extends V> it) {
        String b;
        Intrinsics.m3923c(it, "it");
        b = this.this$0.m4301b((Map.Entry) it);
        return b;
    }
}
