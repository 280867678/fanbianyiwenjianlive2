package com.one.cucumber.entity;

import android.support.annotation.Keep;
import java.util.ArrayList;

@Keep
/* loaded from: classes4.dex */
public class CreativeCenterRankBean {
    public static final int TYPE_FANS_RANK = 1;
    public static final int TYPE_INCOME_RANK = 0;
    public static final int TYPE_LIKE_RANK = 3;
    public static final int TYPE_UPLOAD_RANK = 2;
    private ArrayList<CreativeCenterRankItemBean> list;
    private int type;

    public CreativeCenterRankBean(int i, ArrayList<CreativeCenterRankItemBean> arrayList) {
        this.type = i;
        this.list = arrayList;
    }

    public int getType() {
        return this.type;
    }

    public ArrayList<CreativeCenterRankItemBean> getList() {
        return this.list;
    }
}
