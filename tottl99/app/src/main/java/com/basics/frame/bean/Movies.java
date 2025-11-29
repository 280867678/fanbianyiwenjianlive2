package com.basics.frame.bean;

import android.text.TextUtils;
import java.io.Serializable;

/* loaded from: classes.dex */
public class Movies implements Serializable {
    private String allow_download;
    private int comment_num;
    private String cover;
    private String cover_vertical;
    private String duration;
    private String gif;

    /* renamed from: id */
    private String f13555id;
    private int is_buy;
    private int is_cache;
    private int is_folder;
    private boolean is_gif;
    private int is_like;
    private String percent;
    private String price;
    private float score;
    private String title;
    private int type;
    private int up_num;
    private String url;

    public String getAllow_download() {
        return this.allow_download;
    }

    public int getComment_num() {
        return this.comment_num;
    }

    public String getCover() {
        return this.cover;
    }

    public String getCover_vertical() {
        return this.cover_vertical;
    }

    public String getDuration() {
        return this.duration;
    }

    public String getGif() {
        return this.gif;
    }

    public String getId() {
        return TextUtils.isEmpty(this.f13555id) ? "" : this.f13555id;
    }

    public int getIs_buy() {
        return this.is_buy;
    }

    public int getIs_cache() {
        return this.is_cache;
    }

    public int getIs_folder() {
        return this.is_folder;
    }

    public int getIs_like() {
        return this.is_like;
    }

    public String getPercent() {
        return this.percent;
    }

    public String getPrice() {
        return this.price;
    }

    public float getScore() {
        return this.score;
    }

    public String getTitle() {
        return this.title;
    }

    public int getType() {
        return this.type;
    }

    public int getUp_num() {
        return this.up_num;
    }

    public String getUrl() {
        return this.url;
    }

    public boolean isIs_gif() {
        return this.is_gif;
    }

    public void setAllow_download(String str) {
        this.allow_download = str;
    }

    public void setComment_num(int i) {
        this.comment_num = i;
    }

    public void setCover(String str) {
        this.cover = str;
    }

    public void setCover_vertical(String str) {
        this.cover_vertical = str;
    }

    public void setDuration(String str) {
        this.duration = str;
    }

    public void setGif(String str) {
        this.gif = str;
    }

    public void setId(String str) {
        this.f13555id = str;
    }

    public void setIs_buy(int i) {
        this.is_buy = i;
    }

    public void setIs_cache(int i) {
        this.is_cache = i;
    }

    public void setIs_folder(int i) {
        this.is_folder = i;
    }

    public void setIs_gif(boolean z) {
        this.is_gif = z;
    }

    public void setIs_like(int i) {
        this.is_like = i;
    }

    public void setPercent(String str) {
        this.percent = str;
    }

    public void setPrice(String str) {
        this.price = str;
    }

    public void setScore(float f) {
        this.score = f;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setType(int i) {
        this.type = i;
    }

    public void setUp_num(int i) {
        this.up_num = i;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public String toString() {
        return "Movies{id='" + this.f13555id + "', score=" + this.score + ", title='" + this.title + "', cover='" + this.cover + "'}";
    }
}
