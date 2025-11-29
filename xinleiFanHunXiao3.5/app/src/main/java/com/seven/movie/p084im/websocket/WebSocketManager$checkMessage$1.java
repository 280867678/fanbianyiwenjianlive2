package com.seven.movie.p084im.websocket;

import com.common.use.util.TimerHandler;
import com.google.android.exoplayer2.DefaultRenderersFactory;
import java.util.HashSet;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import timber.log.Timber;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m104d2 = {"<anonymous>", "", "it", "", "execInterval"}, m103k = 3, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.im.websocket.WebSocketManager$checkMessage$1 */
/* loaded from: classes13.dex */
final class WebSocketManager$checkMessage$1 implements TimerHandler.ExecTimerListener {
    public static final WebSocketManager$checkMessage$1 INSTANCE = new WebSocketManager$checkMessage$1();

    WebSocketManager$checkMessage$1() {
    }

    @Override // com.common.use.util.TimerHandler.ExecTimerListener
    public /* synthetic */ void autoFinish() {
        TimerHandler.ExecTimerListener.CC.$default$autoFinish(this);
    }

    @Override // com.common.use.util.TimerHandler.ExecTimerListener
    public final void execInterval(int i) {
        HSocketSendListener second;
        Timber.tag("WebSocket").mo18i("checkMessage", new Object[0]);
        HashSet<Number> hashSet = new HashSet();
        for (Integer num : WebSocketManager.INSTANCE.getSendingMessage().keySet()) {
            Intrinsics.checkNotNullExpressionValue(num, "key.next()");
            int intValue = num.intValue();
            Pair<Long, HSocketSendListener> pair = WebSocketManager.INSTANCE.getSendingMessage().get(Integer.valueOf(intValue));
            Long first = pair != null ? pair.getFirst() : null;
            if (System.currentTimeMillis() - (first != null ? first.longValue() : 0L) > DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS) {
                if (!(pair == null || (second = pair.getSecond()) == null)) {
                    second.onError(0, "");
                }
                hashSet.add(Integer.valueOf(intValue));
            }
        }
        for (Number number : hashSet) {
            WebSocketManager.INSTANCE.getSendingMessage().remove(Integer.valueOf(number.intValue()));
        }
    }
}
