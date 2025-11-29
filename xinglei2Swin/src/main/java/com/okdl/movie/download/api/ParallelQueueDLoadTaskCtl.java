package com.okdl.movie.download.api;

public interface ParallelQueueDLoadTaskCtl {
    void deleteAndProcessCalls(String str);

    void pauseAndProcessCalls(String str);

    void startAndPauseAnother(String str);
}
