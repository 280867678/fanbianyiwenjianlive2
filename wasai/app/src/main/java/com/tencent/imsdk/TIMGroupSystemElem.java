package com.tencent.imsdk;

/* loaded from: classes.dex */
public class TIMGroupSystemElem extends TIMElem {
    private byte[] authKey;
    private long msgKey;
    private TIMGroupMemberInfo opGroupMemberInfo;
    private TIMUserProfile opUserInfo;
    private long subtype;
    private String groupId = "";
    private String opUser = "";
    private String opReason = "";
    private byte[] userData = null;
    private String platform = "";

    public TIMGroupSystemElem() {
        this.type = TIMElemType.GroupSystem;
    }

    public String getPlatform() {
        return this.platform;
    }

    void setPlatform(String str) {
        this.platform = str;
    }

    public TIMGroupSystemElemType getSubtype() {
        TIMGroupSystemElemType[] values;
        for (TIMGroupSystemElemType tIMGroupSystemElemType : TIMGroupSystemElemType.values()) {
            if (this.subtype == tIMGroupSystemElemType.getValue()) {
                return tIMGroupSystemElemType;
            }
        }
        return TIMGroupSystemElemType.INVALID;
    }

    public String getGroupId() {
        return this.groupId;
    }

    public String getOpUser() {
        return this.opUser;
    }

    public String getOpReason() {
        return this.opReason;
    }

    public byte[] getUserData() {
        return this.userData;
    }

    public TIMUserProfile getOpUserInfo() {
        return this.opUserInfo;
    }

    public TIMGroupMemberInfo getOpGroupMemberInfo() {
        return this.opGroupMemberInfo;
    }
}
