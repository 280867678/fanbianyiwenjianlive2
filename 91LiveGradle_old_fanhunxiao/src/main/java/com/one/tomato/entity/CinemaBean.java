package com.one.tomato.entity;

import java.util.ArrayList;

public class CinemaBean {
    private String albumCover;
    private String albumName;
    private String appId;
    private String begTime;
    private int createId;
    private String createName;
    private String createTime;
    private String endTime;

    /* renamed from: id */
    private int f1742id;
    private String imgUrl;
    private int movieNum;
    private ArrayList<PostList> movies;
    private int payMovieNum;
    private String position;
    private String price;
    private String service;
    private int sort;
    private boolean status;
    private String title;
    private String uid;
    private String updateTime;

    public ArrayList<PostList> getMovies() {
        return this.movies;
    }

    public void setMovies(ArrayList<PostList> arrayList) {
        this.movies = arrayList;
    }

    public String getAlbumCover() {
        return this.albumCover;
    }

    public void setAlbumCover(String str) {
        this.albumCover = str;
    }

    public String getAlbumName() {
        return this.albumName;
    }

    public void setAlbumName(String str) {
        this.albumName = str;
    }

    public String getAppId() {
        return this.appId;
    }

    public void setAppId(String str) {
        this.appId = str;
    }

    public String getBegTime() {
        return this.begTime;
    }

    public void setBegTime(String str) {
        this.begTime = str;
    }

    public int getCreateId() {
        return this.createId;
    }

    public void setCreateId(int i) {
        this.createId = i;
    }

    public String getCreateName() {
        return this.createName;
    }

    public void setCreateName(String str) {
        this.createName = str;
    }

    public String getCreateTime() {
        return this.createTime;
    }

    public void setCreateTime(String str) {
        this.createTime = str;
    }

    public String getEndTime() {
        return this.endTime;
    }

    public void setEndTime(String str) {
        this.endTime = str;
    }

    public int getId() {
        return this.f1742id;
    }

    public void setId(int i) {
        this.f1742id = i;
    }

    public int getMovieNum() {
        return this.movieNum;
    }

    public void setMovieNum(int i) {
        this.movieNum = i;
    }

    public int getPayMovieNum() {
        return this.payMovieNum;
    }

    public void setPayMovieNum(int i) {
        this.payMovieNum = i;
    }

    public String getPosition() {
        return this.position;
    }

    public void setPosition(String str) {
        this.position = str;
    }

    public int getSort() {
        return this.sort;
    }

    public void setSort(int i) {
        this.sort = i;
    }

    public boolean isStatus() {
        return this.status;
    }

    public void setStatus(boolean z) {
        this.status = z;
    }

    public String getUpdateTime() {
        return this.updateTime;
    }

    public void setUpdateTime(String str) {
        this.updateTime = str;
    }

    public String getImgUrl() {
        return this.imgUrl;
    }

    public void setImgUrl(String str) {
        this.imgUrl = str;
    }

    public String getPrice() {
        return this.price;
    }

    public void setPrice(String str) {
        this.price = str;
    }

    public String getService() {
        return this.service;
    }

    public void setService(String str) {
        this.service = str;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public String getUid() {
        return this.uid;
    }

    public void setUid(String str) {
        this.uid = str;
    }
}
