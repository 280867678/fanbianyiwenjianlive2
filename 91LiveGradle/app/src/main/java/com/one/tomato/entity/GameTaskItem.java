package com.one.tomato.entity;

import java.util.ArrayList;

/* loaded from: classes3.dex */
public class GameTaskItem {
    public ArrayList<Task> list;

    /* loaded from: classes3.dex */
    public static class Task implements Comparable<Task> {
        public int rewardMoney;
        public int rewardVip;
        public int schedule;
        public int status;
        public int target;
        public String taskType;
        public String title;

        public int compareTo(Task task) {
            return this.status > task.status ? -1 : 1;
        }
    }
}
