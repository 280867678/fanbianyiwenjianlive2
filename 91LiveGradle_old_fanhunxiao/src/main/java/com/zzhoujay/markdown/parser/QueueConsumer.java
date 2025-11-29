package com.zzhoujay.markdown.parser;

public interface QueueConsumer {

    public interface QueueProvider {
        LineQueue getQueue();
    }

    void setQueueProvider(QueueProvider queueProvider);
}
