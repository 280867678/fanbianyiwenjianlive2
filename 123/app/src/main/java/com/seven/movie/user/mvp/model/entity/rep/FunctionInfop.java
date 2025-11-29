package com.seven.movie.user.mvp.model.entity.rep;

import java.util.List;

/* loaded from: classes5.dex */
public class FunctionInfop {
    private String desc;
    private List<FunctionListInfo> functionDTOList;
    private int inviteNumber;
    private int level;
    private int showTitle;
    private String showTitleName;

    public String getDesc() {
        return this.desc;
    }

    public void setDesc(String str) {
        this.desc = str;
    }

    public List<FunctionListInfo> getFunctionDTOList() {
        return this.functionDTOList;
    }

    public void setFunctionDTOList(List<FunctionListInfo> list) {
        this.functionDTOList = list;
    }

    public int getInviteNumber() {
        return this.inviteNumber;
    }

    public void setInviteNumber(int i) {
        this.inviteNumber = i;
    }

    public int getLevel() {
        return this.level;
    }

    public void setLevel(int i) {
        this.level = i;
    }

    public int getShowTitle() {
        return this.showTitle;
    }

    public void setShowTitle(int i) {
        this.showTitle = i;
    }

    public String getShowTitleName() {
        return this.showTitleName;
    }

    public void setShowTitleName(String str) {
        this.showTitleName = str;
    }
}
