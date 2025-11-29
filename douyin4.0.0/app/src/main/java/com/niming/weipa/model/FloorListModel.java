package com.niming.weipa.model;

import java.util.List;

/* loaded from: classes2.dex */
public class FloorListModel {
    private String age;
    private String city;
    private String cover;
    private String created_at;

    /* renamed from: id */
    private int f29296id;
    private int is_like;
    private int like_count;
    private String people;
    private String province;
    private List<String> serving;
    private List<String> serving_money;
    private String title;

    public int getId() {
        return this.f29296id;
    }

    public void setId(int i) {
        this.f29296id = i;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public String getPeople() {
        return this.people;
    }

    public void setPeople(String str) {
        this.people = str;
    }

    public String getAge() {
        return this.age;
    }

    public void setAge(String str) {
        this.age = str;
    }

    public String getCreated_at() {
        return this.created_at;
    }

    public void setCreated_at(String str) {
        this.created_at = str;
    }

    public String getProvince() {
        return this.province;
    }

    public void setProvince(String str) {
        this.province = str;
    }

    public String getCity() {
        return this.city;
    }

    public void setCity(String str) {
        this.city = str;
    }

    public String getCover() {
        return this.cover;
    }

    public void setCover(String str) {
        this.cover = str;
    }

    public int getLike_count() {
        return this.like_count;
    }

    public void setLike_count(int i) {
        this.like_count = i;
    }

    public int getIs_like() {
        return this.is_like;
    }

    public void setIs_like(int i) {
        this.is_like = i;
    }

    public List<String> getServing() {
        return this.serving;
    }

    public void setServing(List<String> list) {
        this.serving = list;
    }

    public List<String> getServing_money() {
        return this.serving_money;
    }

    public void setServing_money(List<String> list) {
        this.serving_money = list;
    }
}
