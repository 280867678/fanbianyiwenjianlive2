package com.one.cucumber.entity;

import java.util.List;

/* loaded from: classes3.dex */
public class SignListBean {
    private boolean hasSign;
    private int signDays = -1;
    private List<TaskListBean> taskList;

    public int getSignDays() {
        return this.signDays;
    }

    public void setSignDays(int i) {
        this.signDays = i;
    }

    public boolean isHasSign() {
        return this.hasSign;
    }

    public void setHasSign(boolean z) {
        this.hasSign = z;
    }

    public List<TaskListBean> getTaskList() {
        return this.taskList;
    }

    public void setTaskList(List<TaskListBean> list) {
        this.taskList = list;
    }

    /* loaded from: classes4.dex */
    public static class TaskListBean {

        /* renamed from: id */
        private int f29552id;
        private String rewardNum;
        private String taskName;
        private String thumbnail;

        public int getId() {
            return this.f29552id;
        }

        public void setId(int i) {
            this.f29552id = i;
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

        public String toString() {
            return "TaskListBean{id=" + this.f29552id + ", rewardNum='" + this.rewardNum + "', taskName='" + this.taskName + "', thumbnail='" + this.thumbnail + "'}";
        }
    }

    public String toString() {
        return "SignListBean{signDays=" + this.signDays + ", hasSign=" + this.hasSign + ", taskList=" + this.taskList + '}';
    }
}
