package com.limit.cache.bean;

/* loaded from: classes.dex */
public class Discover {
    private AdvBean adv;
    private int click_num;
    private String click_num_str;
    private String cover;
    private String duration;

    /* renamed from: id */
    private String f23083id;
    private int is_cache;
    private int is_like;
    private String score;
    private String title;

    /* loaded from: classes.dex */
    public static class AdvBean {

        /* renamed from: id */
        private int f23084id;
        private String pic;
        private String title;
        private String url;

        public int getId() {
            return this.f23084id;
        }

        public String getPic() {
            return this.pic;
        }

        public String getTitle() {
            return this.title;
        }

        public String getUrl() {
            return this.url;
        }

        public void setId(int i) {
            this.f23084id = i;
        }

        public void setPic(String str) {
            this.pic = str;
        }

        public void setTitle(String str) {
            this.title = str;
        }

        public void setUrl(String str) {
            this.url = str;
        }
    }

    public AdvBean getAdv() {
        return this.adv;
    }

    public int getClick_num() {
        return this.click_num;
    }

    public String getClick_num_str() {
        return this.click_num_str;
    }

    public String getCover() {
        return this.cover;
    }

    public String getDuration() {
        return this.duration;
    }

    public String getId() {
        return this.f23083id;
    }

    public int getIs_cache() {
        return this.is_cache;
    }

    public int getIs_like() {
        return this.is_like;
    }

    public String getScore() {
        return this.score;
    }

    public String getTitle() {
        return this.title;
    }

    public void setAdv(AdvBean advBean) {
        this.adv = advBean;
    }

    public void setClick_num(int i) {
        this.click_num = i;
    }

    public void setClick_num_str(String str) {
        this.click_num_str = str;
    }

    public void setCover(String str) {
        this.cover = str;
    }

    public void setDuration(String str) {
        this.duration = str;
    }

    public void setId(String str) {
        this.f23083id = str;
    }

    public void setIs_cache(int i) {
        this.is_cache = i;
    }

    public void setIs_like(int i) {
        this.is_like = i;
    }

    public void setScore(String str) {
        this.score = str;
    }

    public void setTitle(String str) {
        this.title = str;
    }
}
