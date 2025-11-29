package com.seven.movie.msg.app.service;

import com.common.use.util.TimerHandler;
import kotlin.Metadata;

/* JADX INFO: Access modifiers changed from: package-private */
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m104d2 = {"<anonymous>", "", "intervalTime", "", "execInterval"}, m103k = 3, m102mv = {1, 4, 0})
/* loaded from: classes14.dex */
public final class MessageEventService$startService$1 implements TimerHandler.ExecTimerListener {
    public static final MessageEventService$startService$1 INSTANCE = new MessageEventService$startService$1();

    MessageEventService$startService$1() {
    }

    @Override // com.common.use.util.TimerHandler.ExecTimerListener
    public /* synthetic */ void autoFinish() {
        TimerHandler.ExecTimerListener.CC.$default$autoFinish(this);
    }

    @Override // com.common.use.util.TimerHandler.ExecTimerListener
    public final void execInterval(int i) {
        MessageEventService.INSTANCE.redTask();
    }
}
