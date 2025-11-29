package com.tomatolive.library.model;

/* loaded from: classes2.dex */
public class ChatEntity {
    private String anchorId;
    private String carIcon;
    private String date;
    private String expGrade;
    private String giftDirPath;
    private String giftId;
    private String giftName;
    private int guardType;
    private boolean isSetManager = false;
    private boolean isSomeoneBanPost = false;
    private String msgSendName;
    private String msgText;
    private int msgType;
    private String propId;
    private String propName;
    private String propNum;
    private String role;
    private String sex;
    private String targetAvatar;
    private String targetId;
    private String targetName;
    private String uid;
    private String userAvatar;

    public String getAnchorId() {
        return this.anchorId;
    }

    public String getCarIcon() {
        return this.carIcon;
    }

    public String getDate() {
        String str = this.date;
        return str == null ? "" : str;
    }

    public String getExpGrade() {
        return this.expGrade;
    }

    public String getGiftDirPath() {
        return this.giftDirPath;
    }

    public String getGiftId() {
        return this.giftId;
    }

    public String getGiftName() {
        return this.giftName;
    }

    public int getGuardType() {
        return this.guardType;
    }

    public String getMsgSendName() {
        return this.msgSendName;
    }

    public String getMsgText() {
        return this.msgText;
    }

    public int getMsgType() {
        return this.msgType;
    }

    public String getPropId() {
        return this.propId;
    }

    public String getPropName() {
        return this.propName;
    }

    public String getPropNum() {
        return this.propNum;
    }

    public String getRole() {
        return this.role;
    }

    public String getSex() {
        return this.sex;
    }

    public String getTargetAvatar() {
        String str = this.targetAvatar;
        return str == null ? "" : str;
    }

    public String getTargetId() {
        String str = this.targetId;
        return str == null ? "" : str;
    }

    public String getTargetName() {
        String str = this.targetName;
        return str == null ? "" : str;
    }

    public String getUid() {
        String str = this.uid;
        return str == null ? "" : str;
    }

    public String getUserAvatar() {
        return this.userAvatar;
    }

    public boolean isSetManager() {
        return this.isSetManager;
    }

    public boolean isSomeoneBanPost() {
        return this.isSomeoneBanPost;
    }

    public void setAnchorId(String str) {
        this.anchorId = str;
    }

    public void setCarIcon(String str) {
        this.carIcon = str;
    }

    public void setDate(String str) {
        this.date = str;
    }

    public void setExpGrade(String str) {
        this.expGrade = str;
    }

    public void setGiftDirPath(String str) {
        this.giftDirPath = str;
    }

    public void setGiftId(String str) {
        this.giftId = str;
    }

    public void setGiftName(String str) {
        this.giftName = str;
    }

    public void setGuardType(int i) {
        this.guardType = i;
    }

    public void setMsgSendName(String str) {
        this.msgSendName = str;
    }

    public void setMsgText(String str) {
        this.msgText = str;
    }

    public void setMsgType(int i) {
        this.msgType = i;
    }

    public void setPropId(String str) {
        this.propId = str;
    }

    public void setPropName(String str) {
        this.propName = str;
    }

    public void setPropNum(String str) {
        this.propNum = str;
    }

    public void setRole(String str) {
        this.role = str;
    }

    public void setSetManager(boolean z) {
        this.isSetManager = z;
    }

    public void setSex(String str) {
        this.sex = str;
    }

    public void setSomeoneBanPost(boolean z) {
        this.isSomeoneBanPost = z;
    }

    public void setTargetAvatar(String str) {
        this.targetAvatar = str;
    }

    public void setTargetId(String str) {
        this.targetId = str;
    }

    public void setTargetName(String str) {
        this.targetName = str;
    }

    public void setUid(String str) {
        this.uid = str;
    }

    public void setUserAvatar(String str) {
        this.userAvatar = str;
    }
}
