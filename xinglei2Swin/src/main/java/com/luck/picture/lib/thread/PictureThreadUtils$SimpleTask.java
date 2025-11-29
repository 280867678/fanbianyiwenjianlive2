package com.luck.picture.lib.thread;

import android.util.Log;
import com.luck.picture.lib.thread.PictureThreadUtils.Task;

public abstract class PictureThreadUtils$SimpleTask<T> extends Task<T> {
    public void onCancel() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("onCancel: ");
        stringBuilder.append(Thread.currentThread());
        Log.e("PictureThreadUtils", stringBuilder.toString());
    }

    public void onFail(Throwable th) {
        Log.e("PictureThreadUtils", "onFail: ", th);
    }
}
