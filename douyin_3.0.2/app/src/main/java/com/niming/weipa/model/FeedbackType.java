package com.niming.weipa.model;

import java.io.Serializable;

/* loaded from: classes2.dex */
public class FeedbackType implements Serializable {
    private String key;
    private boolean select;
    private String value;

    public String getKey() {
        return this.key;
    }

    public void setKey(String str) {
        this.key = str;
    }

    public String getValue() {
        return this.value;
    }

    public void setValue(String str) {
        this.value = str;
    }

    public boolean isSelect() {
        return this.select;
    }

    public void setSelect(boolean z) {
        this.select = z;
    }

    public boolean equals(Object obj) {
        if (obj instanceof FeedbackType) {
            return this.key.equals(((FeedbackType) obj).key);
        }
        return super.equals(obj);
    }
}
