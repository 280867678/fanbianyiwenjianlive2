package com.seven.movie.commonres.entity;

/* loaded from: classes10.dex */
public class PersonBean {
    public static final int STATUS_CODE = 3;
    public static final int STATUS_COLLECT = 0;
    public static final int STATUS_DRIVER = 4;
    public static final int STATUS_FEEDBACK = 6;
    public static final int STATUS_LIVE = 5;
    public static final int STATUS_ORDER = 2;
    public static final int STATUS_RECHARGE = 1;
    private String bottomText;
    private String name;
    private int resId;
    private boolean showRed;
    private int type;
    private boolean showItem = true;
    private boolean showBottonLine = false;

    public boolean isShowBottonLine() {
        return this.showBottonLine;
    }

    public void setShowBottonLine(boolean z) {
        this.showBottonLine = z;
    }

    public boolean isShowItem() {
        return this.showItem;
    }

    public void setShowItem(boolean z) {
        this.showItem = z;
    }

    public int getType() {
        return this.type;
    }

    public void setType(int i) {
        this.type = i;
    }

    public int getResId() {
        return this.resId;
    }

    public void setResId(int i) {
        this.resId = i;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }

    public boolean isShowRed() {
        return this.showRed;
    }

    public void setShowRed(boolean z) {
        this.showRed = z;
    }

    public String getBottomText() {
        return this.bottomText;
    }

    public void setBottomText(String str) {
        this.bottomText = str;
    }
}
