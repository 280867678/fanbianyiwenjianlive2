package com.seven.movie.commonservice.game.listener;

import com.seven.movie.commonservice.p071im.bean.SendMessageInfo;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0016\u0010\u0006\u001a\u00020\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\bH&¨\u0006\t"}, m104d2 = {"Lcom/seven/movie/commonservice/game/listener/SocketListener;", "", "receiveMessage", "", "messge", "", "sendMessageError", "sendMessageInfo", "Lcom/seven/movie/commonservice/im/bean/SendMessageInfo;", "CommonService_release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes10.dex */
public interface SocketListener {
    void receiveMessage(@NotNull byte[] bArr);

    void sendMessageError(@NotNull SendMessageInfo<Object> sendMessageInfo);
}
