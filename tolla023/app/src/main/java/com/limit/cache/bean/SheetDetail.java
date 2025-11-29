package com.limit.cache.bean;

import java.util.List;

/* loaded from: classes.dex */
public class SheetDetail {
    private String cover;
    private String detail;

    /* renamed from: id */
    private String f23127id;
    private int is_like;
    private String title;
    private int video_num;
    private List<VideoSheet> videos;

    /* loaded from: classes.dex */
    public class VideoSheet {
        private String cover;
        private String duration;
        private String gif;

        /* renamed from: id */
        private String f23128id;
        private boolean isCheck;
        private int is_buy;
        private String price;
        private String title;
        private int type;
        private String url;

        public VideoSheet() {
        }

        public String getCover() {
            return this.cover;
        }

        public String getDuration() {
            return this.duration;
        }

        public String getGif() {
            return this.gif;
        }

        public String getId() {
            return this.f23128id;
        }

        public int getIs_buy() {
            return this.is_buy;
        }

        public String getPrice() {
            return this.price;
        }

        public String getTitle() {
            return this.title;
        }

        public int getType() {
            return this.type;
        }

        public String getUrl() {
            return this.url;
        }

        public boolean isCheck() {
            return this.isCheck;
        }

        public void setCheck(boolean z) {
            this.isCheck = z;
        }

        public void setCover(String str) {
            this.cover = str;
        }

        public void setDuration(String str) {
            this.duration = str;
        }

        public void setGif(String str) {
            this.gif = str;
        }

        public void setId(String str) {
            this.f23128id = str;
        }

        public void setIs_buy(int i) {
            this.is_buy = i;
        }

        public void setPrice(String str) {
            this.price = str;
        }

        public void setTitle(String str) {
            this.title = str;
        }

        public void setType(int i) {
            this.type = i;
        }

        public void setUrl(String str) {
            this.url = str;
        }
    }

    public String getCover() {
        return this.cover;
    }

    public String getDetail() {
        return this.detail;
    }

    public String getId() {
        return this.f23127id;
    }

    public String getTitle() {
        return this.title;
    }

    public int getVideo_num() {
        return this.video_num;
    }

    public List<VideoSheet> getVideos() {
        return this.videos;
    }

    public int isIs_like() {
        return this.is_like;
    }

    public void setCover(String str) {
        this.cover = str;
    }

    public void setDetail(String str) {
        this.detail = str;
    }

    public void setId(String str) {
        this.f23127id = str;
    }

    public void setIs_like(int i) {
        this.is_like = i;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setVideo_num(int i) {
        this.video_num = i;
    }

    public void setVideos(List<VideoSheet> list) {
        this.videos = list;
    }
}
