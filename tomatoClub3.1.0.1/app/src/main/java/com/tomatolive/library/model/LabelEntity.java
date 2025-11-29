package com.tomatolive.library.model;

import java.io.Serializable;

/* loaded from: classes2.dex */
public class LabelEntity implements Serializable {
    public String id;
    public boolean isSelected = false;
    public String keyword;
    public String name;

    public LabelEntity() {
    }

    public LabelEntity(String str) {
        this.name = str;
    }
}
