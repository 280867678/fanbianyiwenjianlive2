package kotlinx.coroutines.internal;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.Result.Companion;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "e", "invoke"}, k = 3, mv = {1, 1, 16})
public final class ExceptionsConstuctorKt$safeCtor$1 extends Lambda implements Function1<Throwable, Throwable> {
    final /* synthetic */ Function1 $block;

    public ExceptionsConstuctorKt$safeCtor$1(Function1 function1) {
        this.$block = function1;
        super(1);
    }

    @Nullable
    public final Throwable invoke(@NotNull Throwable th) {
        Companion companion;
        try {
            companion = Result.Companion;
            th = Result.constructor-impl((Throwable) this.$block.invoke(th));
        } catch (Throwable th2) {
            companion = Result.Companion;
            th2 = Result.constructor-impl(ResultKt.createFailure(th2));
        }
        if (Result.isFailure-impl(th2)) {
            th2 = null;
        }
        return th2;
    }
}
