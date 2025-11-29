package com.tomatolive.library.ui.view.task;

import com.tomatolive.library.model.TaskBoxEntity;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class TaskConstance {
    private List<TaskBoxEntity> mData = new ArrayList();
    private String opentime = "0";
    public boolean isPushInBackground = false;

    /* loaded from: classes2.dex */
    private static class LazyHolder {
        private static final TaskConstance INSTANCE = new TaskConstance();

        private LazyHolder() {
        }
    }

    /* loaded from: classes2.dex */
    public enum State {
        INIT(0),
        DURING(1),
        RECEIVED(2);
        
        private final int value;

        State(int i) {
            this.value = i;
        }

        public int value() {
            return this.value;
        }
    }

    public static TaskConstance getInstance() {
        return LazyHolder.INSTANCE;
    }

    public void clear() {
        clearList();
        setOpentime("0");
    }

    public void clearList() {
        this.mData.clear();
    }

    public String getOpentime() {
        return this.opentime;
    }

    public List<TaskBoxEntity> getmData() {
        return this.mData;
    }

    public void setOpentime(String str) {
        this.opentime = str;
    }

    public void setmData(List<TaskBoxEntity> list) {
        this.mData = list;
    }
}
