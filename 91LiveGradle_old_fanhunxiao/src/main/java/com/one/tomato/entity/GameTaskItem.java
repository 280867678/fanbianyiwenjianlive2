package com.one.tomato.entity;

import java.util.ArrayList;

public class GameTaskItem {
    public ArrayList<Task> list;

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
