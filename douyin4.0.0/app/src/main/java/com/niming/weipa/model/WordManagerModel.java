package com.niming.weipa.model;

import java.util.List;

/* loaded from: classes2.dex */
public class WordManagerModel {
    public static final int ALREADY_PASSED = 1;
    public static final int IN_THE_REVIEW = 0;
    public static final int LOCAL = 3;
    public static final int NOT_PASSED = 2;
    private int buy_video_count;
    private List<CategoryBean> category;
    private int check;
    private int coins;
    private String cover;
    private String created_at;
    private int duration;
    private int from;

    /* renamed from: id */
    private int f29349id;
    private int is_free;
    private int is_long;
    private int is_open;
    private int like;
    private int play;
    private PostWork postWork;
    private String smu;
    private String title;
    private String uid;
    private UserBean user;

    public int getBuy_video_count() {
        return this.buy_video_count;
    }

    public void setBuy_video_count(int i) {
        this.buy_video_count = i;
    }

    public PostWork getPostWork() {
        return this.postWork;
    }

    public void setPostWork(PostWork postWork) {
        this.postWork = postWork;
    }

    public int getId() {
        return this.f29349id;
    }

    public void setId(int i) {
        this.f29349id = i;
    }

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

    public String getSmu() {
        return this.smu;
    }

    public void setSmu(String str) {
        this.smu = str;
    }

    public int getLike() {
        return this.like;
    }

    public void setLike(int i) {
        this.like = i;
    }

    public int getPlay() {
        return this.play;
    }

    public void setPlay(int i) {
        this.play = i;
    }

    public int getCoins() {
        return this.coins;
    }

    public void setCoins(int i) {
        this.coins = i;
    }

    public int getDuration() {
        return this.duration;
    }

    public void setDuration(int i) {
        this.duration = i;
    }

    public int getIs_free() {
        return this.is_free;
    }

    public void setIs_free(int i) {
        this.is_free = i;
    }

    public int getIs_long() {
        return this.is_long;
    }

    public void setIs_long(int i) {
        this.is_long = i;
    }

    public int getIs_open() {
        return this.is_open;
    }

    public void setIs_open(int i) {
        this.is_open = i;
    }

    public String getUid() {
        return this.uid;
    }

    public void setUid(String str) {
        this.uid = str;
    }

    public int getCheck() {
        return this.check;
    }

    public void setCheck(int i) {
        this.check = i;
    }

    public int getFrom() {
        return this.from;
    }

    public void setFrom(int i) {
        this.from = i;
    }

    public String getCreated_at() {
        return this.created_at;
    }

    public void setCreated_at(String str) {
        this.created_at = str;
    }

    public UserBean getUser() {
        return this.user;
    }

    public void setUser(UserBean userBean) {
        this.user = userBean;
    }

    public List<CategoryBean> getCategory() {
        return this.category;
    }

    public void setCategory(List<CategoryBean> list) {
        this.category = list;
    }

    /* loaded from: classes2.dex */
    public static class UserBean {
        private String avatar;
        private String code;
        private String cover;
        private String nick;

        public String getCode() {
            return this.code;
        }

        public void setCode(String str) {
            this.code = str;
        }

        public String getNick() {
            return this.nick;
        }

        public void setNick(String str) {
            this.nick = str;
        }

        public String getAvatar() {
            return this.avatar;
        }

        public void setAvatar(String str) {
            this.avatar = str;
        }

        public String getCover() {
            return this.cover;
        }

        public void setCover(String str) {
            this.cover = str;
        }
    }

    /* loaded from: classes2.dex */
    public static class CategoryBean {
        private String title;
        private int type_id;

        public int getType_id() {
            return this.type_id;
        }

        public void setType_id(int i) {
            this.type_id = i;
        }

        public String getTitle() {
            return this.title;
        }

        public void setTitle(String str) {
            this.title = str;
        }
    }
}
