package com.okdl.movie.download;

import com.okdl.movie.download.api.FFConcatListener;
import java.util.List;

/* loaded from: classes8.dex */
public class HFFConcatCreator {
    private static HFFConcatCreator singleton;
    private FFConcatTask mFFConcatTask;

    public static HFFConcatCreator with() {
        synchronized (HFFConcatCreator.class) {
            if (singleton == null) {
                singleton = new HFFConcatCreator();
            }
        }
        return singleton;
    }

    public void createFFConcatTask(List<String> list, FFConcatListener fFConcatListener) {
        this.mFFConcatTask = new FFConcatTask();
        this.mFFConcatTask.createFFConcatFile(list, fFConcatListener);
    }
}
