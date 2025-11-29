package com.niming.weipa.model;

import java.util.List;

/* loaded from: classes2.dex */
public class LabelTagInfoModel {
    private List<String> cover;
    private String created_at;

    /* renamed from: id */
    private int f29307id;
    private String intro;
    private boolean isSelected = false;
    private int is_like;
    private int is_recommend;
    private int join;
    private int play;
    private int sort;
    private int status;
    private String title;
    private String updated_at;

    public boolean isSelected() {
        return this.isSelected;
    }

    public void setSelected(boolean z) {
        this.isSelected = z;
    }

    public int getId() {
        return this.f29307id;
    }

    public void setId(int i) {
        this.f29307id = i;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public String getIntro() {
        return this.intro;
    }

    public void setIntro(String str) {
        this.intro = str;
    }

    public List<String> getCover() {
        return this.cover;
    }

    public void setCover(List<String> list) {
        this.cover = list;
    }

    public int getJoin() {
        return this.join;
    }

    public void setJoin(int i) {
        this.join = i;
    }

    public int getPlay() {
        return this.play;
    }

    public void setPlay(int i) {
        this.play = i;
    }

    public int getStatus() {
        return this.status;
    }

    public void setStatus(int i) {
        this.status = i;
    }

    public int getSort() {
        return this.sort;
    }

    public void setSort(int i) {
        this.sort = i;
    }

    public int getIs_recommend() {
        return this.is_recommend;
    }

    public void setIs_recommend(int i) {
        this.is_recommend = i;
    }

    public String getCreated_at() {
        return this.created_at;
    }

    public void setCreated_at(String str) {
        this.created_at = str;
    }

    public String getUpdated_at() {
        return this.updated_at;
    }

    public void setUpdated_at(String str) {
        this.updated_at = str;
    }

    public int getIs_like() {
        return this.is_like;
    }

    public void setIs_like(int i) {
        this.is_like = i;
    }
}
