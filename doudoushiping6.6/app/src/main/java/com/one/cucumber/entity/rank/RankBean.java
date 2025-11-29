package com.one.cucumber.entity.rank;

import com.one.cucumber.entity.Type;

/* loaded from: classes4.dex */
public class RankBean extends Type {
    private String[] title;

    public RankBean(String[] strArr) {
        this.title = strArr;
        setType(1);
    }

    public String[] getTitle() {
        return this.title;
    }

    public void setTitle(String[] strArr) {
        this.title = strArr;
    }
}
