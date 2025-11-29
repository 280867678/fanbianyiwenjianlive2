package co.tinode.tinodesdk.model;

import java.io.Serializable;

/* loaded from: classes2.dex */
public class GroupBean implements Serializable {
    int applyCount;
    int beMember;

    /* renamed from: id */
    long f3964id;
    String index;
    String logo;
    int membership;
    String name;
    long owner;
    String topic;

    public long getId() {
        return this.f3964id;
    }

    public void setId(long j) {
        this.f3964id = j;
    }

    public String getLogo() {
        return this.logo;
    }

    public void setLogo(String str) {
        this.logo = str;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }

    public String getTopic() {
        return this.topic;
    }

    public void setTopic(String str) {
        this.topic = str;
    }

    public long getOwner() {
        return this.owner;
    }

    public void setOwner(long j) {
        this.owner = j;
    }

    public int getMembership() {
        return this.membership;
    }

    public void setMembership(int i) {
        this.membership = i;
    }

    public int getBeMember() {
        return this.beMember;
    }

    public void setBeMember(int i) {
        this.beMember = i;
    }

    public int getApplyCount() {
        return this.applyCount;
    }

    public void setApplyCount(int i) {
        this.applyCount = i;
    }

    public String getIndex() {
        return this.index;
    }

    public void setIndex(String str) {
        this.index = str;
    }
}
