package com.tencent.qcloud.tim.uikit.component.face;

import java.util.ArrayList;

/* loaded from: classes.dex */
public class CustomFaceGroup {
    private ArrayList<CustomFace> array = new ArrayList<>();
    private int faceGroupId;
    private String faceIconName;
    private String faceIconPath;
    private int pageColumnCount;
    private int pageRowCount;

    public void addCustomFace(CustomFace customFace) {
        this.array.add(customFace);
    }

    public ArrayList<CustomFace> getCustomFaceList() {
        return this.array;
    }

    public int getFaceGroupId() {
        return this.faceGroupId;
    }

    public void setFaceGroupId(int i) {
        this.faceGroupId = i;
    }

    public String getFaceIconPath() {
        return this.faceIconPath;
    }

    public void setFaceIconPath(String str) {
        this.faceIconPath = str;
    }

    public int getPageRowCount() {
        return this.pageRowCount;
    }

    public void setPageRowCount(int i) {
        this.pageRowCount = i;
    }

    public int getPageColumnCount() {
        return this.pageColumnCount;
    }

    public void setPageColumnCount(int i) {
        this.pageColumnCount = i;
    }

    public String getFaceIconName() {
        return this.faceIconName;
    }

    public void setFaceIconName(String str) {
        this.faceIconName = str;
    }
}
