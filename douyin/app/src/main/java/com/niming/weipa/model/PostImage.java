package com.niming.weipa.model;

import java.io.Serializable;

/* loaded from: classes2.dex */
public class PostImage implements Serializable {
    private int index;
    private String localPath;
    private String url;

    public int getIndex() {
        return this.index;
    }

    public String getLocalPath() {
        return this.localPath;
    }

    public String getUrl() {
        return this.url;
    }

    public void setIndex(int i) {
        this.index = i;
    }

    public void setLocalPath(String str) {
        this.localPath = str;
    }

    public void setUrl(String str) {
        this.url = str;
    }
}
