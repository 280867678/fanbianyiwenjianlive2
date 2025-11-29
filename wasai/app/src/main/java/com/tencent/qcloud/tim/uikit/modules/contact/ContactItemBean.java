package com.tencent.qcloud.tim.uikit.modules.contact;

import android.text.TextUtils;
import com.tencent.imsdk.ext.group.TIMGroupBaseInfo;
import com.tencent.imsdk.friendship.TIMFriend;
import com.tencent.qcloud.tim.uikit.component.indexlib.IndexBar.bean.BaseIndexPinyinBean;

/* loaded from: classes.dex */
public class ContactItemBean extends BaseIndexPinyinBean {
    public static final String INDEX_STRING_TOP = "↑";
    private String avatarurl;

    /* renamed from: id */
    private String f19042id;
    private boolean isBlackList;
    private boolean isGroup;
    private boolean isSelected;
    private boolean isTop;
    private String nickname;
    private String remark;
    private boolean isFriend = true;
    private boolean isEnable = true;

    public ContactItemBean() {
    }

    public ContactItemBean(String str) {
        this.f19042id = str;
    }

    public String getId() {
        return this.f19042id;
    }

    public ContactItemBean setId(String str) {
        this.f19042id = str;
        return this;
    }

    public boolean isTop() {
        return this.isTop;
    }

    public ContactItemBean setTop(boolean z) {
        this.isTop = z;
        return this;
    }

    @Override // com.tencent.qcloud.tim.uikit.component.indexlib.IndexBar.bean.BaseIndexPinyinBean
    public String getTarget() {
        if (!TextUtils.isEmpty(this.remark)) {
            return this.remark;
        }
        if (!TextUtils.isEmpty(this.nickname)) {
            return this.nickname;
        }
        return this.f19042id;
    }

    @Override // com.tencent.qcloud.tim.uikit.component.indexlib.IndexBar.bean.BaseIndexPinyinBean
    public boolean isNeedToPinyin() {
        return !this.isTop;
    }

    @Override // com.tencent.qcloud.tim.uikit.component.indexlib.IndexBar.bean.BaseIndexBean, com.tencent.qcloud.tim.uikit.component.indexlib.suspension.ISuspensionInterface
    public boolean isShowSuspension() {
        return !this.isTop;
    }

    public boolean isSelected() {
        return this.isSelected;
    }

    public void setSelected(boolean z) {
        this.isSelected = z;
    }

    public boolean isEnable() {
        return this.isEnable;
    }

    public void setEnable(boolean z) {
        this.isEnable = z;
    }

    public boolean isBlackList() {
        return this.isBlackList;
    }

    public void setBlackList(boolean z) {
        this.isBlackList = z;
    }

    public String getNickname() {
        return this.nickname;
    }

    public void setNickname(String str) {
        this.nickname = str;
    }

    public ContactItemBean covertTIMFriend(TIMFriend tIMFriend) {
        if (tIMFriend == null) {
            return this;
        }
        setId(tIMFriend.getIdentifier());
        setRemark(tIMFriend.getRemark());
        setNickname(tIMFriend.getTimUserProfile().getNickName());
        setAvatarurl(tIMFriend.getTimUserProfile().getFaceUrl());
        return this;
    }

    public String getRemark() {
        return this.remark;
    }

    public void setRemark(String str) {
        this.remark = str;
    }

    public boolean isGroup() {
        return this.isGroup;
    }

    public void setGroup(boolean z) {
        this.isGroup = z;
    }

    public boolean isFriend() {
        return this.isFriend;
    }

    public void setFriend(boolean z) {
        this.isFriend = z;
    }

    public String getAvatarurl() {
        return this.avatarurl;
    }

    public void setAvatarurl(String str) {
        this.avatarurl = str;
    }

    public ContactItemBean covertTIMGroupBaseInfo(TIMGroupBaseInfo tIMGroupBaseInfo) {
        if (tIMGroupBaseInfo == null) {
            return this;
        }
        setId(tIMGroupBaseInfo.getGroupId());
        setRemark(tIMGroupBaseInfo.getGroupName());
        setAvatarurl(tIMGroupBaseInfo.getFaceUrl());
        setGroup(true);
        return this;
    }
}
