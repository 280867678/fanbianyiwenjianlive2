package com.one.cucumber.entity;

/* loaded from: classes4.dex */
public class VipLevelMissionBean {
    private int isFinished;
    private String questIcon;
    private int questId;
    private int questIntegral;
    private String questName;
    private int questType;

    public int getQuestId() {
        return this.questId;
    }

    public void setQuestId(int i) {
        this.questId = i;
    }

    public String getQuestName() {
        return this.questName;
    }

    public void setQuestName(String str) {
        this.questName = str;
    }

    public String getQuestIcon() {
        return this.questIcon;
    }

    public void setQuestIcon(String str) {
        this.questIcon = str;
    }

    public int getQuestType() {
        return this.questType;
    }

    public void setQuestType(int i) {
        this.questType = i;
    }

    public int getQuestIntegral() {
        return this.questIntegral;
    }

    public void setQuestIntegral(int i) {
        this.questIntegral = i;
    }

    public int getIsFinished() {
        return this.isFinished;
    }

    public void setIsFinished(int i) {
        this.isFinished = i;
    }
}
