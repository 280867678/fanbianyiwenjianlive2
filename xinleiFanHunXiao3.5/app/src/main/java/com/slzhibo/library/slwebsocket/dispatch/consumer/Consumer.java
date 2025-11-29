package com.slzhibo.library.slwebsocket.dispatch.consumer;

import com.slzhibo.library.slwebsocket.dispatch.message.Message;

/* loaded from: classes6.dex */
public interface Consumer<E extends Message> {
    void handleMessage(E e);
}
