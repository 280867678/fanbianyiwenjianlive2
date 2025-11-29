package kotlin.jvm.internal;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.KTypeProjection;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: TypeReference.kt */
/* loaded from: classes.dex */
public final class TypeReference$asString$args$1 extends Lambda implements Function1<KTypeProjection, CharSequence> {
    public final /* synthetic */ TypeReference this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TypeReference$asString$args$1(TypeReference typeReference) {
        super(1);
        this.this$0 = typeReference;
    }

    @NotNull
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public final CharSequence mo238a(@NotNull KTypeProjection it) {
        String a;
        Intrinsics.m3923c(it, "it");
        a = this.this$0.m3874a(it);
        return a;
    }
}
