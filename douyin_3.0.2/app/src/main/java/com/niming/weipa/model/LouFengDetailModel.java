package com.niming.weipa.model;

import java.io.Serializable;
import java.util.List;

/* loaded from: classes2.dex */
public class LouFengDetailModel implements Serializable {
    private String age;
    private String city;
    private int coins;
    private String contact;
    private String cover;
    private String created_at;
    private String deleted_at;

    /* renamed from: id */
    private int f27044id;
    private List<String> images;
    private int is_like;
    private int is_look_contact;
    private int like_count;
    private String milieu;
    private int pay_count;
    private int paytype;
    private String people;
    private String province;
    private String quality;
    private List<String> serving;
    private String serving_intro;
    private List<String> serving_money;
    private int status;
    private String title;
    private String updated_at;

    public int getId() {
        return this.f27044id;
    }

    public void setId(int i) {
        this.f27044id = i;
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

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public String getContact() {
        return this.contact;
    }

    public void setContact(String str) {
        this.contact = str;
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

    public Object getDeleted_at() {
        return this.deleted_at;
    }

    public void setDeleted_at(String str) {
        this.deleted_at = str;
    }

    public int getStatus() {
        return this.status;
    }

    public void setStatus(int i) {
        this.status = i;
    }

    public String getCover() {
        return this.cover;
    }

    public void setCover(String str) {
        this.cover = str;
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

    public String getServing_intro() {
        return this.serving_intro;
    }

    public void setServing_intro(String str) {
        this.serving_intro = str;
    }

    public String getQuality() {
        return this.quality;
    }

    public void setQuality(String str) {
        this.quality = str;
    }

    public String getMilieu() {
        return this.milieu;
    }

    public void setMilieu(String str) {
        this.milieu = str;
    }

    public int getLike_count() {
        return this.like_count;
    }

    public void setLike_count(int i) {
        this.like_count = i;
    }

    public int getPay_count() {
        return this.pay_count;
    }

    public void setPay_count(int i) {
        this.pay_count = i;
    }

    public int getPaytype() {
        return this.paytype;
    }

    public void setPaytype(int i) {
        this.paytype = i;
    }

    public int getCoins() {
        return this.coins;
    }

    public void setCoins(int i) {
        this.coins = i;
    }

    public int getIs_like() {
        return this.is_like;
    }

    public void setIs_like(int i) {
        this.is_like = i;
    }

    public int getIs_look_contact() {
        return this.is_look_contact;
    }

    public void setIs_look_contact(int i) {
        this.is_look_contact = i;
    }

    public List<String> getImages() {
        return this.images;
    }

    public void setImages(List<String> list) {
        this.images = list;
    }

    public List<String> getServing_money() {
        return this.serving_money;
    }

    public void setServing_money(List<String> list) {
        this.serving_money = list;
    }

    public List<String> getServing() {
        return this.serving;
    }

    public void setServing(List<String> list) {
        this.serving = list;
    }
}
