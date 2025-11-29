package com.seven.movie.player.mvp.model;

/* loaded from: classes2.dex */
public class FeedBackModel {
    private String id;
    private String name;

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }

    public String getId() {
        return this.id;
    }

    public void setId(String str) {
        this.id = str;
    }

    public FeedBackModel(String str, String str2) {
        this.name = str;
        this.id = str2;
    }
}
