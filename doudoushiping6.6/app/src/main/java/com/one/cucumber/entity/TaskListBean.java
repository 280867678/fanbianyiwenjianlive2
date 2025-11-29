package com.one.cucumber.entity;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes4.dex */
public class TaskListBean {
    private List<DayTaskBean> dayTask;
    private List<OnceTaskBean> onceTask;
    private int vcoinToday = 0;
    private int vcoinLeft = 0;

    public int getVcoinToday() {
        return this.vcoinToday;
    }

    public void setVcoinToday(int i) {
        this.vcoinToday = i;
    }

    public int getVcoinLeft() {
        return this.vcoinLeft;
    }

    public void setVcoinLeft(int i) {
        this.vcoinLeft = i;
    }

    public List<OnceTaskBean> getOnceTask() {
        List<OnceTaskBean> list = this.onceTask;
        return list == null ? new ArrayList() : list;
    }

    public void setOnceTask(List<OnceTaskBean> list) {
        this.onceTask = list;
    }

    public List<DayTaskBean> getDayTask() {
        List<DayTaskBean> list = this.dayTask;
        return list == null ? new ArrayList() : list;
    }

    public void setDayTask(List<DayTaskBean> list) {
        this.dayTask = list;
    }

    /* loaded from: classes4.dex */
    public static class OnceTaskBean {

        /* renamed from: id */
        private int f29559id;
        private String rewardNum;
        private String taskName;
        private int taskState;
        private int taskType;
        private String thumbnail;

        public int getTaskState() {
            return this.taskState;
        }

        public void setTaskState(int i) {
            this.taskState = i;
        }

        public int getTaskType() {
            return this.taskType;
        }

        public void setTaskType(int i) {
            this.taskType = i;
        }

        public int getId() {
            return this.f29559id;
        }

        public void setId(int i) {
            this.f29559id = i;
        }

        public String getRewardNum() {
            return this.rewardNum;
        }

        public void setRewardNum(String str) {
            this.rewardNum = str;
        }

        public String getTaskName() {
            return this.taskName;
        }

        public void setTaskName(String str) {
            this.taskName = str;
        }

        public String getThumbnail() {
            return this.thumbnail;
        }

        public void setThumbnail(String str) {
            this.thumbnail = str;
        }
    }

    /* loaded from: classes4.dex */
    public static class DayTaskBean {

        /* renamed from: id */
        private int f29558id;
        private String rewardNum;
        private String taskName;
        private int taskState;
        private int taskType;
        private String thumbnail;

        public int getTaskState() {
            return this.taskState;
        }

        public void setTaskState(int i) {
            this.taskState = i;
        }

        public int getTaskType() {
            return this.taskType;
        }

        public void setTaskType(int i) {
            this.taskType = i;
        }

        public int getId() {
            return this.f29558id;
        }

        public void setId(int i) {
            this.f29558id = i;
        }

        public String getRewardNum() {
            return this.rewardNum;
        }

        public void setRewardNum(String str) {
            this.rewardNum = str;
        }

        public String getTaskName() {
            return this.taskName;
        }

        public void setTaskName(String str) {
            this.taskName = str;
        }

        public String getThumbnail() {
            return this.thumbnail;
        }

        public void setThumbnail(String str) {
            this.thumbnail = str;
        }
    }
}
