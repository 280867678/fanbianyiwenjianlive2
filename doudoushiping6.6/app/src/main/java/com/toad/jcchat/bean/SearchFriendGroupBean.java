package com.toad.jcchat.bean;

import co.tinode.tinodesdk.model.GroupBean;
import co.tinode.tinodesdk.model.JCCoreUserData;
import java.io.Serializable;

/* loaded from: classes5.dex */
public class SearchFriendGroupBean implements Serializable {
    JCCoreUserData appUser;
    GroupBean group;

    public JCCoreUserData getAppUser() {
        return this.appUser;
    }

    public GroupBean getGroup() {
        return this.group;
    }

    public void setAppUser(JCCoreUserData jCCoreUserData) {
        this.appUser = jCCoreUserData;
    }

    public void setGroup(GroupBean groupBean) {
        this.group = groupBean;
    }
}
