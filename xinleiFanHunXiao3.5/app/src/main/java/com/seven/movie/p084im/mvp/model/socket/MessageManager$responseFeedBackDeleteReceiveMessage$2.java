package com.seven.movie.p084im.mvp.model.socket;

import com.seven.movie.p084im.mvp.model.socket.response.feedback.ResponseFeedBackDeleteReceiveMessage;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: Access modifiers changed from: package-private */
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m104d2 = {"<anonymous>", "Lcom/seven/movie/im/mvp/model/socket/response/feedback/ResponseFeedBackDeleteReceiveMessage;", "invoke"}, m103k = 3, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.im.mvp.model.socket.MessageManager$responseFeedBackDeleteReceiveMessage$2 */
/* loaded from: classes13.dex */
public final class MessageManager$responseFeedBackDeleteReceiveMessage$2 extends Lambda implements Function0<ResponseFeedBackDeleteReceiveMessage> {
    public static final MessageManager$responseFeedBackDeleteReceiveMessage$2 INSTANCE = new MessageManager$responseFeedBackDeleteReceiveMessage$2();

    MessageManager$responseFeedBackDeleteReceiveMessage$2() {
        super(0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final ResponseFeedBackDeleteReceiveMessage invoke() {
        return new ResponseFeedBackDeleteReceiveMessage();
    }
}
