package com.okdl.movie.download.api;

/* loaded from: classes7.dex */
public interface ParallelQueueDLoadTaskCtl {
    void deleteAndProcessCalls(String str);

    void pauseAndProcessCalls(String str);

    void startAndPauseAnother(String str);
}
