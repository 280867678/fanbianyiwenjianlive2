package com.niming.weipa.model;

import java.util.List;

/* loaded from: classes2.dex */
public class RecommendModel {
    public static final String CLIENT_MODULE_AD = "ad";
    public static final String CLIENT_MODULE_VIDEO_1 = "video_1";
    public static final String CLIENT_MODULE_VIDEO_2 = "video_2";
    public static final String CLIENT_MODULE_VIDEO_3 = "video_3";
    private List<Ad2> ad_data;
    private String created_at;

    /* renamed from: id */
    private int f27050id;
    private int limit;
    private String module;
    private int sort;
    private int status;
    private String title;
    private String updated_at;
    private List<VideoInfo2> video_1_data;
    private List<VideoInfo2> video_2_data;
    private List<VideoInfo2> video_3_data;

    public List<VideoInfo2> getVideo_3_data() {
        return this.video_3_data;
    }

    public void setVideo_3_data(List<VideoInfo2> list) {
        this.video_3_data = list;
    }

    public List<VideoInfo2> getVideo_1_data() {
        return this.video_1_data;
    }

    public List<VideoInfo2> getVideo_2_data() {
        return this.video_2_data;
    }

    public void setVideo_2_data(List<VideoInfo2> list) {
        this.video_2_data = list;
    }

    public void setVideo_1_data(List<VideoInfo2> list) {
        this.video_1_data = list;
    }

    public int getId() {
        return this.f27050id;
    }

    public void setId(int i) {
        this.f27050id = i;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public String getModule() {
        return this.module;
    }

    public void setModule(String str) {
        this.module = str;
    }

    public int getLimit() {
        return this.limit;
    }

    public void setLimit(int i) {
        this.limit = i;
    }

    public int getSort() {
        return this.sort;
    }

    public void setSort(int i) {
        this.sort = i;
    }

    public int getStatus() {
        return this.status;
    }

    public void setStatus(int i) {
        this.status = i;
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

    public List<Ad2> getAd_data() {
        return this.ad_data;
    }

    public void setAd_data(List<Ad2> list) {
        this.ad_data = list;
    }
}
