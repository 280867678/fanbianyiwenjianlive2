package com.alibaba.android.alpha;

/* loaded from: classes.dex */
public interface OnProjectExecuteListener {
    void onProjectFinish();

    void onProjectStart();

    void onTaskFinish(String str);

    void onTaskStart(Task task);
}
