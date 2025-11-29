package com.seven.movie.commonservice.user.bean;

/* loaded from: classes10.dex */
public class Avatarp {
    private long avatarId;
    private String avatarPath;
    private boolean isFirstIcon;
    private boolean isSelect;
    private boolean isUsing;

    public boolean isFirstIcon() {
        return this.isFirstIcon;
    }

    public void setFirstIcon(boolean z) {
        this.isFirstIcon = z;
    }

    public String getAvatarPath() {
        return this.avatarPath;
    }

    public void setAvatarPath(String str) {
        this.avatarPath = str;
    }

    public long getAvatarId() {
        return this.avatarId;
    }

    public void setAvatarId(long j) {
        this.avatarId = j;
    }

    public boolean isSelect() {
        return this.isSelect;
    }

    public void setSelect(boolean z) {
        this.isSelect = z;
    }

    public boolean isUsing() {
        return this.isUsing;
    }

    public void setUsing(boolean z) {
        this.isUsing = z;
    }
}
