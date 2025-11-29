package com.tencent.qcloud.tim.uikit.component.face;

import android.graphics.Bitmap;
import com.tencent.qcloud.tim.uikit.utils.ScreenUtil;
import java.io.Serializable;

/* loaded from: classes.dex */
public class Emoji implements Serializable {
    private static final int deaultSize = ScreenUtil.getPxByDp(32.0f);
    private String desc;
    private String filter;
    private int height;
    private Bitmap icon;
    private int width;

    public Emoji() {
        int i = deaultSize;
        this.width = i;
        this.height = i;
    }

    public String getDesc() {
        return this.desc;
    }

    public void setDesc(String str) {
        this.desc = str;
    }

    public String getFilter() {
        return this.filter;
    }

    public void setFilter(String str) {
        this.filter = str;
    }

    public Bitmap getIcon() {
        return this.icon;
    }

    public void setIcon(Bitmap bitmap) {
        this.icon = bitmap;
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
}
