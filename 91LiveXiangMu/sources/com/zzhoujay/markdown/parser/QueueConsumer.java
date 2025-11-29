package com.zzhoujay.markdown.parser;

/* loaded from: classes.dex */
public interface QueueConsumer {

    /* loaded from: classes.dex */
    public interface QueueProvider {
        LineQueue getQueue();
    }

    void setQueueProvider(QueueProvider queueProvider);
}
