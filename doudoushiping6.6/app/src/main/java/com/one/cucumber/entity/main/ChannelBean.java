package com.one.cucumber.entity.main;

import java.io.Serializable;

/* loaded from: classes4.dex */
public class ChannelBean implements Serializable {
    private boolean add;
    private int channelType;
    private int gameIsHot;

    /* renamed from: id */
    private int f29573id;
    private int isHot;
    private String name;
    private int parentModule;
    private int showType;

    public int getGameIsHot() {
        return this.gameIsHot;
    }

    public void setGameIsHot(int i) {
        this.gameIsHot = i;
    }

    public int isHot() {
        return this.isHot;
    }

    public void setHot(int i) {
        this.isHot = i;
    }

    public int getId() {
        return this.f29573id;
    }

    public void setId(int i) {
        this.f29573id = i;
    }

    public int getChannelType() {
        return this.channelType;
    }

    public void setChannelType(int i) {
        this.channelType = i;
    }

    public int getShowType() {
        return this.showType;
    }

    public void setShowType(int i) {
        this.showType = i;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }

    public boolean isAdd() {
        return this.add;
    }

    public void setAdd(boolean z) {
        this.add = z;
    }

    public int getParentModule() {
        return this.parentModule;
    }

    public void setParentModule(int i) {
        this.parentModule = i;
    }

    public boolean equals(Object obj) {
        ChannelBean channelBean = (ChannelBean) obj;
        return this.f29573id == channelBean.f29573id && this.channelType == channelBean.channelType && this.parentModule == channelBean.getParentModule();
    }
}
