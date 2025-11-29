package com.seven.movie.lvideo.mvp.model.entity;

import com.seven.movie.commonservice.cache.session.SessionManager;

/* loaded from: classes13.dex */
public class HotRankBean {
    private boolean createFlag;
    private int rank;
    private int total;
    private String upAvatar;
    private String upName;
    private int upUid;
    private Integer vipType;

    public Integer getVipType() {
        return this.vipType;
    }

    public void setVipType(Integer num) {
        this.vipType = num;
    }

    public int getUserType() {
        return SessionManager.getDefault().getVipType(this.vipType);
    }

    public boolean isCreateFlag() {
        return this.createFlag;
    }

    public void setCreateFlag(boolean z) {
        this.createFlag = z;
    }

    public int getRank() {
        return this.rank;
    }

    public void setRank(int i) {
        this.rank = i;
    }

    public int getTotal() {
        return this.total;
    }

    public void setTotal(int i) {
        this.total = i;
    }

    public String getUpAvatar() {
        return this.upAvatar;
    }

    public void setUpAvatar(String str) {
        this.upAvatar = str;
    }

    public String getUpName() {
        return this.upName;
    }

    public void setUpName(String str) {
        this.upName = str;
    }

    public int getUpUid() {
        return this.upUid;
    }

    public void setUpUid(int i) {
        this.upUid = i;
    }
}
