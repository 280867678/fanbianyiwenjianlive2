package com.tencent.qcloud.tim.uikit.component.face;

import android.graphics.Bitmap;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class FaceGroup {
    private String desc;
    private ArrayList<Emoji> faces;
    private Bitmap groupIcon;
    private int groupId;
    private int pageColumnCount;
    private int pageRowCount;

    public int getGroupId() {
        return this.groupId;
    }

    public void setGroupId(int i) {
        this.groupId = i;
    }

    public String getDesc() {
        return this.desc;
    }

    public void setDesc(String str) {
        this.desc = str;
    }

    public Bitmap getGroupIcon() {
        return this.groupIcon;
    }

    public void setGroupIcon(Bitmap bitmap) {
        this.groupIcon = bitmap;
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

    public ArrayList<Emoji> getFaces() {
        return this.faces;
    }

    public void setFaces(ArrayList<Emoji> arrayList) {
        this.faces = arrayList;
    }
}
