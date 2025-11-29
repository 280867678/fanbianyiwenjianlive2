package com.seven.movie.dialog.view;

import com.common.use.util.TimerHandler;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: Access modifiers changed from: package-private */
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m104d2 = {"<anonymous>", "Lcom/common/use/util/TimerHandler;", "invoke"}, m103k = 3, m102mv = {1, 4, 0})
/* loaded from: classes11.dex */
public final class CountDownView$oneMinuteTimerHandler$2 extends Lambda implements Function0<TimerHandler> {
    final /* synthetic */ CountDownView this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CountDownView$oneMinuteTimerHandler$2(CountDownView countDownView) {
        super(0);
        this.this$0 = countDownView;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final TimerHandler invoke() {
        int i;
        i = this.this$0.MAX;
        return new TimerHandler(i, 1000);
    }
}
