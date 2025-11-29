package com.dueeeke.videoplayer.player;

public abstract class ProgressManager {
    public abstract long getSavedProgress(String str);

    public abstract void saveProgress(String str, long j);
}
