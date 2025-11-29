package com.seven.movie.commonres.entity;

import android.content.Intent;
import android.graphics.Bitmap;

/* loaded from: classes10.dex */
public class ShareItemBean {
    private String content;

    /* renamed from: id */
    private String f1886id;
    private Bitmap img;
    private Intent intent;
    private String name;

    public String getId() {
        return this.f1886id;
    }

    public void setId(String str) {
        this.f1886id = str;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }

    public Intent getIntent() {
        return this.intent;
    }

    public void setIntent(Intent intent) {
        this.intent = intent;
    }

    public Bitmap getImg() {
        return this.img;
    }

    public void setImg(Bitmap bitmap) {
        this.img = bitmap;
    }

    public String getContent() {
        return this.content;
    }

    public void setContent(String str) {
        this.content = str;
    }
}
