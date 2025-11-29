package com.one.cucumber.entity.main;

import java.util.List;

/* loaded from: classes4.dex */
public class AllChannelBean {
    private boolean add;
    private List<ChannelBean> clsList;
    private int moduleId;
    private String moduleName;

    public List<ChannelBean> getClsList() {
        return this.clsList;
    }

    public void setClsList(List<ChannelBean> list) {
        this.clsList = list;
    }

    public int getModuleId() {
        return this.moduleId;
    }

    public void setModuleId(int i) {
        this.moduleId = i;
    }

    public String getModuleName() {
        return this.moduleName;
    }

    public void setModuleName(String str) {
        this.moduleName = str;
    }

    public boolean isAdd() {
        return this.add;
    }

    public void setAdd(boolean z) {
        this.add = z;
    }
}
