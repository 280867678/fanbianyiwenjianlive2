package com.one.cucumber.entity;

import java.io.Serializable;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class GridViewBean implements Serializable {
    private int columnWidth;
    private int height;
    private int icon;
    private boolean isChannel;
    private int itemClass;
    private ArrayList<GridItem> items;
    private String littleImage;
    private int mNumColumns;
    private int marginsBottom;
    private int marginsLeft;
    private int marginsRight;
    private int marginsTop;
    private int maxItem;
    private int moreType;
    private int navId;
    private String navName;
    private boolean needBar;
    private int server;
    private boolean showMore;
    private String title;
    private int type;
    private int width;

    public boolean isChannel() {
        return this.isChannel;
    }

    public void setChannel(boolean z) {
        this.isChannel = z;
    }

    public int getItemClass() {
        return this.itemClass;
    }

    public void setItemClass(int i) {
        this.itemClass = i;
    }

    public int getNavId() {
        return this.navId;
    }

    public void setNavId(int i) {
        this.navId = i;
    }

    public String getNavName() {
        return this.navName;
    }

    public void setNavName(String str) {
        this.navName = str;
    }

    public boolean isShowMore() {
        return this.showMore;
    }

    public void setShowMore(boolean z) {
        this.showMore = z;
    }

    public int getIcon() {
        return this.icon;
    }

    public void setIcon(int i) {
        this.icon = i;
    }

    public String getLittleImage() {
        return this.littleImage;
    }

    public void setLittleImage(String str) {
        this.littleImage = str;
    }

    public int getType() {
        return this.type;
    }

    public void setType(int i) {
        this.type = i;
    }

    public GridViewBean(int i, int i2, int i3, boolean z, int i4, String str, int i5, int i6, int i7, ArrayList<GridItem> arrayList, int i8) {
        this.moreType = 0;
        this.showMore = true;
        this.type = 1;
        this.marginsTop = 0;
        this.marginsBottom = 0;
        this.marginsLeft = 0;
        this.marginsRight = 0;
        this.mNumColumns = i;
        this.maxItem = i2;
        this.server = i3;
        this.needBar = z;
        this.itemClass = i4;
        this.moreType = i8;
        this.title = str;
        this.width = i5;
        this.height = i6;
        this.columnWidth = i7;
        this.items = arrayList;
    }

    public int getMoreType() {
        return this.moreType;
    }

    public void setMoreType(int i) {
        this.moreType = i;
    }

    public GridViewBean(int i, int i2, int i3, boolean z, int i4, String str, int i5, int i6, int i7, ArrayList<GridItem> arrayList) {
        this.moreType = 0;
        this.showMore = true;
        this.type = 1;
        this.marginsTop = 0;
        this.marginsBottom = 0;
        this.marginsLeft = 0;
        this.marginsRight = 0;
        this.mNumColumns = i;
        this.maxItem = i2;
        this.server = i3;
        this.needBar = z;
        this.itemClass = i4;
        this.title = str;
        this.width = i5;
        this.height = i6;
        this.columnWidth = i7;
        this.items = arrayList;
    }

    public int getWidth() {
        return this.width;
    }

    public void setWidth(int i) {
        this.width = i;
    }

    public int getHeight() {
        return this.height;
    }

    public void setHeight(int i) {
        this.height = i;
    }

    public int getColumnWidth() {
        return this.columnWidth;
    }

    public void setColumnWidth(int i) {
        this.columnWidth = i;
    }

    public int getMarginsTop() {
        return this.marginsTop;
    }

    public void setMarginsTop(int i) {
        this.marginsTop = i;
    }

    public int getMarginsBottom() {
        return this.marginsBottom;
    }

    public void setMarginsBottom(int i) {
        this.marginsBottom = i;
    }

    public int getMarginsLeft() {
        return this.marginsLeft;
    }

    public void setMarginsLeft(int i) {
        this.marginsLeft = i;
    }

    public int getMarginsRight() {
        return this.marginsRight;
    }

    public void setMarginsRight(int i) {
        this.marginsRight = i;
    }

    public int getMaxItem() {
        return this.maxItem;
    }

    public void setMaxItem(int i) {
        this.maxItem = i;
    }

    public int getServer() {
        return this.server;
    }

    public void setServer(int i) {
        this.server = i;
    }

    public boolean isNeedBar() {
        return this.needBar;
    }

    public void setNeedBar(boolean z) {
        this.needBar = z;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public ArrayList<GridItem> getItems() {
        return this.items;
    }

    public void setItems(ArrayList<GridItem> arrayList) {
        this.items = arrayList;
    }

    public int getmNumColumns() {
        return this.mNumColumns;
    }

    public void setmNumColumns(int i) {
        this.mNumColumns = i;
    }
}
