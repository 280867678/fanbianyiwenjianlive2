package com.niming.weipa.model;

import java.util.List;

/* loaded from: classes2.dex */
public class UserUploadInfoModel {
    private List<BottomBean> bottom;
    private DataBean data;

    /* renamed from: top  reason: collision with root package name */
    private List<Ad2> f38186top;

    public DataBean getData() {
        return this.data;
    }

    public void setData(DataBean dataBean) {
        this.data = dataBean;
    }

    public List<Ad2> getTop() {
        return this.f38186top;
    }

    public void setTop(List<Ad2> list) {
        this.f38186top = list;
    }

    public List<BottomBean> getBottom() {
        return this.bottom;
    }

    public void setBottom(List<BottomBean> list) {
        this.bottom = list;
    }

    /* loaded from: classes2.dex */
    public static class DataBean {
        private int diamond;
        private int diamond_bill;
        private int diamond_limit;
        private int fans;
        private int like;
        private int long_video;
        private int play;
        private int short_video;
        private String time;
        private int type;
        private int upload_count;
        private int upload_limit;

        public int getDiamond_limit() {
            return this.diamond_limit;
        }

        public void setDiamond_limit(int i) {
            this.diamond_limit = i;
        }

        public String getTime() {
            return this.time;
        }

        public void setTime(String str) {
            this.time = str;
        }

        public int getType() {
            return this.type;
        }

        public void setType(int i) {
            this.type = i;
        }

        public int getDiamond() {
            return this.diamond;
        }

        public void setDiamond(int i) {
            this.diamond = i;
        }

        public int getDiamond_bill() {
            return this.diamond_bill;
        }

        public void setDiamond_bill(int i) {
            this.diamond_bill = i;
        }

        public int getUpload_limit() {
            return this.upload_limit;
        }

        public void setUpload_limit(int i) {
            this.upload_limit = i;
        }

        public int getUpload_count() {
            return this.upload_count;
        }

        public void setUpload_count(int i) {
            this.upload_count = i;
        }

        public int getPlay() {
            return this.play;
        }

        public void setPlay(int i) {
            this.play = i;
        }

        public int getFans() {
            return this.fans;
        }

        public void setFans(int i) {
            this.fans = i;
        }

        public int getLike() {
            return this.like;
        }

        public void setLike(int i) {
            this.like = i;
        }

        public int getShort_video() {
            return this.short_video;
        }

        public void setShort_video(int i) {
            this.short_video = i;
        }

        public int getLong_video() {
            return this.long_video;
        }

        public void setLong_video(int i) {
            this.long_video = i;
        }
    }

    /* loaded from: classes2.dex */
    public static class TopBean {
        private int auth;
        private String cover;
        private String link;
        private String play;
        private String title;
        private int type;

        public String getTitle() {
            return this.title;
        }

        public void setTitle(String str) {
            this.title = str;
        }

        public String getCover() {
            return this.cover;
        }

        public void setCover(String str) {
            this.cover = str;
        }

        public String getLink() {
            return this.link;
        }

        public void setLink(String str) {
            this.link = str;
        }

        public int getType() {
            return this.type;
        }

        public void setType(int i) {
            this.type = i;
        }

        public String getPlay() {
            return this.play;
        }

        public void setPlay(String str) {
            this.play = str;
        }

        public int getAuth() {
            return this.auth;
        }

        public void setAuth(int i) {
            this.auth = i;
        }
    }

    /* loaded from: classes2.dex */
    public static class BottomBean {
        private int auth;
        private String cover;
        private String link;
        private String play;
        private String title;
        private int type;

        public String getTitle() {
            return this.title;
        }

        public void setTitle(String str) {
            this.title = str;
        }

        public String getCover() {
            return this.cover;
        }

        public void setCover(String str) {
            this.cover = str;
        }

        public String getLink() {
            return this.link;
        }

        public void setLink(String str) {
            this.link = str;
        }

        public int getType() {
            return this.type;
        }

        public void setType(int i) {
            this.type = i;
        }

        public String getPlay() {
            return this.play;
        }

        public void setPlay(String str) {
            this.play = str;
        }

        public int getAuth() {
            return this.auth;
        }

        public void setAuth(int i) {
            this.auth = i;
        }
    }
}
