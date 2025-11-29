package com.seven.movie.im.websocket;

import com.common.use.util.TimerHandler.ExecTimerListener;
import com.common.use.util.TimerHandler.ExecTimerListener.-CC;
import com.google.android.exoplayer2.DefaultRenderersFactory;
import java.util.HashSet;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import timber.log.Timber;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "", "execInterval"}, k = 3, mv = {1, 4, 0})
final class WebSocketManager$checkMessage$1 implements ExecTimerListener {
    public static final WebSocketManager$checkMessage$1 INSTANCE = new WebSocketManager$checkMessage$1();

    WebSocketManager$checkMessage$1() {
    }

    public /* synthetic */ void autoFinish() {
        -CC.$default$autoFinish(this);
    }

    public final void execInterval(int i) {
        Timber.tag("WebSocket").i("checkMessage", new Object[0]);
        Iterable<Number> hashSet = new HashSet();
        for (Object next : WebSocketManager.INSTANCE.getSendingMessage().keySet()) {
            Intrinsics.checkNotNullExpressionValue(next, "key.next()");
            int intValue = ((Number) next).intValue();
            Pair pair = (Pair) WebSocketManager.INSTANCE.getSendingMessage().get(Integer.valueOf(intValue));
            Long l = pair != null ? (Long) pair.getFirst() : null;
            if (System.currentTimeMillis() - (l != null ? l.longValue() : 0) > DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS) {
                if (pair != null) {
                    HSocketSendListener hSocketSendListener = (HSocketSendListener) pair.getSecond();
                    if (hSocketSendListener != null) {
                        hSocketSendListener.onError(0, "");
                    }
                }
                hashSet.add(Integer.valueOf(intValue));
            }
        }
        for (Number intValue2 : hashSet) {
            WebSocketManager.INSTANCE.getSendingMessage().remove(Integer.valueOf(intValue2.intValue()));
        }
    }
}
