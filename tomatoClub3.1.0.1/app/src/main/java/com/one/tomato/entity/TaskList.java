package com.one.tomato.entity;

import java.util.List;

/* loaded from: classes.dex */
public class TaskList {
    private boolean flag;
    private List<TaskBean> list;
    private List<TaskBean> spreadTaskList;

    /* loaded from: classes.dex */
    public static class TaskBean {
        private String appId;
        private String content;
        private String createTime;
        private String createTimeStr;
        private Object endTime;
        private int id;
        private String ip;
        private int memberId;
        private int redirectPageId;
        private String redirectPageParamValue;
        private int rewardExperience;
        private int rewardFreeViewVideo;
        private int rewardMoney;
        private int schedule;
        private String startTime;
        private int status;
        private int target;
        private int taskConfigId;
        private int taskId;
        private int taskSequence;
        private int taskType;
        private String title;

        public String getAppId() {
            return this.appId;
        }

        public String getContent() {
            return this.content;
        }

        public String getCreateTime() {
            return this.createTime;
        }

        public String getCreateTimeStr() {
            return this.createTimeStr;
        }

        public Object getEndTime() {
            return this.endTime;
        }

        public int getId() {
            return this.id;
        }

        public String getIp() {
            return this.ip;
        }

        public int getMemberId() {
            return this.memberId;
        }

        public int getRedirectPageId() {
            return this.redirectPageId;
        }

        public String getRedirectPageParamValue() {
            return this.redirectPageParamValue;
        }

        public int getRewardExperience() {
            return this.rewardExperience;
        }

        public int getRewardFreeViewVideo() {
            return this.rewardFreeViewVideo;
        }

        public int getRewardMoney() {
            return this.rewardMoney;
        }

        public int getSchedule() {
            return this.schedule;
        }

        public String getStartTime() {
            return this.startTime;
        }

        public int getStatus() {
            return this.status;
        }

        public int getTarget() {
            return this.target;
        }

        public int getTaskConfigId() {
            return this.taskConfigId;
        }

        public int getTaskId() {
            return this.taskId;
        }

        public int getTaskSequence() {
            return this.taskSequence;
        }

        public int getTaskType() {
            return this.taskType;
        }

        public String getTitle() {
            return this.title;
        }

        public void setAppId(String str) {
            this.appId = str;
        }

        public void setContent(String str) {
            this.content = str;
        }

        public void setCreateTime(String str) {
            this.createTime = str;
        }

        public void setCreateTimeStr(String str) {
            this.createTimeStr = str;
        }

        public void setEndTime(Object obj) {
            this.endTime = obj;
        }

        public void setId(int i) {
            this.id = i;
        }

        public void setIp(String str) {
            this.ip = str;
        }

        public void setMemberId(int i) {
            this.memberId = i;
        }

        public void setRedirectPageId(int i) {
            this.redirectPageId = i;
        }

        public void setRedirectPageParamValue(String str) {
            this.redirectPageParamValue = str;
        }

        public void setRewardExperience(int i) {
            this.rewardExperience = i;
        }

        public void setRewardFreeViewVideo(int i) {
            this.rewardFreeViewVideo = i;
        }

        public void setRewardMoney(int i) {
            this.rewardMoney = i;
        }

        public void setSchedule(int i) {
            this.schedule = i;
        }

        public void setStartTime(String str) {
            this.startTime = str;
        }

        public void setStatus(int i) {
            this.status = i;
        }

        public void setTarget(int i) {
            this.target = i;
        }

        public void setTaskConfigId(int i) {
            this.taskConfigId = i;
        }

        public void setTaskId(int i) {
            this.taskId = i;
        }

        public void setTaskSequence(int i) {
            this.taskSequence = i;
        }

        public void setTaskType(int i) {
            this.taskType = i;
        }

        public void setTitle(String str) {
            this.title = str;
        }
    }

    public List<TaskBean> getList() {
        return this.list;
    }

    public List<TaskBean> getSpreadTaskList() {
        return this.spreadTaskList;
    }

    public boolean isFlag() {
        return this.flag;
    }

    public void setFlag(boolean z) {
        this.flag = z;
    }

    public void setList(List<TaskBean> list) {
        this.list = list;
    }

    public void setSpreadTaskList(List<TaskBean> list) {
        this.spreadTaskList = list;
    }
}
