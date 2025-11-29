package kotlinx.coroutines.flow.internal;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.channels.ReceiveChannel;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003\"\u0004\b\u0002\u0010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\n¢\u0006\u0002\b\u0007¨\u0006\b"}, d2 = {"<anonymous>", "", "T1", "T2", "R", "it", "", "invoke", "kotlinx/coroutines/flow/internal/CombineKt$zipImpl$1$1$1"}, k = 3, mv = {1, 1, 16})
final class CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1$1 extends Lambda implements Function1<Throwable, Unit> {
    final /* synthetic */ ReceiveChannel $first;
    final /* synthetic */ CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1 this$0;

    CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1$1(CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1 combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1, ReceiveChannel receiveChannel) {
        this.this$0 = combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1;
        this.$first = receiveChannel;
        super(1);
    }

    public final void invoke(@Nullable Throwable th) {
        if (this.$first.isClosedForReceive() == null) {
            this.$first.cancel(new AbortFlowException(this.this$0.$this_unsafeFlow));
        }
    }
}
