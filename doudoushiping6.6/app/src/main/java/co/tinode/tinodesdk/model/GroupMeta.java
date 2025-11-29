package co.tinode.tinodesdk.model;

import java.io.Serializable;
import java.util.List;

/* loaded from: classes2.dex */
public class GroupMeta implements Serializable {
    GroupBean group;
    List<GroupMenberBean> groupMenbers;

    public GroupBean getGroup() {
        return this.group;
    }

    public void setGroup(GroupBean groupBean) {
        this.group = groupBean;
    }

    public List<GroupMenberBean> getGroupMenbers() {
        return this.groupMenbers;
    }

    public void setGroupMenbers(List<GroupMenberBean> list) {
        this.groupMenbers = list;
    }
}
