package com.niming.weipa.model;

import java.io.Serializable;

/* loaded from: classes2.dex */
public class FeedbackType implements Serializable {
    private String key;
    private boolean select;
    private String value;

    public boolean equals(Object obj) {
        if (obj instanceof FeedbackType) {
            return this.key.equals(((FeedbackType) obj).key);
        }
        return super.equals(obj);
    }

    public String getKey() {
        return this.key;
    }

    public String getValue() {
        return this.value;
    }

    public boolean isSelect() {
        return this.select;
    }

    public void setKey(String str) {
        this.key = str;
    }

    public void setSelect(boolean z) {
        this.select = z;
    }

    public void setValue(String str) {
        this.value = str;
    }
}
