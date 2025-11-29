package com.seven.movie.msg.app.service;

import com.common.use.util.TimerHandler.ExecTimerListener;
import com.common.use.util.TimerHandler.ExecTimerListener.-CC;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "intervalTime", "", "execInterval"}, k = 3, mv = {1, 4, 0})
final class MessageEventService$startService$1 implements ExecTimerListener {
    public static final MessageEventService$startService$1 INSTANCE = new MessageEventService$startService$1();

    MessageEventService$startService$1() {
    }

    public /* synthetic */ void autoFinish() {
        -CC.$default$autoFinish(this);
    }

    public final void execInterval(int i) {
        MessageEventService.access$redTask(MessageEventService.INSTANCE);
    }
}
