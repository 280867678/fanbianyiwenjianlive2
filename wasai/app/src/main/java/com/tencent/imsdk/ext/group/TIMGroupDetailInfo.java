package com.tencent.imsdk.ext.group;

import com.tencent.imsdk.TIMGroupAddOpt;
import com.tencent.imsdk.TIMMessage;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class TIMGroupDetailInfo {
    private static final String tag = "TIMGroupDetailInfo";
    private TIMGroupAddOpt addOption;
    private long createTime;
    private int intAddOption;
    private long lastInfoTime;
    private long lastMsgTime;
    private long maxMemberNum;
    private long memberNum;
    private long onlineMemberNum;
    private String groupId = "";
    private String groupName = "";
    private String groupOwner = "";
    private String groupNotice = "";
    private String groupIntroduction = "";
    private String groupFaceUrl = "";
    private String groupType = "";
    private boolean isSilenceAll = false;
    private TIMMessage lastMsg = null;
    private Map<String, byte[]> custom = new HashMap();

    public String getGroupId() {
        return this.groupId;
    }

    void setGroupId(String str) {
        this.groupId = str;
    }

    public String getGroupName() {
        return this.groupName;
    }

    void setGroupName(String str) {
        this.groupName = str;
    }

    public String getGroupOwner() {
        return this.groupOwner;
    }

    void setGroupOwner(String str) {
        this.groupOwner = str;
    }

    public long getCreateTime() {
        return this.createTime;
    }

    void setCreateTime(long j) {
        this.createTime = j;
    }

    public long getLastInfoTime() {
        return this.lastInfoTime;
    }

    void setLastInfoTime(long j) {
        this.lastInfoTime = j;
    }

    public long getLastMsgTime() {
        return this.lastMsgTime;
    }

    void setLastMsgTime(long j) {
        this.lastMsgTime = j;
    }

    public long getMemberNum() {
        return this.memberNum;
    }

    void setMemberNum(long j) {
        this.memberNum = j;
    }

    public long getMaxMemberNum() {
        return this.maxMemberNum;
    }

    void setMaxMemberNum(long j) {
        this.maxMemberNum = j;
    }

    public String getGroupIntroduction() {
        return this.groupIntroduction;
    }

    void setIntroduction(String str) {
        this.groupIntroduction = str;
    }

    public String getGroupNotification() {
        return this.groupNotice;
    }

    void setNotice(String str) {
        this.groupNotice = str;
    }

    public String getFaceUrl() {
        return this.groupFaceUrl;
    }

    void setFaceUrl(String str) {
        this.groupFaceUrl = str;
    }

    public String getGroupType() {
        return this.groupType;
    }

    void setGroupType(String str) {
        this.groupType = str;
    }

    public TIMMessage getLastMsg() {
        return this.lastMsg;
    }

    void setLastMsg(TIMMessage tIMMessage) {
        this.lastMsg = tIMMessage;
    }

    public Map<String, byte[]> getCustom() {
        return this.custom;
    }

    public long getOnlineMemberNum() {
        return this.onlineMemberNum;
    }

    void setOnlineMemberNum(long j) {
        this.onlineMemberNum = j;
    }

    public boolean isSilenceAll() {
        return this.isSilenceAll;
    }

    void setSilenceAll(boolean z) {
        this.isSilenceAll = z;
    }

    public TIMGroupAddOpt getAddOption() {
        this.addOption = TIMGroupAddOpt.values()[this.intAddOption];
        return this.addOption;
    }

    public void setAddOption(TIMGroupAddOpt tIMGroupAddOpt) {
        this.intAddOption = (int) tIMGroupAddOpt.getValue();
        this.addOption = tIMGroupAddOpt;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("TIMGroupDetailInfo::::::::groupType=");
        stringBuffer.append(this.groupType);
        stringBuffer.append(";groupId=");
        stringBuffer.append(this.groupId);
        stringBuffer.append(";groupName=");
        stringBuffer.append(this.groupName);
        stringBuffer.append(";groupNotice=");
        stringBuffer.append(this.groupNotice);
        stringBuffer.append(";groupOwner=");
        stringBuffer.append(this.groupOwner);
        stringBuffer.append(";groupFaceUrl=");
        stringBuffer.append(this.groupFaceUrl);
        stringBuffer.append(";createTime=");
        stringBuffer.append(this.createTime);
        stringBuffer.append(";lastInfoTime=");
        stringBuffer.append(this.lastInfoTime);
        stringBuffer.append(";lastMsgTime=");
        stringBuffer.append(this.lastMsgTime);
        stringBuffer.append(";memberNum=");
        stringBuffer.append(this.memberNum);
        stringBuffer.append(";maxMemberNum=");
        stringBuffer.append(this.maxMemberNum);
        stringBuffer.append(";onlineMemberNum=");
        stringBuffer.append(this.onlineMemberNum);
        stringBuffer.append(";groupIntroduction=");
        stringBuffer.append(this.groupIntroduction);
        return stringBuffer.toString();
    }
}
