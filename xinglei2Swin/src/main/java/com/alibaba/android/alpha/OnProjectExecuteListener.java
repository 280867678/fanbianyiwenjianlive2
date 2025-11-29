package com.alibaba.android.alpha;

public interface OnProjectExecuteListener {
    void onProjectFinish();

    void onProjectStart();

    void onTaskFinish(String str);

    void onTaskStart(Task task);
}
